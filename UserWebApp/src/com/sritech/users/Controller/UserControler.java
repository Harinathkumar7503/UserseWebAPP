package com.sritech.users.Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sritech.users.DAO.UsersDAO;
import com.sritech.users.DAOImpl.UsersDAOImpl;
import com.sritech.users.Model.Users;
@WebServlet("/")
public class UserControler  extends HttpServlet{
	
	private UsersDAO userDAO=null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		 userDAO= new UsersDAOImpl();
	}
	@Override
	protected void doPost(HttpServletRequest reqest, HttpServletResponse response) throws ServletException, IOException {
		
		
		
		String action = reqest.getServletPath();
		
		switch (action) {
		
		case "/new":
			showNewUser(reqest,response);
			
			
			break;
case "/insert":
			

	addNewUser(reqest,response);
			
			break;
			//
case "/edit":
	
	showEditUser(reqest,response);
	
	
	break;
case "/update":
	

	updateUser(reqest,response);
			
			break;
			
case "/delete":
	

	deleteUser(reqest,response);
			
			break;

		default:
			
			showUsersList(reqest,response);
			break;
		
		}
		
		
		
		
		
	}
	
	
	private void deleteUser(HttpServletRequest reqest, HttpServletResponse response) {

		
		try
		{
			int userId = Integer.parseInt(reqest.getParameter("id"));

			int count = userDAO.deleteUserById(userId);
			
			
		response.sendRedirect("hnk");
	
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
		
		
	}
	private void updateUser(HttpServletRequest reqest, HttpServletResponse response) {
		
		try
		{
			Users user= new Users();
			user.setUserId(Integer.parseInt(reqest.getParameter("id")));
			
			user.setUserName(reqest.getParameter("name"));

			user.setUserEmail(reqest.getParameter("email"));
			
			user.setUserCountry(reqest.getParameter("country"));
			
			int count = userDAO.updateUser(user);
			
			response.sendRedirect("list");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}
	private void showEditUser(HttpServletRequest reqest, HttpServletResponse response) {
		
		
		
		try{
			
			int userId=Integer.parseInt(reqest.getParameter("id"));
			
			
		Users users=userDAO.getUserById(userId);
		
		reqest.setAttribute("user", users);
		RequestDispatcher requestDispatcher = reqest.getRequestDispatcher("EditForm.jsp");
			
		requestDispatcher.forward(reqest, response);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}
	private void addNewUser(HttpServletRequest reqest, HttpServletResponse response) throws IOException {

		Users users= new Users();
		users.setUserId(Integer.parseInt(reqest.getParameter("id")));
		
		users.setUserName(reqest.getParameter("name"));

		users.setUserEmail(reqest.getParameter("email"));
		
		users.setUserCountry(reqest.getParameter("country"));
		
		int count = userDAO.addUser(users);
		
		response.sendRedirect("list");
		          
		
	}
	public void showUsersList(HttpServletRequest reqest, HttpServletResponse response) {
	
		try{
			
		 List<Users> userList = userDAO.getAllUsers();
		 reqest.setAttribute("users", userList);
		 RequestDispatcher requestDispatcher = reqest.getRequestDispatcher("UserList.jsp");
		 
		 requestDispatcher.forward(reqest, response);
		
		 
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}

	
	public void showNewUser(HttpServletRequest reqest, HttpServletResponse response) {
		try{
			RequestDispatcher requestDispatcher = reqest.getRequestDispatcher("UserForm.jsp");
			 
			 requestDispatcher.forward(reqest, response);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	@Override
	protected void doGet(HttpServletRequest reqest, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(reqest, response);
	}

}
