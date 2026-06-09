package com.firstclub.membership.service.impl;

import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.TierLevel;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.repository.UserRepository;
import com.firstclub.membership.service.TierEvaluationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TierEvaluationServiceImpl implements TierEvaluationService {

    private final MembershipTierRepository tierRepository;
    private final UserRepository userRepository;

    @Override
    public TierLevel evaluateTier(User user) {
        // Evaluate from highest to lowest tier
        List<TierLevel> tiersHighToLow = Arrays.asList(
            TierLevel.PLATINUM, TierLevel.GOLD, TierLevel.SILVER
        );

        for (TierLevel level : tiersHighToLow) {
            MembershipTier tier = tierRepository.findByTierLevel(level)
                .orElseThrow(() -> new RuntimeException("Tier not configured: " + level));

            if (meetsAllCriteria(user, tier)) {
                return level;
            }
        }
        return TierLevel.SILVER;
    }

    private boolean meetsAllCriteria(User user, MembershipTier tier) {
        // Cohort check
        if (tier.getEligibleCohort() != null && !tier.getEligibleCohort().isEmpty()) {
            if (!tier.getEligibleCohort().equalsIgnoreCase(user.getCohort())) {
                return false;
            }
        }
        // Order count check
        if (tier.getMinOrdersRequired() != null && tier.getMinOrdersRequired() > 0) {
            if (user.getTotalOrders() < tier.getMinOrdersRequired()) {
                return false;
            }
        }
        // Order value check
        if (tier.getMinOrderValueRequired() != null && tier.getMinOrderValueRequired() > 0) {
            if (user.getTotalOrderValue() < tier.getMinOrderValueRequired()) {
                return false;
            }
        }
        return true;
    }

    @Override
    @Transactional
    public void evaluateAndUpgradeUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        TierLevel newTier = evaluateTier(user);
        if (!newTier.equals(user.getCurrentTier())) {
            log.info("Upgrading user {} from {} to {}", userId, user.getCurrentTier(), newTier);
            user.setCurrentTier(newTier);
            userRepository.save(user);
        }
    }
}