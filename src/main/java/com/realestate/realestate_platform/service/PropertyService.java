package com.realestate.realestate_platform.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.realestate.realestate_platform.entity.Notification;
import com.realestate.realestate_platform.entity.Property;
import com.realestate.realestate_platform.entity.PropertyStatus;
import com.realestate.realestate_platform.entity.User;
import com.realestate.realestate_platform.repository.NotificationRepository;
import com.realestate.realestate_platform.repository.PropertyRepository;
import com.realestate.realestate_platform.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;
    private final NotificationRepository notificationRepository;

    public Property createProperty(Property property, String sellerEmail) {

        User seller = userRepository.findByEmail(sellerEmail).orElseThrow();
        property.setSeller(seller);
        property.setStatus(PropertyStatus.PENDING);

        return propertyRepository.save(property);
    }

    public List<Property> getApprovedProperties() {
        return propertyRepository.findByStatus(PropertyStatus.APPROVED);
    }

    public void approveProperty(Long id) {

        Property property = propertyRepository.findById(id).orElseThrow();
        property.setStatus(PropertyStatus.APPROVED);
        propertyRepository.save(property);

        Notification n = new Notification();
        n.setUser(property.getSeller());
        n.setMessage("Your property has been approved.");
        notificationRepository.save(n);
    }
}
