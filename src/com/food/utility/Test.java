package com.food.utility;

import java.util.List;

import com.food.UserDAOImpl.UserDAOImpl;
import com.food.model.User;

public class Test {

	public static void main(String[] args) {
		
		
		//User user = new User("Steve","steve@gmail.com","steve123","Wingslide",987654);
		
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		
		// ADD USER
//		userDAOImpl.addUser(user);
//		System.out.println("User Added Successfully");
		
		
		// GET USER
//		User u = userDAOImpl.getUser(2);
//		System.out.println(u);
		
		// GET ALL USER
//		List<User> allUsers = userDAOImpl.getAllUsers();
//
//		for (User user : allUsers) {
//		    System.out.println(user);
//		}
		
		// UPDATE USER
//		User user = userDAOImpl.getUser(2);
//		user.setUserName("Jack Jack");
//		userDAOImpl.updateUser(user);
//		System.out.println("UPDATED");
		
		// DELETE USER
		userDAOImpl.deleteUser(1);
		System.out.println("DELETED");

	}

}
