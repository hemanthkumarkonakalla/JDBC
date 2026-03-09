package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RecordUpdationUsingPS 
{
	public static void main(String[] args) 
	{
		Connection con=DatabaseConnection.getConnection();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the eid:");
		int eid=sc.nextInt();
		System.out.println("Enter the updated employee salary:");
		float salary=sc.nextFloat();
		
		int id=0;
		try {
			
			String query1="select * from emp where eid=?";
			PreparedStatement ps1=con.prepareStatement(query1);
			ps1.setInt(1, eid);
			ResultSet rs=ps1.executeQuery();
			
			while(rs.next())
			{
				id=rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		if(id==eid)
		{
			String query2="update emp set salary=? where eid=?";
			try {
				PreparedStatement ps=con.prepareStatement(query2);
				ps.setFloat(1, salary);
				ps.setInt(2, eid);
				ps.executeUpdate();
				System.out.println("Record updated sucessfully");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("No Record found with id:"+eid);
		}
		
		
		try {
			con.close();
			sc.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
	}

}
