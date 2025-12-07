package threadpool;
import java.util.concurrent.*;

public class ThreadPoolExecutorExample {

    public static void main(String[] args) {
        // Create a ThreadPoolExecutor
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2, // corePoolSize: The number of threads to keep in the pool, even if they are idle.
                4, // maximumPoolSize: The maximum number of threads allowed in the pool.
                1, // keepAliveTime: The maximum time that excess idle threads will wait for new tasks before terminating.
                TimeUnit.SECONDS, // unit: The time unit for the keepAliveTime argument.
                new LinkedBlockingQueue<Runnable>() // workQueue: The queue to hold tasks before they are executed.
        );

        // Submit tasks to the executor
        for (int i = 1; i <= 5000; i++) {
            final int taskId = i;
            executor.execute(() -> { //you can use submit(()->{}) method as well
                System.out.println("Task " + taskId + " started by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Task " + taskId + " finished by " + Thread.currentThread().getName());
            });
        }

        // Shut down the executor gracefully
        executor.shutdown();

        // Optionally, wait for all tasks to complete
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                System.err.println("Executor did not terminate in the specified time.");
                executor.shutdownNow(); // Force shutdown if not terminated gracefully
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("Executor shut down.");
    }
}