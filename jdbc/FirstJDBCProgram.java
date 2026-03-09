package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FirstJDBCProgram 
{
	public static void main(String[] args) 
	{
		//Step-1 Load the driver class
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded sucessfully");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		Connection con =null;
		//Step-2 Connection with Database
		try {
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/completejdbc", "root", "root");
			System.out.println("Connection established sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			if(con!=null)
			{
				try {
					con.close();
					System.out.println("Connection closed sucessfully");
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
	}

}
