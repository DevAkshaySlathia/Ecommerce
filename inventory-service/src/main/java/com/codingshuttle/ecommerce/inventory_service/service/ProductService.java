package com.codingshuttle.ecommerce.inventory_service.service;

import com.codingshuttle.ecommerce.inventory_service.dto.ProductDto;
import com.codingshuttle.ecommerce.inventory_service.entity.Product;
import com.codingshuttle.ecommerce.inventory_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductDto> getAllInventory(){
        log.info("Fetching all the inventories");
        List<Product> product = productRepository.findAll();

        return product.stream().
                map(product1-> modelMapper.map(product1, ProductDto.class)).
                toList();
    }

    public ProductDto getProductById(Long id){
        log.info("Fetching the inventory by Id");
        Optional<Product> product = productRepository.findById(id);

        return product.map(product1 -> modelMapper.map(product1, ProductDto.class)).
                orElseThrow( ()-> new RuntimeException("Inventory not found"));
    }
}
