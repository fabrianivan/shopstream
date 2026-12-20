package com.shopstream.common.events;

import java.time.Instant;

public record OrderCreatedEvent(String orderId, String customerId, String sku, int qty, Instant createdAt) {}
