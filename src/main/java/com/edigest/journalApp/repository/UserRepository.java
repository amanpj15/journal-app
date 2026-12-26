package com.edigest.journalApp.repository;


import com.edigest.journalApp.entity.User;

import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, String>{
	User findByUserName(String username);

	void deleteByUserName(String name);
}
