package com.example.demo.repository;

import com.example.demo.model.Wagon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WagonRepository extends JpaRepository<Wagon, Long> {
}
