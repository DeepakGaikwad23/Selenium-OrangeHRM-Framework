package com.orangehrm.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.Logger;

import com.orangehrm.base.BaseClass;

public class DBConnection {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/orangehrm";
	private static final String DB_USERNAME = "root";
	private static final String DB_PASSWORD = "";
	private static final Logger Logger = BaseClass.Logger;

	public static Connection getDBConnection() {
		try {
			Logger.info("Starting DB Connection....");
			Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
			Logger.info("DB Connection Successful");
			return conn;
		} catch (SQLException e) {
			Logger.error("Error while establishing DB connection");
			e.printStackTrace();
			return null;
		}

	}

	// Get the employee details from DB and Store in a Map
	public static Map<String, String> getEmployeeDetails(String employee_id) {
		String query = "Select emp_firstname,emp_middle_name,emp_lastname FROM hs_hr_employee where employee_id="
				+ employee_id;

		Map<String, String> employeeDetails = new HashMap<>();

		try (Connection conn = getDBConnection();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {
			Logger.info("Executing query:" + query);
			if (rs.next()) {
				String firstName = rs.getString("emp_firstname");
				String middleName = rs.getString("emp_middle_name");
				String lastName = rs.getString("emp_lastname");

				// Store in map
				employeeDetails.put("firstName", firstName);
				employeeDetails.put("middleName", middleName!=null? middleName:"");
				employeeDetails.put("lastName", lastName);

				Logger.info("Query Executed Successfully");
				Logger.info("Employee Data fetched:"+employeeDetails);
			} else {
				Logger.error("Employee not found");
			}
		} catch (Exception e) {
			Logger.info("Err while executing query");
			e.printStackTrace();
		}
		return employeeDetails;

	}

}
