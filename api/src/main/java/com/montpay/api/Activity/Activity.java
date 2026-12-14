package com.montpay.api.Activity;

import com.montpay.api.Transaction.Transaction;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "value_in_cents", nullable = false)
    private Integer valueInCents;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ActivityType type;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Activity(UUID id, Integer valueInCents, ActivityType type, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.valueInCents = valueInCents;
        this.type = type;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
