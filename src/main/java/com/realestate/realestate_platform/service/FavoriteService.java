package com.realestate.realestate_platform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.realestate.realestate_platform.entity.Favorite;
import com.realestate.realestate_platform.entity.Property;
import com.realestate.realestate_platform.entity.User;
import com.realestate.realestate_platform.repository.FavoriteRepository;
import com.realestate.realestate_platform.repository.PropertyRepository;
import com.realestate.realestate_platform.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    public void addFavorite(Long propertyId, String email) {

        User buyer = userRepository.findByEmail(email).orElseThrow();
        Property property = propertyRepository.findById(propertyId).orElseThrow();

        Favorite favorite = new Favorite();
        favorite.setBuyer(buyer);
        favorite.setProperty(property);

        favoriteRepository.save(favorite);
    }

    public List<Favorite> listFavorites(String email) {
        User buyer = userRepository.findByEmail(email).orElseThrow();
        return favoriteRepository.findByBuyer(buyer);
    }
}