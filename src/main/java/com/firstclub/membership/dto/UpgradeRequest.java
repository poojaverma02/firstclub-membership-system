package com.firstclub.membership.dto;

import com.firstclub.membership.enums.TierLevel;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpgradeRequest {
    @NotNull private Long userId;
    @NotNull private TierLevel newTier;
}