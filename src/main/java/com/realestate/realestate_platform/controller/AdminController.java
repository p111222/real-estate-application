package com.realestate.realestate_platform.controller;


import com.realestate.realestate_platform.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PropertyService propertyService;

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        propertyService.approveProperty(id);
        return "Approved";
    }
}
