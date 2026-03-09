package com.hexaware.cricket_management.service;

import java.util.List;

import com.hexaware.cricket_management.entity.Player;
import com.hexaware.cricket_management.exception.PlayerNotFoundException;

public interface IPlayerService {

public Player addPlayer(Player p);
public Player updatePlayer(int playerId,Player p) throws PlayerNotFoundException;
public List<Player> getAllPlayer();
public Player getByPlayerId(int playerId) throws PlayerNotFoundException;
public String deleteByPlayerId(int playerId) throws PlayerNotFoundException;

}
