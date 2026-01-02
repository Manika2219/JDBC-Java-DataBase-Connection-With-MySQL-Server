package com.JDBCCurdOperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderByClass {
	
	static final String QUERY ="select *From emp order by ename";
	static final String DB_URL="jdbc:mysql://localhost:3306/ey";
	static final String USER="root";
	static final String PASS="Cfg@12345678";
	
	public static void main(String[] args) {
		try(Connection conn=DriverManager.getConnection(DB_URL,USER, PASS);
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(QUERY);){
			
			while(rs.next()) {
				System.out.println(rs.getString("Ename"));
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


}
