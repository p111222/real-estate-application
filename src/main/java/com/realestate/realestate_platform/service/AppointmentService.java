package com.realestate.realestate_platform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.realestate.realestate_platform.entity.Appointment;
import com.realestate.realestate_platform.entity.Property;
import com.realestate.realestate_platform.entity.User;
import com.realestate.realestate_platform.repository.AppointmentRepository;
import com.realestate.realestate_platform.repository.PropertyRepository;
import com.realestate.realestate_platform.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    public void schedule(Long propertyId, String buyerEmail) {

        User buyer = userRepository.findByEmail(buyerEmail).orElseThrow();
        Property property = propertyRepository.findById(propertyId).orElseThrow();

        Appointment a = new Appointment();
        a.setBuyer(buyer);
        a.setSeller(property.getSeller());
        a.setProperty(property);

        appointmentRepository.save(a);
    }

    public List<Appointment> sellerAppointments(String email) {
        User seller = userRepository.findByEmail(email).orElseThrow();
        return appointmentRepository.findBySeller(seller);
    }
}
