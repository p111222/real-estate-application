package com.realestate.realestate_platform.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.realestate.realestate_platform.entity.Appointment;
import com.realestate.realestate_platform.entity.User;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findBySeller(User seller);
    List<Appointment> findByBuyer(User buyer);
}
