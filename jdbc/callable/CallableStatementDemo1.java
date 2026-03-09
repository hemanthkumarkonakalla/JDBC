package com.jdbc.callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class CallableStatementDemo1 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the eid:");
			int eid=sc.nextInt();
			CallableStatement cst=con.prepareCall("{call selectEmployeeById(?)}");
			cst.setInt(1, eid);
			ResultSet rs=cst.executeQuery();
			while(rs.next())
			{
				int id=rs.getInt(1);
				String name=rs.getString(2);
				String dept=rs.getString(3);
				float salary=rs.getFloat(4);
				
				System.out.println(id+","+name+","+dept+","+salary);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
