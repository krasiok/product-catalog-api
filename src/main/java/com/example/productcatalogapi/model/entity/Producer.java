package com.example.productcatalogapi.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "producers")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}