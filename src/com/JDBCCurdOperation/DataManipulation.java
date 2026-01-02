
package com.JDBCCurdOperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class DataManipulation {
	
	
	public static void main(String[] args) throws SQLException {
		//Create Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ey", "root" , "Cfg@12345678");
		
		//Create Statement/Query
		Statement stmt = conn.createStatement();
		String s = "INSERT INTO book_detl values (77, 'SeleniumJava0', 'Test', 'RC','CFG','s','1992','350.0000')";
		stmt.execute(s);
		String a = "INSERT INTO book_detl values (88, 'SeleniumJava1', 'Test', 'RC','CFG','s','1993','350.0000')";
		stmt.execute(a);
		String b = "INSERT INTO book_detl values (9, 'SeleniumJava2', 'Test', 'RC','CFG','s','1994','350.0000')";
		stmt.execute(b);
		String c = "INSERT INTO book_detl values (99, 'SeleniumJava3', 'Test', 'RC','CFG','s','1995','350.0000')";
		stmt.execute(c);
		String d = "INSERT INTO book_detl values (100, 'SeleniumJava4', 'Test', 'RC','CFG','s','1996','350.0000')";
		stmt.execute(d);
		String e = "INSERT INTO book_detl values (72, 'SeleniumJava5', 'Test', 'RC','CFG','s','1997','350.0000')";
		stmt.execute(e);
		String f = "INSERT INTO book_detl values (67, 'SeleniumJava6', 'Test', 'RC','CFG','s','1998','350.0000')";
		stmt.execute(f);
		String g = "INSERT INTO book_detl values (87, 'SeleniumJava7', 'Test', 'RC','CFG','s','1999','350.0000')";
		stmt.execute(g);
		String h = "INSERT INTO book_detl values (97, 'SeleniumJava8', 'Test', 'RC','CFG','s','1992','350.0000')";
		stmt.execute(h);
		String i = "INSERT INTO book_detl values (47, 'SeleniumJava9', 'Test', 'RC','CFG','s','1992','350.0000')";
		stmt.execute(i);
		
		//Close Statements
		conn.close();
		System.out.println("Statement Executed : Inserted Value Sccessfully");
				
		
		
	}
}
