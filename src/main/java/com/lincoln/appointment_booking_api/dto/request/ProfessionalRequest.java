package com.lincoln.appointment_booking_api.dto.request;

import jakarta.validation.constraints.*;
import java.util.Set;

public record ProfessionalRequest(
        @NotBlank @Size(max = 100) String name,
        @NotEmpty Set<@NotNull Long> serviceIds
) {}