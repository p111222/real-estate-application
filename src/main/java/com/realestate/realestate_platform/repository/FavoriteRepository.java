package com.realestate.realestate_platform.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.realestate.realestate_platform.entity.Favorite;
import com.realestate.realestate_platform.entity.User;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByBuyer(User buyer);
}
