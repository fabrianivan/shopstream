package com.shopstream.common.events;

import java.time.Instant;

public record InventoryReservedEvent(String orderId, String sku, int qty, Instant reservedAt) {}
