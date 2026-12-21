package com.shopstream.common.events;

import java.time.Instant;

public record PaymentAuthorizedEvent(String orderId, String paymentId, Instant authorizedAt) {}
