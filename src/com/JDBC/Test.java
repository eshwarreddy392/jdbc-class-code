package com.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc1","root","root");
		Statement st=con.createStatement();
		int n=st.executeUpdate("insert into emp(empname,empsal)values('eshwar',23232)");
		if(n>0) {
			System.out.println(n+"row affecter");
		}else {
			System.out.println("error");
		}
		}catch(Exception e) {
			System.out.println(e);
			
		}

	}

}
