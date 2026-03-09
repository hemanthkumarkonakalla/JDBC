package com.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.utils.DatabaseConnection;

public class TableDrop 
{
	public static void main(String[] args) 
	{
		
		try(Connection con=DatabaseConnection.getConnection();) {
			Statement st=con.createStatement();
			String query="drop table emp";
			st.executeUpdate(query);
			System.out.println("Table Dropped Sucessfully");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
