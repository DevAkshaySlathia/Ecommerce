package com.codingshuttle.ecommerce.order_service.dto;

import lombok.Data;

@Data
public class OrderRequestItemDto {

    private Long id;

    private String productName;

    private Double productPrice;

    private Integer quantity;
}
