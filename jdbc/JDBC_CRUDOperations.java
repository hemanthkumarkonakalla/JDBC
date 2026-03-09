package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class JDBC_CRUDOperations 
{
	static Scanner sc = new Scanner(System.in);
	static Connection con = DatabaseConnection.getConnection();
	public static void main(String[] args) 
	{
		while(true)
		{
			System.out.println("1:Table Creation");
			System.out.println("2:INSERT RECORD");
			System.out.println("3:UPDATE RECORD");
			System.out.println("4:DELETE RECORD");
			System.out.println("5:DISPLAY ALL RECORDS");
			System.out.println("6:DISPLAY RECORD BASED ON ID");
			System.out.println("7:EXIT");
			
			
			System.out.println("Enter the choice:");
			int choice=sc.nextInt();
			
			switch(choice)
			{
				case 1:tableCreation();
				break;
				
				case 2:insertRecord();
				break;
				
				case 3:updateRecord();
				break;
				
				case 4:deleteRecord();
				break;
				
				case 5:displayAllRecords();
				break;
				
				case 6:displayRecordOnId();
				break;
				
				case 7:exitFromMenu();
				
			}
		}
		
	}
	
	private static void tableCreation()
	{
		String query="create table employ1(eid int,ename varchar(45),dept varchar(45),salary decimal)";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.executeUpdate();
			System.out.println("Table Created Sucessfully");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	private static void insertRecord()
	{
		System.out.println("Enter the eid:");
		int eid=sc.nextInt();
		System.out.println("Enter the ename:");
		String name=sc.next();
		sc.nextLine();
		System.out.println("Enter the dept:");
		String dept=sc.next();
		System.out.println("Enter the salary:");
		float salary=sc.nextFloat();
		String query="insert into employ1 values(?,?,?,?)";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ps.setString(2, name);
			ps.setString(3, dept);
			ps.setFloat(4, salary);
			ps.executeUpdate();
			System.out.println("Record inserted into table sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private static void updateRecord()
	{
		System.out.println("Enter the id:");
		int eid=sc.nextInt();
		System.out.println("Enter the updated salary:");
		float salary=sc.nextFloat();
		
		String query="select * from employ1 where eid=?";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ResultSet rs=ps.executeQuery();
			int id=0;
			while(rs.next())
			{
				id=rs.getInt(1);
			}
			if(id==eid)
			{
				String query1="update employ1 set salary=? where eid=?";
				PreparedStatement ps1=con.prepareStatement(query1);
				ps1.setFloat(1, salary);
				ps1.setInt(2, id);
				ps1.executeUpdate();
				System.out.println("Record updated sucessfully");
			}
			else
			{
				System.out.println("No Record found with the id:"+eid);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	private static void deleteRecord()
	{
		System.out.println("Enter the id:");
		int eid=sc.nextInt();
		String query="select * from employ1 where eid=?";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ResultSet rs=ps.executeQuery();
			int id=0;
			while(rs.next())
			{
				id=rs.getInt(1);
			}
			
			if(eid==id)
			{
				String query1="delete from employ1 where eid=?";
				PreparedStatement ps1=con.prepareStatement(query1);
				ps1.setInt(1, eid);
				ps1.executeUpdate();
				System.out.println("Record deleted sucessfully");
			}
			else
			{
				System.out.println("No Record found with the id:"+eid);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	private static void displayAllRecords()
	{
		String query="select * from employ1";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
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
	
	
	private static void displayRecordOnId()
	{
		System.out.println("Enter the id:");
		int eid=sc.nextInt();
		String query="select * from employ1 where eid=?";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ResultSet rs=ps.executeQuery();
			int id=0;
			while(rs.next())
			{
				id=rs.getInt(1);
			}
			
			if(id==eid)
			{
				String query1="select * from employ1 where eid=?";
				PreparedStatement ps1=con.prepareStatement(query1);
				ps1.setInt(1, eid);
				ResultSet rs1=ps1.executeQuery();
				while(rs1.next())
				{
					int empid=rs1.getInt(1);
					String name=rs1.getString(2);
					String dept=rs1.getString(3);
					float salary=rs1.getFloat(4);
					
					System.out.println(empid+","+name+","+dept+","+salary);
				}
			}
			else
			{
				System.out.println("No Record found with id:"+eid);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private static void exitFromMenu()
	{
		System.exit(0);
	}

}
