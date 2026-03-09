package com.jdbc.sqlinjection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class LoginPage 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the username:");
			String uname=sc.nextLine();
			System.out.println("Enter the password:");
			String pwd=sc.next();
			Statement st=con.createStatement();
			String query="select * from registrationpage where username='"+uname+"' and password='"+pwd+"'";
			ResultSet rs=st.executeQuery(query);
			if(rs.next())
			{
				System.out.println("Login Sucessful");
			}
			else
			{
				System.out.println("Invalid Credentials !!!");
			}
				

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
