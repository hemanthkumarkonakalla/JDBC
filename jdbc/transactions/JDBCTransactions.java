package com.jdbc.transactions;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class JDBCTransactions 
{
	public static void main(String[] args) 
	{
		Connection con=DatabaseConnection.getConnection();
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
		
		try {
			con.setAutoCommit(false);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		String query="insert into emp values(?,?,?,?)";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			ps.setString(2, name);
			ps.setString(3, dept);
			ps.setFloat(4, salary);
			ps.executeUpdate();
			con.commit();
			System.out.println("Record inserted into table sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
