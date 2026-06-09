package com.firstclub.membership.entity;

import com.firstclub.membership.enums.TierLevel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "membership_tiers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembershipTier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false)
    private TierLevel tierLevel;

    private String name; // "Silver", "Gold", "Platinum"

    private Double discountPercentage;     // e.g., 5.0, 10.0, 15.0
    private Boolean freeDelivery;
    private Boolean exclusiveDeals;
    private Boolean prioritySupport;
    private Boolean earlyAccess;

    // Configurable criteria for tier upgrade
    private Integer minOrdersRequired;     // e.g., 5 orders
    private Double minOrderValueRequired;  // e.g., 5000.0 (monthly)
    private String eligibleCohort;         // e.g., "PREMIUM_COHORT"
}