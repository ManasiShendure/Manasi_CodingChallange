package com.hexaware.cricket_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cricket_management.entity.Player;
import com.hexaware.cricket_management.exception.PlayerNotFoundException;
import com.hexaware.cricket_management.repo.PlayerRepo;
@Service
public class PlayerServiceImpl implements IPlayerService {
@Autowired 
PlayerRepo repo;

	@Override
	public Player addPlayer(Player p) {
		// TODO Auto-generated method stub
		return repo.save(p);
	}

	@Override
	public Player updatePlayer(int playerId,Player p) throws PlayerNotFoundException {
		// TODO Auto-generated method stub
//		return repo.save(p);
		Player player = repo.findById(playerId).orElseThrow(() -> new PlayerNotFoundException());
	    player.setPlayerName(p.getPlayerName());
	    player.setJerseyNumber(p.getJerseyNumber());
	    player.setRole(p.getRole());
	    player.setTotalMatches(p.getTotalMatches());
	    player.setTeamName(p.getTeamName());
	    player.setStateName(p.getStateName());
	    player.setDescription(p.getDescription());
	    return repo.save(player);		
	}

	@Override
	public List<Player> getAllPlayer() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Player getByPlayerId(int playerId) throws PlayerNotFoundException {
		// TODO Auto-generated method stub
		return repo.findById(playerId).orElseThrow(() -> new PlayerNotFoundException());
	}

	@Override
	public String deleteByPlayerId(int playerId) throws PlayerNotFoundException {
		// TODO Auto-generated method stub
		if(repo.existsById(playerId))
		{
			repo.deleteById(playerId);
			return "Player deleted Sucessfully";
		}
		else
		{
			throw new PlayerNotFoundException();
		}
	}

}
