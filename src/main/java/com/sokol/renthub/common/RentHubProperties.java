package com.sokol.renthub.common;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "renthub")
public record RentHubProperties(Reservation reservation, String supportEmail) {
    public record Reservation(
            int maxDays,
            Duration pendingTtl,
            int longRentalMinDays,
            int longRentalDiscountPercent) {}
}
