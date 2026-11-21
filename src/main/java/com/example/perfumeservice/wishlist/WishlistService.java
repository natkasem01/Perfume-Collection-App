package com.example.perfumeservice.wishlist;

import com.example.perfumeservice.Perfume;
import com.example.perfumeservice.PerfumeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final PerfumeRepository perfumeRepository;

    public WishlistService(WishlistRepository wishlistRepository, PerfumeRepository perfumeRepository) {
        this.wishlistRepository = wishlistRepository;
        this.perfumeRepository = perfumeRepository;
    }

    public WishlistItem saveToWishlist(Long userId, Long perfumeId, String notes) {
        if (wishlistRepository.existsByUserIdAndPerfumeId(userId, perfumeId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Perfume is already in this user's wishlist");
        }

        Perfume perfume = perfumeRepository.findById(perfumeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfume not found with ID: " + perfumeId));

        WishlistItem item = new WishlistItem(userId, perfume, notes);
        return wishlistRepository.save(item);
    }

    public List<WishlistItem> getUserWishlist(Long userId) {
        return wishlistRepository.findByUserId(userId);
    }

    @Transactional
    public void removeFromWishlist(Long userId, Long perfumeId) {
        if (!wishlistRepository.existsByUserIdAndPerfumeId(userId, perfumeId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfume not found in user's wishlist");
        }
        wishlistRepository.deleteByUserIdAndPerfumeId(userId, perfumeId);
    }
}