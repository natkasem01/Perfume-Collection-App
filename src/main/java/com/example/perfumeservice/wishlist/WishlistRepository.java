package com.example.perfumeservice.wishlist;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WishlistRepository extends JpaRepository<WishlistItem, Long> {
    List<WishlistItem> findByUserId(Long userId);
    boolean existsByUserIdAndPerfumeId(Long userId, Long perfumeId);
    void deleteByUserIdAndPerfumeId(Long userId, Long perfumeId);
}