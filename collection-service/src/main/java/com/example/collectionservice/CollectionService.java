package com.example.collectionservice;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CollectionService {

    private final CollectionRepository collectionRepository;

    public CollectionService(CollectionRepository collectionRepository) {
        this.collectionRepository = collectionRepository;
    }

    public CollectionItem addToCollection(Long userId, Long perfumeId, String collectionName) {
        if (collectionRepository.existsByUserIdAndPerfumeId(userId, perfumeId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Perfume is already in this user's collection");
        }

        CollectionItem item = new CollectionItem(userId, collectionName, perfumeId);
        return collectionRepository.save(item);
    }

    public List<CollectionItem> getUserCollection(Long userId) {
        return collectionRepository.findByUserId(userId);
    }

    @Transactional
    public void removeFromCollection(Long userId, Long perfumeId) {
        if (!collectionRepository.existsByUserIdAndPerfumeId(userId, perfumeId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfume not found in user's collection");
        }
        collectionRepository.deleteByUserIdAndPerfumeId(userId, perfumeId);
    }
}