package com.example.collectionservice;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "personal_collections",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "perfume_id"})
)
public class CollectionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "collection_name")
    private String collectionName;

    @Column(name = "perfume_id", nullable = false)
    private Long perfumeId;

    @Column(name = "added_at", nullable = false)
    private LocalDateTime addedAt;

    public CollectionItem() {}

    public CollectionItem(Long userId, String collectionName, Long perfumeId) {
        this.userId = userId;
        this.collectionName = (collectionName == null || collectionName.isBlank()) ? "My Collection" : collectionName;
        this.perfumeId = perfumeId;
        this.addedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getCollectionName() { return collectionName; }
    public void setCollectionName(String collectionName) { this.collectionName = collectionName; }

    public Long getPerfumeId() { return perfumeId; }
    public void setPerfumeId(Long perfumeId) { this.perfumeId = perfumeId; }

    public LocalDateTime getAddedAt() { return addedAt; }
    public void setAddedAt(LocalDateTime addedAt) { this.addedAt = addedAt; }
}