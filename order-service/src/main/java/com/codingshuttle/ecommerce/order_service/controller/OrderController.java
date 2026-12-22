
package com.codingshuttle.ecommerce.order_service.controller;

import com.codingshuttle.ecommerce.order_service.dto.OrderRequestDto;
import com.codingshuttle.ecommerce.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/helloOrders")
    public String helloOrder(){
        return "Hello from orders";
    }

    @GetMapping
    public ResponseEntity<List<OrderRequestDto>> getAllOrders() {

        List<OrderRequestDto> orders = orderService.getAllOrders();

        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderRequestDto> getOrderById(
            @PathVariable Long id) {

        OrderRequestDto order = orderService.getOrderById(id);

        return ResponseEntity.ok(order);
    }
}
