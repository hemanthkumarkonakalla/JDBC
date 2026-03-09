package com.jdbc.metadata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import com.jdbc.utils.DatabaseConnection;

public class JDBCMetaData 
{
	public static void main(String[] args) 
	{
		Connection con=DatabaseConnection.getConnection();
		String query="select * from emp";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSetMetaData metaData = ps.getMetaData();
			System.out.println(metaData.getTableName(1));//emp
			System.out.println(metaData.getColumnName(2));//ename
			System.out.println(metaData.getColumnTypeName(1));//INT
			System.out.println(metaData.getColumnCount());//4
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
