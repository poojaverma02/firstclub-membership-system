package com.firstclub.membership.entity;

import com.firstclub.membership.enums.PlanDuration;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "membership_plans")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembershipPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // e.g., "Monthly Basic"

    @Enumerated(EnumType.STRING)
    private PlanDuration duration;

    private Double price; // e.g., 99.0, 249.0, 899.0

    private Boolean isActive = true;

    private String description;
}