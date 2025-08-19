package com.example.stylist.repo;

import com.example.stylist.domain.Garment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GarmentRepo extends JpaRepository<Garment, Long> {}