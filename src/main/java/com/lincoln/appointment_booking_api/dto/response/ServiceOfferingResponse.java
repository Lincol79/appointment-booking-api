package com.lincoln.appointment_booking_api.dto.response;

import com.lincoln.appointment_booking_api.entity.ServiceOffering;
import java.math.BigDecimal;

public record ServiceOfferingResponse(
        Long id,
        String name,
        String description,
        int durationMinutes,
        BigDecimal price
) {
    public static ServiceOfferingResponse from(ServiceOffering service) {
        return new ServiceOfferingResponse(
                service.getId(),
                service.getName(),
                service.getDescription(),
                service.getDurationMinutes(),
                service.getPrice()
        );
    }
}