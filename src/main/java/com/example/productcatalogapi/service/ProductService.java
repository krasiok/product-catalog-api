package com.example.productcatalogapi.service;

import com.example.productcatalogapi.dto.ProductRequestDto;
import com.example.productcatalogapi.dto.ProductResponseDto;
import com.example.productcatalogapi.model.entity.Producer;
import com.example.productcatalogapi.model.entity.Product;
import com.example.productcatalogapi.repository.ProducerRepository;
import com.example.productcatalogapi.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProducerRepository producerRepository;

    public List<ProductResponseDto> getAllProducts(Long producerId) {
        List<Product> products;

        if (producerId != null) {
            products = productRepository.findByProducerIdWithProducers(producerId);
        } else {
            products = productRepository.findAllWithProducers();
        }

        return products.stream()
                .map(p -> ProductResponseDto.builder()
                        .id(p.getId())
                        .name(p.getName())
                        .description(p.getDescription())
                        .price(p.getPrice())
                        .producerName(p.getProducer().getName())
                        .attributes(p.getAttributes())
                        .build())
                .toList();
    }

    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Producer existingProducer = producerRepository.findById(dto.getProducerId())
                .orElseThrow(() -> new IllegalArgumentException("Producer not found"));

        Product product = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .producer(existingProducer)
                .attributes(dto.getAttributes() != null ? dto.getAttributes() : new HashMap<>())
                .build();

        Product savedProduct = productRepository.save(product);

        return ProductResponseDto.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .description(savedProduct.getDescription())
                .price(savedProduct.getPrice())
                .producerName(savedProduct.getProducer().getName())
                .attributes(savedProduct.getAttributes())
                .build();
    }

    @Transactional
    public ProductResponseDto updateProduct(Long productId, ProductRequestDto dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        Producer existingProducer = producerRepository.findById(dto.getProducerId())
                .orElseThrow(() -> new IllegalArgumentException("Producer not found"));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setProducer(existingProducer);
        if(dto.getAttributes() != null) {
            product.setAttributes(dto.getAttributes());
        }

        return ProductResponseDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .producerName(product.getProducer().getName())
                .attributes(product.getAttributes())
                .build();
    }

    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }
}