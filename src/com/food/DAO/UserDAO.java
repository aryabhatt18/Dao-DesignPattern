	
	package com.food.DAO;
	
	import java.util.List;

	import com.food.model.User;
	
	public interface UserDAO {
	
		void addUser(User user);
		void updateUser(int userId);
		void deleteUser(int userId);
		User getUser(int userId);
		List<User>getAllUser();
	}
