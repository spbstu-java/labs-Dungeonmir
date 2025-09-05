import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Repeat {
    int times();
}

class Processor {
    private String id;

    public Processor(String id) {
        this.id = id;
    }

    public void start() {
        System.out.println("Processor " + id + " starts");
    }

    public void stop() {
        System.out.println("Processor " + id + " stops");
    }

    @Repeat(times = 2)
    protected void process() {
        System.out.println("Processor " + id + " processes data");
    }

    @Repeat(times = 3)
    protected void validate() {
        System.out.println("Processor " + id + " validates data");
    }

    @Repeat(times = 1)
    private void reset() {
        System.out.println("Processor " + id + " resets");
    }

    @Repeat(times = 4)
    private void log() {
        System.out.println("Processor " + id + " logs status");
    }
}

class Executor {
    public static void invokeAnnotatedMethods(Processor processor) throws Exception {
        Class<?> cls = processor.getClass();
        for (Method method : cls.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Repeat.class)) {
                Repeat repeat = method.getAnnotation(Repeat.class);
                int times = repeat.times();
                method.setAccessible(true);
                for (int i = 0; i < times; i++) {
                    method.invoke(processor);
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Processor processor = new Processor("x86 proc");
        invokeAnnotatedMethods(processor);
    }
}

public class Lab2 {
    public static void main(String[] args) throws Exception {
        Executor.main(args);
    }
}