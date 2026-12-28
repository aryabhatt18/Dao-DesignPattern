package com.food.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	private static final String URL = "jdbc:mysql://localhost:3306/designpattern_aug";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "root";
	private static Connection connection;
	
	public static Connection getConnection()
	{
		try
		{	//1.Load the Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2.Eshtablish Connection
			
			 connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return connection;
	}
}
