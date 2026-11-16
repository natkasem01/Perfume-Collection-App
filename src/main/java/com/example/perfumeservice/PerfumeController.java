
package com.example.perfumeservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/perfumes")
public class PerfumeController {

    private final PerfumeRepository repository;

    public PerfumeController(PerfumeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Perfume> getAllPerfumes() {
        return repository.findAll();
    }

    @PostMapping
    public Perfume addPerfume(@RequestBody Perfume perfume) {
        return repository.save(perfume);
    }
}
