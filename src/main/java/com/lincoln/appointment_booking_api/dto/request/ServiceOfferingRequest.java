package com.lincoln.appointment_booking_api.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ServiceOfferingRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        @NotNull @Positive Integer durationMinutes,
        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal price
) {}