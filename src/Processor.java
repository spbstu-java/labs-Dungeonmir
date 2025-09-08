import java.util.Arrays;

public class Processor {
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
    protected void process(int[] data) {
        System.out.println("Processor " + id + " processes data " + Arrays.toString(data));
    }

    @Repeat(times = 3)
    protected void validate(int[] data) {
        System.out.println("Processor " + id + " validates data " + Arrays.toString(data));
    }

    @Repeat(times = 1)
    private void reset(String var) {
        System.out.println("Processor " + id + " resets " + var + " to 0");
    }

    @Repeat(times = 4)
    private void log(String status) {
        System.out.println("Processor " + id + ": " + status);
    }
}