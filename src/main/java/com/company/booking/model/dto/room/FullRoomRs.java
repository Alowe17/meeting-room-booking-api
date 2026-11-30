package com.company.booking.model.dto.room;

import java.time.Instant;

public record FullRoomRs (Long id, String name, String description, Instant created) {}