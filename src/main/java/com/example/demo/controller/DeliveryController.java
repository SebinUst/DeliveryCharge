package com.example.demo.controller;

import com.example.demo.model.Request;
import com.example.demo.model.DeliveryResponse;
import com.example.demo.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeliveryController {

    @Autowired
    public DeliveryService deliveryService;

    @PostMapping("/delivery-fee")
    public ResponseEntity<DeliveryResponse> highest(@RequestBody Request objects) {

        DeliveryResponse response = DeliveryResponse.builder()
                .delivery(deliveryService.calculateCharge(objects.getObjects())).build();

        return ResponseEntity.ok(response);
    }
}
