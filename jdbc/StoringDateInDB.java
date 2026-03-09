package com.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Scanner;

import com.jdbc.utils.DatabaseConnection;

public class StoringDateInDB 
{
	public static void main(String[] args) 
	{

		try(Connection con=DatabaseConnection.getConnection();Scanner sc = new Scanner(System.in);) {
			System.out.println("Enter the id:");
			int id=sc.nextInt();
			System.out.println("Enter the name:");
			String name=sc.next();
			sc.nextLine();
			
			//Stores entered date
//			System.out.println("Enter the doj(yyyy-mm-dd):");
//			String dob1=sc.next();
//			Date dob2 = Date.valueOf(dob1);
			
			//store current date and time
			Timestamp ts = Timestamp.valueOf(LocalDateTime.now());
			
			String query="insert into details values(?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setTimestamp(3,ts);
			ps.executeUpdate();
			System.out.println("Record inserted into table sucessfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
