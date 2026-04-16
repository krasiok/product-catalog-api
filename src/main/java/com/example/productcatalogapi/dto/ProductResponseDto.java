package com.example.productcatalogapi.dto;
import lombok.*;
import java.math.BigDecimal;
import java.util.Map;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String producerName;
    private Map<String,Object> attributes;
}