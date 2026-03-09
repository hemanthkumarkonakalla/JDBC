package com.jdbc.sqlinjection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class LoginPageWithPS
{
	public static void main(String[] args) 
	{
	
		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the username:");
			String uname=sc.nextLine();
			System.out.println("Enter the password:");
			String pwd=sc.next();
			String query="select * from registrationpage where username=? and password=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, uname);
			ps.setString(2, pwd);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				System.out.println("Login Sucessful");
			}
			else
			{
				System.out.println("Invalid credentials !!!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
