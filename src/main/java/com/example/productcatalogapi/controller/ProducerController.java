package com.example.productcatalogapi.controller;

import com.example.productcatalogapi.dto.ProducerRequestDto;
import com.example.productcatalogapi.dto.ProducerResponseDto;
import com.example.productcatalogapi.service.ProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/producers")
@RequiredArgsConstructor
public class ProducerController {

    private final ProducerService producerService;

    @GetMapping
    public ResponseEntity<List<ProducerResponseDto>> getAllProducers() {
        return ResponseEntity.ok(producerService.getAllProducers());
    }

    @PostMapping
    public ResponseEntity<ProducerResponseDto> createProducer(@Valid @RequestBody ProducerRequestDto dto) {
        ProducerResponseDto createdProducer = producerService.createProducer(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProducer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProducerResponseDto> updateProducer(
            @PathVariable Long id,
            @Valid @RequestBody ProducerRequestDto dto) {
        ProducerResponseDto updatedProducer = producerService.updateProducer(id, dto);
        return ResponseEntity.ok(updatedProducer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProducer(@PathVariable Long id) {
        try {
            producerService.deleteProducer(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("The producer cannot be deleted. Products assigned to him exist in the system..");
        }
    }
}