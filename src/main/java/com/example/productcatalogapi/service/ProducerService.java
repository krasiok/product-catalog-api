package com.example.productcatalogapi.service;

import com.example.productcatalogapi.dto.ProducerRequestDto;
import com.example.productcatalogapi.dto.ProducerResponseDto;
import com.example.productcatalogapi.model.entity.Producer;
import com.example.productcatalogapi.repository.ProducerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final ProducerRepository producerRepository;

    public List<ProducerResponseDto> getAllProducers() {
        return producerRepository.findAll().stream()
                .map(producer -> ProducerResponseDto.builder()
                        .id(producer.getId())
                        .name(producer.getName())
                        .build())
                .toList();
    }

    @Transactional
    public ProducerResponseDto createProducer(ProducerRequestDto dto) {
        Producer producer = Producer.builder()
                .name(dto.getName())
                .build();

        Producer savedProducer = producerRepository.save(producer);

        return ProducerResponseDto.builder()
                .id(savedProducer.getId())
                .name(savedProducer.getName())
                .build();
    }

    @Transactional
    public ProducerResponseDto updateProducer(Long producerId, ProducerRequestDto dto) {
        Producer existingProducer = producerRepository.findById(producerId)
                .orElseThrow(() -> new IllegalArgumentException("Producer not found"));

        existingProducer.setName(dto.getName());

        return ProducerResponseDto.builder()
                .id(existingProducer.getId())
                .name(existingProducer.getName())
                .build();
    }

    public void deleteProducer(Long producerId) {
        producerRepository.deleteById(producerId);
    }
}