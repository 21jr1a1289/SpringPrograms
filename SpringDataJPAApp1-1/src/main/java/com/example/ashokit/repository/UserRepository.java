package com.example.ashokit.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.ashokit.entity.User;
 
public interface UserRepository extends CrudRepository<User,Integer>{

}
