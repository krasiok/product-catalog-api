package com.example.productcatalogapi.controller;

import com.example.productcatalogapi.dto.ProducerRequestDto;
import com.example.productcatalogapi.model.entity.Producer;

import com.example.productcatalogapi.repository.ProducerRepository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.transaction.annotation.Transactional;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProducerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProducerRepository producerRepository;


    @Test
    void shouldCreateProducer() throws Exception {
        ProducerRequestDto requestDto = ProducerRequestDto.builder().name("Lenovo").build();

        mockMvc.perform(post("/api/producers").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestDto))).andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists()).andExpect(jsonPath("$.name").value("Lenovo"));
    }

    @Test
    void shouldReturnBadRequestWhenNameIsBlank() throws Exception {
        ProducerRequestDto requestDto = ProducerRequestDto.builder().name("").build();

        mockMvc.perform(post("/api/producers").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestDto))).andExpect(status().isBadRequest());
    }


    @Test
    void shouldDeleteProducerSuccessfullyWhenNoProductsAttached() throws Exception {
        Producer producer = producerRepository.save(Producer.builder().name("Dell").build());

        mockMvc.perform(delete("/api/producers/" + producer.getId())).andExpect(status().isNoContent());
    }
}