package com.lincoln.appointment_booking_api.dto.response;

import com.lincoln.appointment_booking_api.entity.Professional;
import java.util.List;

public record ProfessionalResponse(
        Long id,
        String name,
        List<ServiceOfferingResponse> services
) {
    public static ProfessionalResponse from(Professional professional) {
        return new ProfessionalResponse(
                professional.getId(),
                professional.getName(),
                professional.getServices().stream()
                        .map(ServiceOfferingResponse::from)
                        .toList()
        );
    }
}