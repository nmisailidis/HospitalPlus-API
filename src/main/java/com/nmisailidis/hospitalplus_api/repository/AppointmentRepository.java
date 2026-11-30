package com.nmisailidis.hospitalplus_api.repository;

import com.nmisailidis.hospitalplus_api.entity.Appointment;
import com.nmisailidis.hospitalplus_api.entity.Doctor;
import com.nmisailidis.hospitalplus_api.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorAndAppointmentDateBetween(Doctor doctor, LocalDateTime start, LocalDateTime end);

    @Query("select a from Appointment a where a.status = :status")
    List<Appointment> findByStatusValue(@Param("status") Status status);
}
