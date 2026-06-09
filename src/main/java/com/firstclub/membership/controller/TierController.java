package com.firstclub.membership.controller;

import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.TierLevel;
import com.firstclub.membership.repository.UserRepository;
import com.firstclub.membership.service.TierEvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/tiers")
@RequiredArgsConstructor
public class TierController {

    private final TierEvaluationService tierEvaluationService;
    private final UserRepository userRepository;

    @GetMapping("/evaluate/{userId}")
    public ResponseEntity<Map<String, Object>> evaluateTier(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        TierLevel tier = tierEvaluationService.evaluateTier(user);
        return ResponseEntity.ok(Map.of(
            "userId", userId,
            "currentTier", user.getCurrentTier(),
            "eligibleTier", tier,
            "upgradeAvailable", !tier.equals(user.getCurrentTier())
        ));
    }

    @PostMapping("/evaluate-and-upgrade/{userId}")
    public ResponseEntity<String> evaluateAndUpgrade(@PathVariable Long userId) {
        tierEvaluationService.evaluateAndUpgradeUser(userId);
        return ResponseEntity.ok("Tier evaluation complete for user: " + userId);
    }
}