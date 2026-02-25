package com.realestate.realestate_platform.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.realestate.realestate_platform.entity.Appointment;
import com.realestate.realestate_platform.service.AppointmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PreAuthorize("hasRole('BUYER')")
    @PostMapping("/{propertyId}")
    public String schedule(@PathVariable Long propertyId, Authentication auth) {
        appointmentService.schedule(propertyId, auth.getName());
        return "Appointment scheduled";
    }

    @PreAuthorize("hasRole('SELLER')")
    @GetMapping
    public List<Appointment> sellerAppointments(Authentication auth) {
        return appointmentService.sellerAppointments(auth.getName());
    }
}
