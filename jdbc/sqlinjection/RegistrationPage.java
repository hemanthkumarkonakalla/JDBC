package com.jdbc.sqlinjection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RegistrationPage 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the username:");
			String uname=sc.next();
			System.out.println("Enter the password:");
			String pwd=sc.next();
			
			String query="insert into registrationpage values(?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, uname);
			ps.setString(2, pwd);
			ps.executeUpdate();
			System.out.println("Registration Sucessful");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
