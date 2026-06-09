package com.firstclub.membership.controller;

import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/membership")
@RequiredArgsConstructor
public class MembershipPlanController {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;

    @GetMapping("/plans")
    public ResponseEntity<List<MembershipPlan>> getActivePlans() {
        return ResponseEntity.ok(planRepository.findByIsActiveTrue());
    }

    @GetMapping("/tiers")
    public ResponseEntity<List<MembershipTier>> getAllTiers() {
        return ResponseEntity.ok(tierRepository.findAll());
    }
}