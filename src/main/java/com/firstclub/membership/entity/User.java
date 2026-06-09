package com.firstclub.membership.entity;

import com.firstclub.membership.enums.TierLevel;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    private String name;

    @Enumerated(EnumType.STRING)
    private TierLevel currentTier = TierLevel.SILVER;

    private Integer totalOrders = 0;
    private Double totalOrderValue = 0.0;
    private String cohort; // e.g., "PREMIUM_COHORT", "STUDENT"

    private LocalDateTime createdAt = LocalDateTime.now();
}