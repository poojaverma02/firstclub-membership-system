package com.firstclub.membership.config;

import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscriptionExpiryScheduler {

    private final SubscriptionRepository subscriptionRepository;

    @Scheduled(fixedRate = 3600000)
    @Transactional
    public void expireSubscriptions() {
        var expired = subscriptionRepository.findByStatusAndEndDateBefore(
            SubscriptionStatus.ACTIVE, LocalDateTime.now()
        );
        expired.forEach(s -> {
            s.setStatus(SubscriptionStatus.EXPIRED);
            log.info("Expired subscription {} for user {}", s.getId(), s.getUser().getId());
        });
        subscriptionRepository.saveAll(expired);
        log.info("Expiry check done. {} subscriptions expired.", expired.size());
    }
}