package com.takue;
import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Step5_ExecutorService {
    private static final AtomicInteger orderIdGen = new AtomicInteger(1);


    public static void main(String[] args) {
        System.out.println("=== STEP 5: ExecutorService ===\n");

        // We'll demonstrate 3 types of ExecutorService

        System.out.println("--- Example 1: Single Thread Executor ---");
        singleThreadExample();

        System.out.println("\n--- Example 2: Fixed Thread Pool ---");
        fixedThreadPoolExample();

        System.out.println("\n--- Example 3: Cached Thread Pool ---");
        cachedThreadPoolExample();
    }

    private static Order createOrder(String customer, String item){
        return new Order(orderIdGen.getAndIncrement(), customer, item, OrderStatus.PENDING, null, LocalDateTime.now());
    }



    private static String getRandomItem(){
        String[] items = {"Pizza", "Burger", "Fries", "Salad", "Steak"};
        return items[(int)(Math.random()*items.length)];
    }

    private static void shutdownExecutor(ExecutorService executor){
        System.out.println("\n Shutting down Executor Service....");

        executor.shutdown();

        try{
            if(!executor.awaitTermination(60, TimeUnit.SECONDS)){
                System.out.println("Forcing shutdown.....");

                executor.shutdownNow();

                if(!executor.awaitTermination(60, TimeUnit.SECONDS)){
                    System.err.println("Executor service did not terminate");
                }
            }
        }catch(InterruptedException e){
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("Executor service terminated\n");

    }

    private static void singleThreadExample() {
        // Create executor with ONLY 1 thread
        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            // Submit 5 orders
            for (int i = 0; i < 5; i++) {
                Order order = createOrder("Customer" + i, getRandomItem());
                ChefTask task = new ChefTask("Chef Solo", order);
                executor.submit(task);
            }

            System.out.println("All 5 orders submitted to single thread executor");
            System.out.println("Watch: They process ONE AT A TIME (sequentially)");

        } finally {
            // CRITICAL: Always shutdown executor!
            shutdownExecutor(executor);
        }
    }

    private static void cachedThreadPoolExample() {
        // Creates new threads as needed, reuses idle threads
        ExecutorService executor = Executors.newCachedThreadPool();

        try {
            // Submit 8 orders quickly
            for (int i = 0; i < 8; i++) {
                Order order = createOrder("Customer" + i, "Salad"); // Quick item
                ChefTask task = new ChefTask("Chef-" + i, order);
                executor.submit(task);
            }

            System.out.println("Submitted 8 quick orders");
            System.out.println("Watch: All might start nearly simultaneously");

        } finally {
            shutdownExecutor(executor);
        }
    }

    private static void fixedThreadPoolExample() {
        // Create executor with 3 threads (3 chefs)
        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            // Submit 10 orders
            for (int i = 0; i < 10; i++) {
                Order order = createOrder("Customer" + i, getRandomItem());
                ChefTask task = new ChefTask("Chef-" + (i % 3 + 1), order);
                executor.submit(task);
            }

            System.out.println("Submitted 10 orders to 3-chef team");
            System.out.println("Watch: Max 3 orders cook at the same time");

        } finally {
            shutdownExecutor(executor);
        }
    }
}
