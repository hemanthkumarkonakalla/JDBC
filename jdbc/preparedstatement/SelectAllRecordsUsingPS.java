package com.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbc.utils.DatabaseConnection;

public class SelectAllRecordsUsingPS 
{
	public static void main(String[] args) 
	{
		
		
		try(Connection con=DatabaseConnection.getConnection();) {
			String query="select * from emp";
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

}
