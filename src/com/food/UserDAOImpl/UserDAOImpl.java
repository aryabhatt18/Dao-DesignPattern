	
	package com.food.UserDAOImpl;

	import java.sql.Connection;
	import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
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
		public void updateUser(User user) {
			
			String query = "UPDATE user SET username = ?, email = ?, password = ?, address = ?, phonenumber = ? "
	                 + "WHERE userid = ?";

	    Connection connection = DBConnection.getConnection();

	    try {
	        PreparedStatement preparedStatement = connection.prepareStatement(query);

	        preparedStatement.setString(1, user.getUserName());
	        preparedStatement.setString(2, user.getEmail());
	        preparedStatement.setString(3, user.getPassword());
	        preparedStatement.setString(4, user.getAddress());
	        preparedStatement.setInt(5, user.getPhoneNumber());
	        preparedStatement.setInt(6, user.getUserId());

	        preparedStatement.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

			
		}

		@Override
		public void deleteUser(int userId) {
				String query = "DELETE FROM user WHERE userId = ?";

			    Connection connection = DBConnection.getConnection();

			    try {
			        PreparedStatement preparedStatement = connection.prepareStatement(query);

			        preparedStatement.setInt(1, userId);

			        preparedStatement.executeUpdate();

			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			
		}

		@Override
		public User getUser(int userId) {
			
				User user = null;
			    String query = "SELECT * FROM user where userId = ?";
			    Connection connection = DBConnection.getConnection();

			    try {
			        PreparedStatement preparedStatement = connection.prepareStatement(query);
			        preparedStatement.setInt(1, userId);
			        ResultSet res = preparedStatement.executeQuery();
			        
			        while (res.next()) {
			            user = extractUserFromResultSet(res);
			        }

			    } catch (SQLException e) {
			        e.printStackTrace();
			    }

			    return user;
		}

		@Override
		public List<User> getAllUsers() {
			  List<User> users = new ArrayList<User>();

			    String query = "SELECT * FROM user";

			    Connection connection = DBConnection.getConnection();

			    try {
			        Statement statement = connection.createStatement();

			        ResultSet res = statement.executeQuery(query);

			        while (res.next()) {
			            User user = extractUserFromResultSet(res);
			            users.add(user);
			        }

			    } catch (SQLException e) {
			        e.printStackTrace();
			    }

			    return users;
		}
		
		public User extractUserFromResultSet(ResultSet res) throws SQLException {

		    int userId = res.getInt("userId");
		    String username = res.getString("username");
		    String email = res.getString("email");
		    String password = res.getString("password");
		    String address = res.getString("address");
		    int phoneNumber = res.getInt("phoneNumber");
		    Timestamp createdDate = res.getTimestamp("createdDate");
		    Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");

		    User user = new User(userId, username, email, password,
		                         address, userId, createdDate, lastLoginDate);

		    return user;
		}
		
		}
