package com.food.utility;

import com.food.UserDAOImpl.UserDAOImpl;
import com.food.model.User;

public class Test {

	public static void main(String[] args) {
		
		User user = new User("Alex","alex@gmail.com","alexA123","Wingslide",123456);
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		userDAOImpl.addUser(user);
		System.out.println("User Added Successfully");

	}

}
