import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Executor {
    public static void invokeAnnotatedMethods(Processor processor) {
        Class<?> cls = processor.getClass();
        for (Method method : cls.getDeclaredMethods()) {
            if ((Modifier.isProtected(method.getModifiers()) || Modifier.isPrivate(method.getModifiers()))) {
                boolean isAnnotated = method.isAnnotationPresent(Repeat.class);
                Repeat repeat = method.getAnnotation(Repeat.class);
                int times = isAnnotated ? repeat.times() : 1;
                method.setAccessible(true);

                Object[] args;
                try {
                    args = method.getParameterCount() == 0 ? new Object[0] : getArgs(method);
                } catch (IllegalArgumentException e) {
                    System.err.println("Skipping method " + method.getName() + ": " + e.getMessage());
                    continue;
                }

                for (int i = 0; i < times; i++) {
                    try {
                        method.invoke(processor, args);
                    } catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException e) {
                        System.err.println("Cannot call method " + method.getName() + ": " + e.getMessage());
                    }
                }
            }
        }
    }

    private static Object[] getArgs(Method method) {
        Class<?>[] paramTypes = method.getParameterTypes();
        Object[] args = new Object[paramTypes.length];
        for (int i = 0; i < paramTypes.length; i++) {
            if (paramTypes[i] == int[].class) {
                args[i] = new int[]{0,1,0,0};
            } else if (paramTypes[i] == String.class && method.getName().equals("reset")) {
                args[i] = "default int var";
            } else if(paramTypes[i] == String.class  && method.getName().equals("log")){
                args[i] = "default status";
            } else {
                throw new IllegalArgumentException("Unsupported parameter type: " + paramTypes[i]);
            }
        }
        return args;
    }

    public static void execute(String name) {
        Processor processor = new Processor(name);
        invokeAnnotatedMethods(processor);
    }
}
