package com.codingshuttle.ecommerce.order_service.service;

import com.codingshuttle.ecommerce.order_service.dto.OrderRequestDto;
import com.codingshuttle.ecommerce.order_service.entity.Orders;
import com.codingshuttle.ecommerce.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;

    @Transactional(readOnly = true)
    public List<OrderRequestDto> getAllOrders(){
        log.info("fetching all orders");
        List<Orders> orders = orderRepository.findAll();
        return orders.stream()
                .map(orders1 -> modelMapper.map(orders1, OrderRequestDto.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderRequestDto getOrderById(Long id){

        log.info("Fetching order by id");
        Orders order = orderRepository.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        return modelMapper.map(order, OrderRequestDto.class);
    }
}
