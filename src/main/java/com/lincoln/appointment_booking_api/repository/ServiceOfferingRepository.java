package com.lincoln.appointment_booking_api.repository;

import com.lincoln.appointment_booking_api.entity.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, Long> {

    List<ServiceOffering> findByActiveTrue();
}