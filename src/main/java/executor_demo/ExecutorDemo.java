package executor_demo;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ExecutorDemo {
    public static void main(String[] args) {
        Executor executor = Executors.newFixedThreadPool(3);

        executor.execute(
                () -> {
                    System.out.println("Runnable task is getting executed.");
                }
        );
    }
}
