package com.example.perfumeservice.collection;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collections")
public class CollectionController {

    private final CollectionService collectionService;

    public CollectionController(CollectionService collectionService) {
        this.collectionService = collectionService;
    }

    public record AddCollectionRequest(Long userId, Long perfumeId, String collectionName) {}

    @PostMapping
    public ResponseEntity<CollectionItem> addPerfume(@RequestBody AddCollectionRequest request) {
        CollectionItem saved = collectionService.addToCollection(
                request.userId(),
                request.perfumeId(),
                request.collectionName()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CollectionItem>> getCollection(@PathVariable Long userId) {
        return ResponseEntity.ok(collectionService.getUserCollection(userId));
    }

    @DeleteMapping("/{userId}/perfumes/{perfumeId}")
    public String removePerfume(
            @PathVariable Long userId,
            @PathVariable Long perfumeId) {
        collectionService.removeFromCollection(userId, perfumeId);
        return "Perfume removed from collection";
    }
}