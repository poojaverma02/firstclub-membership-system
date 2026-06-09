package com.firstclub.membership.service.impl;

import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.UpgradeRequest;
import com.firstclub.membership.entity.*;
import com.firstclub.membership.enums.*;
import com.firstclub.membership.repository.*;
import com.firstclub.membership.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;

    @Override
    @Transactional
    public Subscription subscribe(SubscribeRequest request) {
        User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));

        MembershipPlan plan = planRepository.findById(request.getPlanId())
            .orElseThrow(() -> new RuntimeException("Plan not found"));

        // Cancel any existing active subscription
        subscriptionRepository.findByUserIdAndStatus(user.getId(), SubscriptionStatus.ACTIVE)
            .ifPresent(existing -> {
                existing.setStatus(SubscriptionStatus.CANCELLED);
                existing.setCancelledAt(LocalDateTime.now());
                subscriptionRepository.save(existing);
            });

        LocalDateTime now = LocalDateTime.now();
        Subscription subscription = Subscription.builder()
            .user(user)
            .plan(plan)
            .tierLevel(user.getCurrentTier())
            .status(SubscriptionStatus.ACTIVE)
            .startDate(now)
            .endDate(now.plusDays(plan.getDuration().getDays()))
            .build();

        return subscriptionRepository.save(subscription);
    }

    @Override
    @Transactional
    public Subscription upgradeTier(UpgradeRequest request) {
        Subscription subscription = getActiveSubscription(request.getUserId());
        TierLevel newTier = request.getNewTier();

        if (newTier.getRank() <= subscription.getTierLevel().getRank()) {
            throw new RuntimeException("New tier must be higher than current tier for upgrade. Use downgrade instead.");
        }

        subscription.setTierLevel(newTier);
        User user = subscription.getUser();
        user.setCurrentTier(newTier);
        userRepository.save(user);

        return subscriptionRepository.save(subscription);
    }

    @Override
    @Transactional
    public Subscription downgradeTier(UpgradeRequest request) {
        Subscription subscription = getActiveSubscription(request.getUserId());
        TierLevel newTier = request.getNewTier();

        if (newTier.getRank() >= subscription.getTierLevel().getRank()) {
            throw new RuntimeException("New tier must be lower than current tier for downgrade. Use upgrade instead.");
        }

        subscription.setTierLevel(newTier);
        User user = subscription.getUser();
        user.setCurrentTier(newTier);
        userRepository.save(user);

        return subscriptionRepository.save(subscription);
    }

    @Override
    @Transactional
    public Subscription cancelSubscription(Long userId) {
        Subscription subscription = getActiveSubscription(userId);
        subscription.setStatus(SubscriptionStatus.CANCELLED);
        subscription.setCancelledAt(LocalDateTime.now());
        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription getActiveSubscription(Long userId) {
        return subscriptionRepository.findByUserIdAndStatus(userId, SubscriptionStatus.ACTIVE)
            .orElseThrow(() -> new RuntimeException("No active subscription found for user: " + userId));
    }
}