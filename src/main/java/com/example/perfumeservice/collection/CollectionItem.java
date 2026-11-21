package com.example.perfumeservice.collection;

import com.example.perfumeservice.Perfume;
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

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "perfume_id", nullable = false)
    private Perfume perfume;

    @Column(name = "added_at", nullable = false)
    private LocalDateTime addedAt;

    public CollectionItem() {}

    public CollectionItem(Long userId, String collectionName, Perfume perfume) {
        this.userId = userId;
        this.collectionName = (collectionName == null || collectionName.isBlank()) ? "My Collection" : collectionName;
        this.perfume = perfume;
        this.addedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getCollectionName() { return collectionName; }
    public void setCollectionName(String collectionName) { this.collectionName = collectionName; }

    public Perfume getPerfume() { return perfume; }
    public void setPerfume(Perfume perfume) { this.perfume = perfume; }

    public LocalDateTime getAddedAt() { return addedAt; }
    public void setAddedAt(LocalDateTime addedAt) { this.addedAt = addedAt; }
}