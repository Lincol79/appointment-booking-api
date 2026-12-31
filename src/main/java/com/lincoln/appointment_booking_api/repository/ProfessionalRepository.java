package com.lincoln.appointment_booking_api.repository;

import com.lincoln.appointment_booking_api.entity.Professional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfessionalRepository extends JpaRepository<Professional, Long> {

    List<Professional> findByActiveTrue();
}