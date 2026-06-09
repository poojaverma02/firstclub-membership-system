package com.firstclub.membership.service;

import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.TierLevel;

public interface TierEvaluationService {
    TierLevel evaluateTier(User user);
    void evaluateAndUpgradeUser(Long userId);
}