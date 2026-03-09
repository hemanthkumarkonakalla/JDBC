package com.jdbc.statement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.utils.DatabaseConnection;

public class SelectAllRecords 
{
	public static void main(String[] args) 
	{
		
		try(Connection con =DatabaseConnection.getConnection();) {
			Statement st=con.createStatement();
			String query="select * from emp";
			ResultSet rs=st.executeQuery(query);
			while(rs.next())
			{
				int eid=rs.getInt(1);
				String name=rs.getString(2);
				String dept=rs.getString(3);
				float salary=rs.getFloat(4);
				
				System.out.println(eid+","+name+","+dept+","+salary);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
