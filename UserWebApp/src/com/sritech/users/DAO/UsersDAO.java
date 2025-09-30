package com.sritech.users.DAO;

import java.util.List;

import com.sritech.users.Model.Users;

public interface UsersDAO {


	public List<Users> getAllUsers();
	
	public Users getUserById(int userId);

	public int addUser(Users user);		

	public int updateUser(Users user);

	public int deleteUserById(int userId);
	
	
	
}
