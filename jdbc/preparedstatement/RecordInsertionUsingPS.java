package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RecordInsertionUsingPS 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the employee Id:");
			int eid=sc.nextInt();
			System.out.println("Enter the employee name:");
			String name=sc.next();
			sc.nextLine();
			System.out.println("Enter the employee dept:");
			String dept=sc.next();
			System.out.println("Enter the employee salary:");
			float salary=sc.nextFloat();
			
			String query="insert into emp values(?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ps.setString(2, name);
			ps.setString(3, dept);
			ps.setFloat(4, salary);
			
			ps.executeUpdate();
			System.out.println("Record inserted sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
