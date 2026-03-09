package com.jdbc.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class SelectRecordOnId 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the eid:");
			int eid=sc.nextInt();
			Statement st=con.createStatement();
			String query="select * from emp where eid='"+eid+"'";
			ResultSet rs=st.executeQuery(query);
			int id=0;
			if(rs.next())
			{
				 id=rs.getInt(1);
				 if(eid==id)
					{
						int empid=rs.getInt(1);
						String empname=rs.getString(2);
						String dept=rs.getString(3);
						float salary=rs.getFloat(4);
						
						System.out.println(empid+","+empname+","+dept+","+salary);
					}
					
			}
			else
			{
				System.out.println("No record found with the id "+eid);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
