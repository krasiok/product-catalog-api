package com.example.productcatalogapi.service;

import com.example.productcatalogapi.dto.ProducerRequestDto;
import com.example.productcatalogapi.dto.ProducerResponseDto;
import com.example.productcatalogapi.model.entity.Producer;
import com.example.productcatalogapi.repository.ProducerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProducerServiceTest {

    @Mock
    private ProducerRepository producerRepository;

    @InjectMocks
    private ProducerService producerService;

    @Test
    void shouldReturnAllProducers() {
        Producer producer1 = Producer.builder().id(1L).name("Apple").build();
        Producer producer2 = Producer.builder().id(2L).name("Samsung").build();
        when(producerRepository.findAll()).thenReturn(List.of(producer1, producer2));

        List<ProducerResponseDto> result = producerService.getAllProducers();

        assertEquals(2, result.size());
        assertEquals("Apple", result.get(0).getName());
        assertEquals("Samsung", result.get(1).getName());
    }

    @Test
    void shouldCreateProducer() {
        ProducerRequestDto requestDto = ProducerRequestDto.builder().name("Sony").build();
        Producer savedProducer = Producer.builder().id(1L).name("Sony").build();
        when(producerRepository.save(any(Producer.class))).thenReturn(savedProducer);

        ProducerResponseDto result = producerService.createProducer(requestDto);

        assertNotNull(result.getId());
        assertEquals("Sony", result.getName());
        verify(producerRepository, times(1)).save(any(Producer.class));
    }

    @Test
    void shouldUpdateProducerSuccessfully() {
        Long producerId = 1L;
        ProducerRequestDto requestDto = ProducerRequestDto.builder().name("Sony Updated").build();
        Producer existingProducer = Producer.builder().id(producerId).name("Sony").build();

        when(producerRepository.findById(producerId)).thenReturn(Optional.of(existingProducer));

        ProducerResponseDto result = producerService.updateProducer(producerId, requestDto);

        assertEquals("Sony Updated", result.getName());
        assertEquals(1L, result.getId());
        assertEquals("Sony Updated", existingProducer.getName());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistentProducer() {
        Long producerId = 99L;
        ProducerRequestDto requestDto = ProducerRequestDto.builder().name("Ghost").build();
        when(producerRepository.findById(producerId)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> producerService.updateProducer(producerId, requestDto)
        );
        assertEquals("Producer not found", exception.getMessage());
    }
}