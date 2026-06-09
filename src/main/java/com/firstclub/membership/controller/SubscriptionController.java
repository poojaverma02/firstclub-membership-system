package com.firstclub.membership.controller;

import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.UpgradeRequest;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    private final MembershipTierRepository tierRepository;

    @PostMapping("/subscribe")
    public ResponseEntity<Subscription> subscribe(@Valid @RequestBody SubscribeRequest request) {
        return ResponseEntity.ok(subscriptionService.subscribe(request));
    }

    @GetMapping("/active/{userId}")
    public ResponseEntity<Subscription> getActive(@PathVariable Long userId) {
        return ResponseEntity.ok(subscriptionService.getActiveSubscription(userId));
    }

    @PutMapping("/upgrade")
    public ResponseEntity<Subscription> upgrade(@Valid @RequestBody UpgradeRequest request) {
        return ResponseEntity.ok(subscriptionService.upgradeTier(request));
    }

    @PutMapping("/downgrade")
    public ResponseEntity<Subscription> downgrade(@Valid @RequestBody UpgradeRequest request) {
        return ResponseEntity.ok(subscriptionService.downgradeTier(request));
    }

    @DeleteMapping("/cancel/{userId}")
    public ResponseEntity<Subscription> cancel(@PathVariable Long userId) {
        return ResponseEntity.ok(subscriptionService.cancelSubscription(userId));
    }

    @GetMapping("/status/{userId}")
    public ResponseEntity<Map<String, Object>> getMembershipStatus(@PathVariable Long userId) {
        Subscription sub = subscriptionService.getActiveSubscription(userId);
        MembershipTier tier = tierRepository.findByTierLevel(sub.getTierLevel())
            .orElseThrow(() -> new RuntimeException("Tier not found"));
        return ResponseEntity.ok(Map.of(
            "userId", userId,
            "status", sub.getStatus(),
            "plan", sub.getPlan().getName(),
            "tier", sub.getTierLevel(),
            "startDate", sub.getStartDate().toString(),
            "expiresOn", sub.getEndDate().toString(),
            "discountPercentage", tier.getDiscountPercentage(),
            "freeDelivery", tier.getFreeDelivery(),
            "exclusiveDeals", tier.getExclusiveDeals(),
            "prioritySupport", tier.getPrioritySupport()
        ));
    }
}