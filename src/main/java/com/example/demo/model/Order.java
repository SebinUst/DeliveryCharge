package com.example.demo.model;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private String id;
    private String customer;
    private Integer orderValue;
    private Boolean sameDay;
}
