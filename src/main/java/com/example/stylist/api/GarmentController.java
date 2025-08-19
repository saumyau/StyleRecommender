package com.example.stylist.api;

import com.example.stylist.domain.Garment;
import com.example.stylist.repo.GarmentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/garments")
public class GarmentController {
    private final GarmentRepo repo;
    public GarmentController(GarmentRepo repo) { this.repo = repo; }

    @PostMapping
    public Garment add(@RequestBody Garment g) { return repo.save(g); }

    @GetMapping
    public List<Garment> all() { return repo.findAll(); }
}