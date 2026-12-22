package com.codingshuttle.ecommerce.order_service.entity;

import com.codingshuttle.ecommerce.order_service.constants.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

import java.util.List;

@Getter
@Setter
@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    private Double totalAmount;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<OrderItem> items;
}
