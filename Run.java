// 3 Different ways of behavior parameterization!
public class Run {
    public static void process(Runnable r) {
        r.run();
    }

    public static void main(String[] args) {
        Runnable r1 = () -> System.out.println("Runnable 1!");
        Runnable r2 = new Runnable() {
            public void run() {
                System.out.println("Runnable 2!");
            }
        };

        process(r1);
        process(r2);
        process(() -> System.out.println("Runnable 3"));
    }
}
