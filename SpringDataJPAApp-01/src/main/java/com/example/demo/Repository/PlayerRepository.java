package com.example.demo.Repository;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.Entity.Player;
	
public interface PlayerRepository extends CrudRepository<Player,Integer>{
	
}


