package com.example.productcatalogapi.dto;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProducerResponseDto {
    private Long id;
    private String name;
}