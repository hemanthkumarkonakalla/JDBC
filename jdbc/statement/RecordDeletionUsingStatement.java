package com.jdbc.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RecordDeletionUsingStatement 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the employee id:");
			int eid=sc.nextInt();
			Statement st=con.createStatement();
			String query1="select * from emp";
			ResultSet rs=st.executeQuery(query1);
			int id=0;
			while(rs.next())
			{
				id=rs.getInt(1);
				
			}
			if(id==eid)
			{
				String query2="delete from emp where eid='"+eid+"'";
				st.executeUpdate(query2);
				System.out.println("Record deleted sucessfully");
			}
			else
			{
				System.out.println("No record found with the id:"+eid);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
