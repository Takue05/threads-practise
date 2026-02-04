package com.takue;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurant {

    private static final AtomicInteger orderIdGenerator =  new AtomicInteger(1);

    private static final String[] MENU_ITEMS = {
            "Pizza", "Burger", "Fries", "Salad", "Steak"
    };

    public static Order createOrder(String customerName, String item) {
        int orderId = orderIdGenerator.getAndIncrement();
        return new Order(orderId, customerName, item, OrderStatus.PENDING, null, LocalDateTime.now());
    }

    public static void prepareFood(String item){
        try{
            int prepTime  = switch(item){
                case "Salad" -> 500;
                case "Steak" -> 1200;
                case "Fries" -> 1500;
                case "Burger" -> 2000;
                case "Pizza" -> 2500;
                default -> 1000;

            };

            Thread.sleep(prepTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static String getRandomItem(){
        int index =(int)(Math.random() * MENU_ITEMS.length);
        return MENU_ITEMS[index];
    }
}
