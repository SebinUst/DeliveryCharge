package com.example.demo.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DeliveryCharge {

    private String id;
    private String customer;
    private Integer deliveryFee;
}
