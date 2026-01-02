
package com.JDBCCurdOperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DateFunction {

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/ey";
    private static final String USER   = "root";
    private static final String PASS   = "Cfg@12345678";

    // Query using DATE_ADD and CURDATE with aliases
    private static final String QUERY =
        "SELECT " +
        "DATE_ADD(CURDATE(), INTERVAL 1 DAY)   AS `add 1 day`, " +
        "DATE_ADD(CURDATE(), INTERVAL 1 MONTH) AS `add 1 month`, " +
        "DATE_ADD(CURDATE(), INTERVAL 1 YEAR)  AS `add 1 year`";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(QUERY)) {

            if (rs.next()) {
                String addOneDay   = rs.getString("add 1 day");
                String addOneMonth = rs.getString("add 1 month");
                String addOneYear  = rs.getString("add 1 year");

                System.out.println("Current date + 1 day   : " + addOneDay);
                System.out.println("Current date + 1 month : " + addOneMonth);
                System.out.println("Current date + 1 year  : " + addOneYear);
            } else {
                System.out.println("(no rows)");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
