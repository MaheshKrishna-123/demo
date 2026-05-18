package com.restapi.repository;

import com.restapi.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepository {

	private final Map<Long, User> userDatabase = new HashMap<>();

	public UserRepository() {

		// Dummy Users
		userDatabase.put(1L, new User(1L, "Mahesh", "mahesh@gmail.com", 25));

		userDatabase.put(2L, new User(2L, "Krishna", "krishna@gmail.com", 28));

		userDatabase.put(3L, new User(3L, "John", "john@gmail.com", 30));
	}

	// GET ALL USERS
	public List<User> getAllUsers() {
		return new ArrayList<>(userDatabase.values());
	}

	// GET USER BY ID
	public User getUserById(Long id) {
		return userDatabase.get(id);
	}

	// CREATE USER
	public User saveUser(User user) {
		userDatabase.put(user.getId(), user);
		return user;
	}

	// UPDATE USER
	public User updateUser(Long id, User user) {

		if (userDatabase.containsKey(id)) {
			user.setId(id);
			userDatabase.put(id, user);
			return user;
		}

		return null;
	}

	// DELETE USER
	public String deleteUser(Long id) {

		if (userDatabase.containsKey(id)) {
			userDatabase.remove(id);
			return "User Deleted Successfully";
		}

		return "User Not Found";
	}
}
