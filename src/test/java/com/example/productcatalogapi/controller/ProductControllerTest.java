package com.example.productcatalogapi.controller;

import com.example.productcatalogapi.dto.ProductRequestDto;
import com.example.productcatalogapi.model.entity.Producer;
import com.example.productcatalogapi.model.entity.Product;
import com.example.productcatalogapi.repository.ProducerRepository;
import com.example.productcatalogapi.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProducerRepository producerRepository;

    @Autowired
    private ProductRepository productRepository;

    private Producer savedProducer;

    @BeforeEach
    void setUp() {
        savedProducer = producerRepository.save(Producer.builder().name("Asus").build());
    }

    @Test
    void shouldCreateProductWithDynamicAttributes() throws Exception {
        ProductRequestDto requestDto = ProductRequestDto.builder()
                .name("Zenbook")
                .description("Ultrabook")
                .price(new BigDecimal("1200.00"))
                .producerId(savedProducer.getId())
                .attributes(Map.of("RAM", "16GB", "CPU", "Intel i7"))
                .build();

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Zenbook"))
                .andExpect(jsonPath("$.attributes.RAM").value("16GB"))
                .andExpect(jsonPath("$.attributes.CPU").value("Intel i7"));
    }

    @Test
    void shouldFailValidationWhenPriceIsNegative() throws Exception {
        ProductRequestDto requestDto = ProductRequestDto.builder()
                .name("Zenbook")
                .price(new BigDecimal("-100.00"))
                .producerId(savedProducer.getId())
                .build();

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldFilterProductsByProducerId() throws Exception {
        Producer producer2 = producerRepository.save(Producer.builder().name("HP").build());

        productRepository.save(Product.builder()
                .name("Zenbook")
                .price(new BigDecimal("1200.00"))
                .producer(savedProducer)
                .build());

        mockMvc.perform(get("/api/products?producerId=" + savedProducer.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Zenbook"));

        mockMvc.perform(get("/api/products?producerId=" + producer2.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }
}