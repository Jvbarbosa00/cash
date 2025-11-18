package com.example.cash.repository;

import com.example.cash.model.ConversionRates;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversionRepository extends JpaRepository<ConversionRates, Long> {
}
