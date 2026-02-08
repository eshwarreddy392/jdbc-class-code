package com.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.print("1");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");// com.mysql.cj.jdbc.Driver
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc1", "root", "root");
			
			PreparedStatement ps = con.prepareStatement("insert into emp(empname,empsal)values(?,?)");
			
			ps.setString(1, "ravi");
			ps.setInt(2, 20000);
			
			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println(n + "row addition");
				

			} else {
				System.out.println("error in code");
			}

		} catch (Exception e) {
			System.out.println("e");

		}

	}

}
