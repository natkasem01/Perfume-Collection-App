package com.example.perfumeservice.wishlist;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    public record SaveWishlistRequest(Long userId, Long perfumeId, String notes) {}

    @PostMapping
    public ResponseEntity<WishlistItem> savePerfume(@RequestBody SaveWishlistRequest request) {
        WishlistItem saved = wishlistService.saveToWishlist(
                request.userId(),
                request.perfumeId(),
                request.notes()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<WishlistItem>> getWishlist(@PathVariable Long userId) {
        return ResponseEntity.ok(wishlistService.getUserWishlist(userId));
    }

    @DeleteMapping("/{userId}/perfumes/{perfumeId}")
    public String removePerfume(
            @PathVariable Long userId,
            @PathVariable Long perfumeId) {
        wishlistService.removeFromWishlist(userId, perfumeId);
        return "Perfume removed from wishlist";
    }
}