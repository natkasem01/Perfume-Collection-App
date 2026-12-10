package com.example.wishlistservice;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;

    public WishlistService(WishlistRepository wishlistRepository) {
        this.wishlistRepository = wishlistRepository;
    }

    public WishlistItem saveToWishlist(Long userId, Long perfumeId, String notes) {
        if (wishlistRepository.existsByUserIdAndPerfumeId(userId, perfumeId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Perfume is already in this user's wishlist");
        }

        WishlistItem item = new WishlistItem(userId, perfumeId, notes);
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