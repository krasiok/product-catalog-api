package com.example.productcatalogapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProducerRequestDto {

    @NotBlank(message = "Producer name cannot be blank")
    private String name;
}