package com.takue;

import java.time.LocalDateTime;

public record Order(int orderId, String customerName, String item,
                    OrderStatus status, String assignedChef, LocalDateTime orderTime) {

     public Order withStatus(OrderStatus orderstatus){
         return new Order(
                 orderId, customerName, item, orderstatus, assignedChef, orderTime);
     }

     public Order withChef(String chef){
         return new Order(orderId, customerName, item, status, chef, orderTime);
     }

     @Override
    public String toString() {
         return String.format("Order #%d: %s ordered %s  [%s] %s",
                 orderId, customerName, item, status, assignedChef != null ? "by " + assignedChef : "");
     }

}
