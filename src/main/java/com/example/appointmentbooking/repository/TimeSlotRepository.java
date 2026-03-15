package com.example.appointmentbooking.repository;

import com.example.appointmentbooking.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * TimeSlot Repository - Database access layer for TimeSlot entity
 */
@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByDoctorId(Long doctorId);

    List<TimeSlot> findByDoctorIdAndIsAvailableTrue(Long doctorId);

    List<TimeSlot> findByStartTimeGreaterThanEqualAndEndTimeLessThanEqual(LocalDateTime startTime, LocalDateTime endTime);

    List<TimeSlot> findByDoctorIdAndStartTimeGreaterThanEqualAndIsAvailableTrue(Long doctorId, LocalDateTime startTime);
}
