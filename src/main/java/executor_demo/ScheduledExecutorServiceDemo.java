package executor_demo;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceDemo {

    public static void main(String[] args) {

        ScheduledExecutorService scheduledExecutorService =
                Executors.newScheduledThreadPool(1);

        scheduledExecutorService.schedule(() ->
                System.out.println("task will be executed after a delay of 2 secs"),
                2, TimeUnit.SECONDS);


        scheduledExecutorService.shutdown();

    }
}
