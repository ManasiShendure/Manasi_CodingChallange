package com.hexaware.cricket_management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cricket_management.entity.Player;
@Repository
public interface PlayerRepo extends JpaRepository<Player,Integer> {

}
