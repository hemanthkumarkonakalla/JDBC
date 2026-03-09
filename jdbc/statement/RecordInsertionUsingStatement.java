package com.jdbc.statement;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RecordInsertionUsingStatement 
{
	public static void main(String[] args) 
	{
		
		
		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the employee id:");
			int eid=sc.nextInt();
			System.out.println("Enter the employee name:");
			String name=sc.next();
			sc.nextLine();
			System.out.println("Enter the employee department:");
			String dept=sc.next();
			sc.nextLine();
			System.out.println("Enter the employee salary:");
			float salary=sc.nextFloat();
			
			Statement st=con.createStatement();
			String query="insert into emp values('"+eid+"','"+name+"','"+dept+"','"+salary+"')";
			st.executeUpdate(query);
			System.out.println("Record inserted into the table sucessfully");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
