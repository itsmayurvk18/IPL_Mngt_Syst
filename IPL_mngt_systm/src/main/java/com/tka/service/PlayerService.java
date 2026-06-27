package com.tka.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tka.entity.Player;
import com.tka.repository.PlayerRepository;

@Service
public class PlayerService {

	private final PlayerRepository pr;

	public PlayerService(PlayerRepository pr) {
		super();
		this.pr = pr;
	}
	
	public Player addPlayer(Player player) {
		return pr.addPlayer(player);
	}

	public List<Player> addAllPlayer(List<Player> players) {
		 return pr.addAllPlayer(players);
	}
	
	public List<Player> getAllPlayers(){
		return pr.getAllPlayers();
	}

	public void deletePlayer(int id) {
		 pr.deletePlayer(id);
	}

	public List<Player> getPlayerByName(String name) {
		return pr.getPlayerByName(name);
	}

	public List<Player> getPlayersByLocation(String location) {
		 return pr.getPlayersByLocation(location);
	}

	public List<Player> getPlayerByRuns(int runs) {
		 return pr.getPlayerByRuns(runs);
	}

	public Player updatePlayer(Player player) {
		return  pr.updatePlayer( player) ;
	}

	public List<Player> getPlayerByJerseyNo(int jerseyNo) {
		return  pr.getPlayerByJerseyNo(jerseyNo);
	}

	public Player updateLocation(int id,String location) {
		return  pr.updateLocation(id,location);
	}

	public void deletePlayerByLocation(String location) {
		 pr.deletePlayerByLocation(location);
	}

	public void increaseRuns(int runs) {
		 pr.increaseRuns(runs);
		 
	}
	
}
