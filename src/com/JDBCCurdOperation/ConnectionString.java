package com.JDBCCurdOperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnectionString {
static final String DB_URL="jdbc:mysql://localhost:3306/ey";
static final String USER="root";
static final String PASS="Cfg@12345678";
static final String Query="Select *FROM ey.book_detl";

public static void main(String[] args) {
	try(Connection conn=DriverManager.getConnection(DB_URL,USER, PASS);
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery(Query);){
		while(rs.next()) {
			System.out.print("Bno:"+rs.getString("book_no"));
			System.out.print("tit:"+rs.getString("title"));
			System.out.print("scode:"+rs.getString("sub_code"));
			System.out.println("aut:"+rs.getString("author"));

		}
	} catch (Exception e) {
		e.printStackTrace();
	}
}



}
