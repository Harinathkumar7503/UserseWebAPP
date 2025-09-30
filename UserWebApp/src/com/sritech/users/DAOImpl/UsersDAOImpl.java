package com.sritech.users.DAOImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sritech.users.DAO.UsersDAO;
import com.sritech.users.Model.Users;

;

public class UsersDAOImpl implements UsersDAO {

	private static final String DRIVER_NAME="oracle.jdbc.driver.OracleDriver";
	private static final String URL="jdbc:oracle:thin:@localhost:1521:ORCL";
	private static final String UID="hnk";
	private static final String PSD="hnk";
	private static final String SELECT_QUERY= "select * from  users";
	private static final String UPDate_QUERY   ="update users set NAME=?, EMAIL=?, COUNTRY=? where ID=?";
	private static final String INSERT_QUERY= "insert into users VALUES (?,?,?,?)";
	private static final String SLECT_ID="select * from users where ID=?";
	private static final String DELETE="delete  from users where ID=?";
	@Override
	public List<Users> getAllUsers() {
		List<Users> list=null;
		System.out.println(" enterd into getallusers List");
		try{
			
			
			Class.forName(DRIVER_NAME);
			Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hnk","hnk");
			PreparedStatement pst = con.prepareStatement(SELECT_QUERY);
			ResultSet rs=pst.executeQuery();
			
			list= new ArrayList<Users>();
			while(rs.next())
			{
				Users users = new Users();
				
				users.setUserId(rs.getInt(1));
				users.setUserName(rs.getString(2));
				users.setUserEmail(rs.getString(3));
				users.setUserCountry(rs.getString(4));
				
				list.add(users);
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Users getUserById(int userId) {
		Users users = null;
		
		try{
			
			

			Class.forName(DRIVER_NAME);
			Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hnk","hnk");
			PreparedStatement pst = con.prepareStatement(SLECT_ID);
			pst.setInt(1,userId );
		ResultSet rs=pst.executeQuery();
			
			rs.next();
			users=new Users();
			
			users.setUserId(rs.getInt(1));
			users.setUserName(rs.getString(2));
			users.setUserEmail(rs.getString(3));
			users.setUserCountry(rs.getString(4));
			
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
		
		return users;
	}

	@Override
	public int addUser(Users users) {
		
		
		int count=0;
		try{
			
		Class.forName(DRIVER_NAME);
		Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hnk","hnk");
		PreparedStatement pst = con.prepareStatement(INSERT_QUERY);
		
		pst.setInt(1, users.getUserId());
		pst.setString(2, users.getUserName() );
		
		pst.setString(3, users.getUserEmail());
		
		pst.setString(4, users.getUserCountry());
		
		count = pst.executeUpdate();
		
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return count;
	}

	@Override
	public int updateUser(Users user) {
		
		int count=0;
		try
		{
			
			Class.forName(DRIVER_NAME);
			Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hnk","hnk");
			PreparedStatement pst = con.prepareStatement(UPDate_QUERY);
			
		   
		   
		  
		   pst.setString(1, user.getUserName());
		   pst.setString(2, user.getUserEmail());
		   pst.setString(3, user.getUserCountry());
		   pst.setInt(4, user.getUserId());
		   
		   count = pst.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
		return count;
	}

	@Override
	public int deleteUserById(int userId) {
		
		int count=0;
		
		try{
			
			Class.forName(DRIVER_NAME);
			Connection con= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","hnk","hnk");
			PreparedStatement pst = con.prepareStatement(DELETE);
			
			
			pst.setInt(1, userId);
			
			 count = pst.executeUpdate();
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
		return count;
	}

}
