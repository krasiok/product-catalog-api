package com.example.productcatalogapi.service;

import com.example.productcatalogapi.dto.ProductRequestDto;
import com.example.productcatalogapi.dto.ProductResponseDto;
import com.example.productcatalogapi.model.entity.Producer;
import com.example.productcatalogapi.model.entity.Product;
import com.example.productcatalogapi.repository.ProducerRepository;
import com.example.productcatalogapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProducerRepository producerRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldReturnAllProductsWhenProducerIdIsNull() {
        Producer producer = Producer.builder().id(1L).name("Apple").build();
        Product product = Product.builder().id(1L).name("iPhone").producer(producer).build();
        when(productRepository.findAllWithProducers()).thenReturn(List.of(product));

        List<ProductResponseDto> result = productService.getAllProducts(null);

        assertEquals(1, result.size());
        verify(productRepository, times(1)).findAllWithProducers();
        verify(productRepository, never()).findByProducerIdWithProducers(any());
    }

    @Test
    void shouldReturnFilteredProductsWhenProducerIdIsProvided() {
        Long filterId = 1L;
        Producer producer = Producer.builder().id(filterId).name("Apple").build();
        Product product = Product.builder().id(1L).name("iPhone").producer(producer).build();
        when(productRepository.findByProducerIdWithProducers(filterId)).thenReturn(List.of(product));

        List<ProductResponseDto> result = productService.getAllProducts(filterId);

        assertEquals(1, result.size());
        assertEquals("Apple", result.get(0).getProducerName());
        verify(productRepository, times(1)).findByProducerIdWithProducers(filterId);
        verify(productRepository, never()).findAllWithProducers();
    }

    @Test
    void shouldCreateProductSuccessfully() {
        Producer producer = Producer.builder().id(1L).name("Apple").build();
        ProductRequestDto requestDto = ProductRequestDto.builder()
                .name("MacBook")
                .price(new BigDecimal("2000.00"))
                .producerId(1L)
                .attributes(new HashMap<>())
                .build();

        Product savedProduct = Product.builder().id(1L).name("MacBook").producer(producer).build();

        when(producerRepository.findById(1L)).thenReturn(Optional.of(producer));
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponseDto result = productService.createProduct(requestDto);

        assertNotNull(result.getId());
        assertEquals("MacBook", result.getName());
        assertEquals("Apple", result.getProducerName());
    }

    @Test
    void shouldThrowExceptionWhenCreatingProductWithNonExistentProducer() {
        ProductRequestDto requestDto = ProductRequestDto.builder().producerId(99L).build();
        when(producerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> productService.createProduct(requestDto));
        verify(productRepository, never()).save(any());
    }
}