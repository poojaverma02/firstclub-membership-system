package com.firstclub.membership.service;

import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.UpgradeRequest;
import com.firstclub.membership.entity.Subscription;

public interface SubscriptionService {
    Subscription subscribe(SubscribeRequest request);
    Subscription upgradeTier(UpgradeRequest request);
    Subscription downgradeTier(UpgradeRequest request);
    Subscription cancelSubscription(Long userId);
    Subscription getActiveSubscription(Long userId);
}