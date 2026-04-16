package com.example.productcatalogapi.repository;
import com.example.productcatalogapi.model.entity.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProducerRepository extends JpaRepository<Producer, Long> {
}