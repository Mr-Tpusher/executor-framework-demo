package executor_demo;

import javax.xml.transform.Result;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        // Task which does not return anything
        executorService.submit(
                () -> {
                    System.out.println("Task not returning anything!");
                }
        );


        // Task returning some result
        Future<Integer> future = executorService.submit(
                () -> {
                    return 123;
                }
        );

        try {
            Integer result = future.get(); // blocking get
            System.out.println("Result = " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }

        executorService.shutdown();
    }
}
