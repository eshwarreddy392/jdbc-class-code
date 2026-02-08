package com.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Test1 {

	public static void main(String[] args) {
		
		try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc1","root","root");
		PreparedStatement st=con.prepareStatement("insert into emp(empname,empsql)values(?,?)");
		st.setString(1,"eshwar");
		st.setInt(2, 100000);
		int n=st.executeUpdate();
		if(n>0) {
			System.out.println(n+"row addition");
			
		}else {
			System.out.println("sadysgduydyw");
		}
		
		}catch(Exception e) {
			System.out.println("e");
			
		}

	}

}
