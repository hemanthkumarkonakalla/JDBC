package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class TableCreationRecordInsertion 
{
	public static void main(String[] args) 
	{
		Connection con=DatabaseConnection.getConnection();
		try {
			Statement st=con.createStatement();
			String query="create table employ(eid int,ename varchar(45),dept varchar(45),salary decimal)";
			st.executeUpdate(query);
			System.out.println("Table Created Sucessfully");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the eid:");
		int eid=sc.nextInt();
		System.out.println("Enter the ename:");
		String name=sc.next();
		sc.nextLine();
		System.out.println("Enter the dept:");
		String dept=sc.next();
		sc.nextLine();
		System.out.println("Enter the salary:");
		float salary=sc.nextFloat();
		
		String query="insert into employ values(?,?,?,?)";
		try {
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
