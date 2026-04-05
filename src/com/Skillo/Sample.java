package com.Skillo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Sample {
  public static void main(String[] args) throws ClassNotFoundException, SQLException {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","root");
	Statement s=connection.createStatement();
	String query="select * from student";
	ResultSet r=s.executeQuery(query);
	while(r.next()) {
		System.out.println("rollno:"+r.getString("rollno")+"  " +"name:" +r.getString("name")+"  "+"marks:" +r.getString("marks"));
	}
	
	  
	
}
}

