package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class SelectOneRecordUsingPS 
{
	public static void main(String[] args) 
	{
		
		
		
		try(Connection con = DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the eid:");
			int eid=sc.nextInt();
			
			String query="select * from emp where eid=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ResultSet rs=ps.executeQuery();
			int id=0;
			if(rs.next())
			{
				id=rs.getInt(1);
				if(eid==id)
				{
					int empid=rs.getInt(1);
					String name=rs.getString(2);
					String dept=rs.getString(3);
					float salary=rs.getFloat(4);
					
					System.out.println(empid+","+name+","+dept+","+salary);
				}
			}
			else
			{
				System.out.println("No Record found with id "+eid);
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
