package com.example.sringBootCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sringBootCrud.model.user;

public interface userRep extends JpaRepository<user, Integer>{
	user findByemail(String email);
}
