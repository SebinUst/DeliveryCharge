package com.example.demo;


import com.example.demo.exception.OrderException;
import com.example.demo.model.DeliveryCharge;
import com.example.demo.model.Order;
import com.example.demo.service.DeliveryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class DeliveryTests {

    @InjectMocks
    private DeliveryService deliveryService;

    private Order order1 = Order.builder()
            .id("1")
            .customer("Alice")
            .orderValue(50)
            .sameDay(true).build();

    private Order order2 = Order.builder()
            .id("2")
            .customer("Bob")
            .orderValue(55)
            .sameDay(false).build();

    private Order order3 = Order.builder()
            .id("3")
            .customer("Bobby")
            .orderValue(155)
            .sameDay(false).build();

    private Order order4 = Order.builder()
            .id("4")
            .customer("Boban")
            .orderValue(45)
            .sameDay(false).build();

    private Order order5 = Order.builder()
            .id("5")
            .customer("sam")
            .orderValue(0)
            .sameDay(false).build();


    @Test
    public void deliverySuccessTest() {
        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);

        List<DeliveryCharge> response = deliveryService.calculateCharge(orders);
        assertEquals(2, response.size());
    }

    @Test
    public void deliveryNoSuccessTest() {
        List<Order> orders = new ArrayList<>();
        orders.add(order5);

        List<DeliveryCharge> response = deliveryService.calculateCharge(orders);
        assertEquals(0, response.size());
    }

    @Test
    public void deliveryRateChecks(){
        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        orders.add(order4);
        orders.add(order5);
        List<DeliveryCharge> response = deliveryService.calculateCharge(orders);
        assertEquals(4, response.size());
        assertEquals(12,response.get(0).getDeliveryFee());
        assertEquals(5,response.get(1).getDeliveryFee());
        assertEquals(2,response.get(2).getDeliveryFee());
        assertEquals(0,response.get(3).getDeliveryFee());

    }


    @Test
    void testNullOrdersThrowsException() {
        Exception exception = assertThrows(OrderException.class, () -> deliveryService.calculateCharge(null));
        assertEquals("Invalid Order", exception.getMessage());
    }
    @Test
    void testEmptyOrdersThrowsException() {
        Exception exception = assertThrows(OrderException.class, () -> {
            deliveryService.calculateCharge(List.of()); });
        assertEquals("Invalid Order", exception.getMessage()); }

}
