package com.firstclub.membership.repository;

import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.enums.TierLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MembershipTierRepository extends JpaRepository<MembershipTier, Long> {
    Optional<MembershipTier> findByTierLevel(TierLevel tierLevel);
}