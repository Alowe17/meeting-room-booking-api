package com.company.booking.model.dto.room;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateRoomRq(
        @NotBlank(message = "Room name is required")
        @Size(max = 64)
        String name,

        @NotBlank(message = "Room description is required")
        @Size(max = 512)
        String description,

        @NotNull
        @Positive(message = "Capacity must be greater than zero")
        Integer capacity
) {}