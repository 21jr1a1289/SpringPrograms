package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="CRICKET_PLAYERS")
public class Player {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name="PLAYER_ID")
	private Integer playerid;
	
    @Column(name="PLAYER_NAME")
	private String playername;
	
    @Column(name="PLAYER_AGE")
	private Integer playerAge;
	
    @Column(name="PLAYER_LOCATION")
	private String playerlocation;
    
    public Integer getPlayerId() {
    	return playerid;
    }
    
    public String getPlayerName() {
    	return playername;
    }
    
    public Integer getPlayerAge() {
    	return playerAge;
    }
    
    public String getPlayerLocation() {
    	return playerlocation;
    }
    
    
    public void setPlayerid(Integer playerid) {
		this.playerid = playerid;
	}

	public void setPlayername(String playername) {
		this.playername = playername;
	}

	public void setPlayerAge(Integer playerAge) {
		this.playerAge = playerAge;
	}

	public void setPlayerlocation(String playerlocation) {
		this.playerlocation = playerlocation;
	}

	@Override
	public String toString() {
		return "Player [playerid=" + playerid + ", playername=" + playername + ", playerAge=" + playerAge
				+ ", playerlocation=" + playerlocation + "]";
	}
    
	
}
