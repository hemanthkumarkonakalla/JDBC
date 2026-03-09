package com.jdbc.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RecordUpdationUsingStatement 
{
	public static void main(String[] args) 
	{
		
		
		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the employee id:");
			int eid=sc.nextInt();
			System.out.println("Enter the employee updated salary:");
			float salary=sc.nextFloat();
			Statement st=con.createStatement();
			String query="select * from emp";
			ResultSet rs=st.executeQuery(query);
			int id=0;
			while(rs.next())
			{
				id=rs.getInt(1);
				
			}
			
			if(id==eid)
			{
				String query1="update emp set salary='"+salary+"' where eid='"+eid+"'";
				st.executeUpdate(query1);
				System.out.println("Record updated sucessfully");
			}
			
			else
			{
				System.out.println("No record found with the id:"+eid);
			}
			
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
