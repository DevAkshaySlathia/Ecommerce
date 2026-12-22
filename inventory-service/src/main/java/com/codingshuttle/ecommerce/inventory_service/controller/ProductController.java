package com.codingshuttle.ecommerce.inventory_service.controller;

import com.codingshuttle.ecommerce.inventory_service.dto.ProductDto;
import com.codingshuttle.ecommerce.inventory_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllInventory(){
        List<ProductDto> products = productService.getAllInventory();

        return ResponseEntity.ok(products);
    }

    @GetMapping("/fetchOrder")
    public String fetchOrder(){
       ServiceInstance serviceInstance =  discoveryClient.getInstances("order-service").getFirst();
       String response = restClient.get()
               .uri(serviceInstance.getUri()+"/orders/helloOrders")
               .retrieve()
               .body(String.class);

       return response;

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ProductDto> getInventory(@PathVariable Long id){
        ProductDto product = productService.getProductById(id);

        return ResponseEntity.ok(product);
    }
}
