package com.restapi.service;

import com.restapi.model.User;
import com.restapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;

	public List<User> getAllUsers() {
		return repository.getAllUsers();
	}

	public User getUserById(Long id) {
		return repository.getUserById(id);
	}

	public User createUser(User user) {
		return repository.saveUser(user);
	}

	public User updateUser(Long id, User user) {
		return repository.updateUser(id, user);
	}

	public String deleteUser(Long id) {
		return repository.deleteUser(id);
	}
}
