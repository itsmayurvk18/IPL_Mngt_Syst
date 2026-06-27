package com.tka.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Player;
import com.tka.service.PlayerService;

@RestController
public class PlayerController {

	private final PlayerService ps;

	public PlayerController(PlayerService ps) {
		super();
		this.ps = ps;
	}
	
	@PostMapping("/add-player")
	public Player addPlayer(@RequestBody Player player) {
		return ps.addPlayer(player);
	}
	
	@GetMapping("/name")
	public String getName() {
		return "Hello";
	}
	
	@PostMapping("/addAll-player")
	public List<Player>  addAllPlayer(@RequestBody List<Player> players) {
	 return	ps.addAllPlayer(players);
	}
	
	@GetMapping("getAll-Players")
	public List<Player> getAllPlayers(){
		List<Player> players= ps.getAllPlayers();
		 for (Player player : players) {
			System.out.println(player);
		}
		return players;
	}
	
	@DeleteMapping("delete-player/{id}")
	public String deletePlayer(@PathVariable int id) {
		ps.deletePlayer(id);
		return "Player Id-->" +id +"successfully deleted";
	}
	
	@GetMapping("/get-player-byName/{name}")
	public List<Player> getPlayerByName(@PathVariable String name) {
		return ps.getPlayerByName(name); 
	}
	
	@GetMapping("get-player-ByLocation/{location}")
	public List<Player> getPlayersByLocation(@PathVariable String location){
		return ps.getPlayersByLocation(location);
	}
	
	@GetMapping("salary-more-than/{runs}")
	public List<Player> getPlayerByRuns(@PathVariable int runs){
		return ps.getPlayerByRuns(runs);
	}
	
	@PutMapping("update-player")
	public Player updatePlayer(@RequestBody Player player) {
		return ps.updatePlayer(player);
	}
	
	@GetMapping("get-player-By-Jersey/{jerseyNo}")
	public List<Player> getPlayerByJerseyNo(@PathVariable int jerseyNo) {
		return ps.getPlayerByJerseyNo(jerseyNo);
	}
	
	@PutMapping("update-location/{id}")
	public Player updateLocation(@PathVariable int id,@RequestBody String location) {
		return ps.updateLocation(id,location);
	}
	
	@DeleteMapping("/delete-player-byLocation/{location}")
	public String deletePlayerByLocation(@PathVariable String location) {
		ps.deletePlayerByLocation(location);
		return "Players deleted successfully";
	}
	
	@PutMapping("increaseRuns/{runs}")
	public void increaseRuns(@PathVariable int runs) {
		ps.increaseRuns(runs);
	}
}
