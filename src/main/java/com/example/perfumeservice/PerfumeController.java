
package com.example.perfumeservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/perfumes")
public class PerfumeController {

    private final PerfumeRepository repository;

    public PerfumeController(PerfumeRepository repository) {
        this.repository = repository;
    }

    // GET - View all perfumes
    @GetMapping
    public List<Perfume> getAllPerfumes() {
        return repository.findAll();
    }

    // POST - Add a new perfume
    @PostMapping
    public Perfume addPerfume(@RequestBody Perfume perfume) {
        return repository.save(perfume);
    }

    // PUT - Update an existing perfume
    @PutMapping("/{id}")
    public Perfume updatePerfume(
            @PathVariable Long id,
            @RequestBody Perfume updatedPerfume) {

        Perfume perfume = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Perfume not found"));

        perfume.setName(updatedPerfume.getName());
        perfume.setBrand(updatedPerfume.getBrand());
        perfume.setScentType(updatedPerfume.getScentType());
        perfume.setPrice(updatedPerfume.getPrice());

        return repository.save(perfume);
    }

    // DELETE - Remove a perfume
    @DeleteMapping("/{id}")
    public void deletePerfume(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Perfume not found");
        }

        repository.deleteById(id);
    }
}
