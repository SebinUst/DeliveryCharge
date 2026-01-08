package com.example.demo.service;

import com.example.demo.exception.OrderException;
import com.example.demo.model.DeliveryCharge;
import com.example.demo.model.Order;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DeliveryService {

    public List<DeliveryCharge> calculateCharge(List<Order> orders) {

        if ((orders == null) || orders.isEmpty())  {
            throw new OrderException("Invalid Order");
        }

        List<DeliveryCharge> deliverables = orders.stream()
                .filter(order -> order.getOrderValue() > 0)
                .map(order -> {
                    int deliveryFee = 0;
                    if (order.getOrderValue() < 50) {
                        deliveryFee = 5;
                    } else if (order.getOrderValue() < 100) {
                        deliveryFee = 2;
                    }
                    if (order.getSameDay()) {
                        deliveryFee += 10;
                    }
                    DeliveryCharge charge = DeliveryCharge.builder()
                            .id(order.getId())
                            .customer(order.getCustomer())
                            .deliveryFee(deliveryFee)
                            .build();
                            return charge; })
                .sorted(Comparator.comparingInt(DeliveryCharge::getDeliveryFee).reversed())
                .toList();

        return deliverables;
    }

}




//        List<DeliveryCharge> charges = new ArrayList<>();
//        int deliveryFee;
//        List<Order> sorted = orders.stream()
//                .filter(order -> order.getOrderValue()>= 0).toList();
//        for (Order order: sorted) {
//            deliveryFee =0;
//            if (order.getOrderValue() < 50) {
//                deliveryFee = 5;
//            } else if (order.getOrderValue() < 100) {
//                deliveryFee =2;
//            }
//            if (order.getSameDay() == true) {
//                deliveryFee = deliveryFee + 10;
//            }
//            DeliveryCharge charge = DeliveryCharge.builder()
//                    .id(order.getId())
//                    .customer(order.getCustomer())
//                    .deliveryFee(deliveryFee).build();
//            System.out.println(charge);
//            charges.add(charge);
//        }
