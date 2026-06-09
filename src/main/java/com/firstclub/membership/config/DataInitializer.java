package com.firstclub.membership.config;

import com.firstclub.membership.entity.*;
import com.firstclub.membership.enums.*;
import com.firstclub.membership.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) {
        // Create plans
        planRepository.save(MembershipPlan.builder()
            .name("Monthly Plan").duration(PlanDuration.MONTHLY)
            .price(99.0).isActive(true).description("Basic monthly membership").build());
        planRepository.save(MembershipPlan.builder()
            .name("Quarterly Plan").duration(PlanDuration.QUARTERLY)
            .price(249.0).isActive(true).description("Save 16% with quarterly").build());
        planRepository.save(MembershipPlan.builder()
            .name("Yearly Plan").duration(PlanDuration.YEARLY)
            .price(899.0).isActive(true).description("Best value - save 25%").build());

        // Create tiers (configurable criteria)
        tierRepository.save(MembershipTier.builder()
            .tierLevel(TierLevel.SILVER).name("Silver")
            .discountPercentage(5.0).freeDelivery(false)
            .exclusiveDeals(false).prioritySupport(false).earlyAccess(false)
            .minOrdersRequired(0).minOrderValueRequired(0.0).build());

        tierRepository.save(MembershipTier.builder()
            .tierLevel(TierLevel.GOLD).name("Gold")
            .discountPercentage(10.0).freeDelivery(true)
            .exclusiveDeals(true).prioritySupport(false).earlyAccess(false)
            .minOrdersRequired(5).minOrderValueRequired(2000.0).build());

        tierRepository.save(MembershipTier.builder()
            .tierLevel(TierLevel.PLATINUM).name("Platinum")
            .discountPercentage(15.0).freeDelivery(true)
            .exclusiveDeals(true).prioritySupport(true).earlyAccess(true)
            .minOrdersRequired(20).minOrderValueRequired(10000.0).build());

        // Sample users
        userRepository.save(User.builder()
            .name("Alice (Silver)").email("alice@example.com")
            .totalOrders(2).totalOrderValue(500.0).currentTier(TierLevel.SILVER).build());
        userRepository.save(User.builder()
            .name("Bob (Gold eligible)").email("bob@example.com")
            .totalOrders(8).totalOrderValue(3000.0).currentTier(TierLevel.SILVER).build());
        userRepository.save(User.builder()
            .name("Carol (Platinum eligible)").email("carol@example.com")
            .totalOrders(25).totalOrderValue(15000.0).currentTier(TierLevel.GOLD).build());
    }
}