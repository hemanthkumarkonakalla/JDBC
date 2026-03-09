package com.jdbc.batch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class BatchExecutionDemo 
{
	static PreparedStatement ps=null;
	public static void main(String[] args) 
	{
		Connection con=DatabaseConnection.getConnection();
		Scanner sc = new Scanner(System.in);
		String query="insert into emp values(?,?,?,?)";
		try {
			ps=con.prepareStatement(query);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		while(true)
		{
			System.out.println("Enter the employee id:");
			int eid=sc.nextInt();
			System.out.println("Enter the employee name:");
			String name=sc.next();
			sc.nextLine();
			System.out.println("Enter the employee dept:");
			String dept=sc.next();
			System.out.println("Enter the employee salary:");
			float salary=sc.nextFloat();
			
			try {
				
				ps.setInt(1, eid);
				ps.setString(2, name);
				ps.setString(3, dept);
				ps.setFloat(4, salary);
				ps.addBatch();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			System.out.println("Do you want to insert one more record(y/n):");
			String choice=sc.next();
			if(choice.equalsIgnoreCase("N"))
			{
				break;
			}
		}
		
		try {
			ps.executeBatch();
			System.out.println("All Records inserted into table sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			if(con!=null)
			{
				try {
					con.close();
					sc.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
		
		
	}

}
