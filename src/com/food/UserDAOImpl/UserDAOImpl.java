	
	package com.food.UserDAOImpl;

	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.SQLException;
	import java.sql.Timestamp;
	import java.util.List;
	import com.food.DAO.UserDAO;
	import com.food.model.User;
	import com.food.utility.DBConnection;

	public class UserDAOImpl implements UserDAO{

		@Override
		public void addUser(User user) {
			
			String query = "INSERT INTO user(userName,email,password,phoneNumber,address,createdDate,lastLoginDate)"
					+ " VALUES(?,?,?,?,?,?,?)";
			
			
			Connection connection = DBConnection.getConnection();
			
			 try {
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				preparedStatement.setString(1, user.getUserName());
				preparedStatement.setString(2, user.getEmail());
				preparedStatement.setString(3, user.getPassword());
				preparedStatement.setInt(4, user.getPhoneNumber());
				preparedStatement.setString(5, user.getAddress());
				preparedStatement.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
				preparedStatement.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
				preparedStatement.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			
			
			
			
		}

		@Override
		public void updateUser(int userId) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void deleteUser(int userId) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public User getUser(int userId) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public List<User> getAllUser() {
			// TODO Auto-generated method stub
			return null;
		}
		
		}
