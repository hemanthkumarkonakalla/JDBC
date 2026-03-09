package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class RecordDeletionUsingPS 
{
	public static void main(String[] args) 
	{
		Connection con=DatabaseConnection.getConnection();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the eid:");
		int eid=sc.nextInt();
		try {
			
			String query1="select * from emp where eid=?";
			PreparedStatement ps1=con.prepareStatement(query1);
			ps1.setInt(1, eid);
			ResultSet rs=ps1.executeQuery();
			int id=0;
			while(rs.next())
			{
				 id=rs.getInt(1);
				
			}
			
			if(eid==id)
			{
				String query2="delete from emp where eid=?";
				PreparedStatement ps=con.prepareStatement(query2);
				ps.setInt(1, eid);
				ps.executeUpdate();
				System.out.println("Record deleted sucessfully");
				
			}
			else
			{
				System.out.println("No Record found with the id:"+eid);
			}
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
