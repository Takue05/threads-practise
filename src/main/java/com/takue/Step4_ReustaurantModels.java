package com.takue;

public class Step4_ReustaurantModels {
    public static void main(String[] args) {
       Order order1 =  Restaurant.createOrder("Juan", "Pizza");
        Order order2 =   Restaurant.createOrder("Pedro", "Burger");
        Order order3 =   Restaurant.createOrder("Maria", "Fries");

        System.out.println("=== CREATED ORDERS ===");
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);


        Order updatedOrder = order1.withStatus(OrderStatus.PREPARING).withChef("Chef Mario");

        System.out.println("\n After Assigning Chef:" + updatedOrder.assignedChef());
        System.out.println(updatedOrder);

        System.out.println("\n Preparing Burger....");
        Restaurant.prepareFood(updatedOrder.item());


        Order completedOrder = updatedOrder.withStatus(OrderStatus.DELIVERED);
        System.out.println(completedOrder);


    }
}
