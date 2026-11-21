package com.example.perfumeservice.collection;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CollectionRepository extends JpaRepository<CollectionItem, Long> {
    List<CollectionItem> findByUserId(Long userId);
    boolean existsByUserIdAndPerfumeId(Long userId, Long perfumeId);
    void deleteByUserIdAndPerfumeId(Long userId, Long perfumeId);
}