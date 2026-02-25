package com.realestate.realestate_platform.controller;


import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.realestate.realestate_platform.entity.Favorite;
import com.realestate.realestate_platform.service.FavoriteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PreAuthorize("hasRole('BUYER')")
    @PostMapping("/{propertyId}")
    public String add(@PathVariable Long propertyId, Authentication auth) {
        favoriteService.addFavorite(propertyId, auth.getName());
        return "Added to favorites";
    }

    @PreAuthorize("hasRole('BUYER')")
    @GetMapping
    public List<Favorite> list(Authentication auth) {
        return favoriteService.listFavorites(auth.getName());
    }
}
