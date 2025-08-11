package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.Entity.Player;
import com.example.demo.Repository.PlayerRepository;


@SpringBootApplication
public class SpringDataJpaApp01Application {
     
	public static void main(String[] args) {
		
		ConfigurableApplicationContext context=SpringApplication.run(SpringDataJpaApp01Application.class, args);
		
		PlayerRepository playerRepository=context.getBean(PlayerRepository.class);
		
		Player p1=new Player();
		p1.setPlayername("Priya");
		p1.setPlayerAge(21);
		p1.setPlayerlocation("Guntur");
		p1.setPlayerid(1);
		p1.setPlayername("Deepu");
		

		playerRepository.save(p1);  //upsert method
		System.out.println("Record inserted successfully");
	}

}
