package com.realestate.realestate_platform.controller;


import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.realestate.realestate_platform.entity.Property;
import com.realestate.realestate_platform.service.PropertyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @PreAuthorize("hasRole('SELLER')")
    @PostMapping
    public Property create(@RequestBody Property property, Authentication auth) {
        return propertyService.createProperty(property, auth.getName());
    }

    @GetMapping("/public")
    public List<Property> publicList() {
        return propertyService.getApprovedProperties();
    }
}
