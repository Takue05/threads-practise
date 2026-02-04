package com.takue;

public class ChefTask implements Runnable{
    private final String chefName;
    private final Order order;

    public ChefTask(String chefName, Order order) {
        this.chefName = chefName;
        this.order = order;
    }

    @Override
    public void run() {
        try{

            System.out.println(chefName + " picked up order " + order.orderId() + " ("+ order.item() + ")");

            Order preparing = order.withChef(chefName).withStatus(OrderStatus.PREPARING);

            int cookTime =  getCookTime(order.item());
            Thread.sleep(cookTime);
            System.out.println(chefName + " completed order # " + order.orderId() + " in " + cookTime + "ms");

    }catch(InterruptedException e){
        Thread.currentThread().interrupt();}
    }
    private int getCookTime(String item) {
        return switch (item) {
            case "Salad" -> 500;
            case "Burger" -> 1000;
            case "Pizza" -> 1500;
            case "Pasta" -> 1200;
            case "Steak" -> 2000;
            default -> 1000;
        };

    }
}
