package com.hexaware.cricket_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.cricket_management.entity.Player;
import com.hexaware.cricket_management.exception.PlayerNotFoundException;
import com.hexaware.cricket_management.service.IPlayerService;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
@Autowired
IPlayerService service;
@PostMapping("/add")
public Player addPlayer(@RequestBody Player p)
{
	return service.addPlayer(p);
}

@PutMapping("/update/{playerId}")
public Player updatePlayer(@PathVariable("playerId") int playerId ,@RequestBody Player p) throws PlayerNotFoundException
{
	return service.updatePlayer(playerId,p);
}

@GetMapping("/getall")
public List<Player> getAllPlayers()
{
	return service.getAllPlayer();
}

@GetMapping("/get/{playerId}")
public Player getByPlayerId(@PathVariable("playerId") int playerId ) throws PlayerNotFoundException
{
	return service.getByPlayerId(playerId);
}

@DeleteMapping("/delete/{playerId}")
public String deleteByPlayerId(@PathVariable("playerId") int PlayerId) throws PlayerNotFoundException
{
	return service.deleteByPlayerId(PlayerId);
}
}
