package com.codegnan.javaapp07032026.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.codegnan.javaapp07032026.entity.Employee;

public class EmployeeDao {
	//INSERTS A NEW EMPLOYEE RECORD
	public boolean insertEmployee(Employee employee) {
		boolean isInserted = false;
		
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "INSERT INTO employee_information VALUES(";
		sql += employee.getEmployeeId();
		sql += ", '" + employee.getFirstName() + "'";
		sql += ", '" + employee.getLastName() + "'";
		sql += ", '" + employee.getDateOfJoining() + "'";
		sql += ", '" + employee.getEmailAddress() + "'";
		sql += ", '" + employee.getMobileNumber() + "')";
			
		int noOfRowsAffected = DatabaseUtility.executeDml(statement, sql);
		if(noOfRowsAffected != 0) {
			isInserted = true;
		}
		
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
		
		return isInserted;
	}
	
	//UPDATE EMAIL ADDRESS FOR AN EMPLOYEE BASED ON EMPLOYEE ID
	public boolean updateEmailAddressById(int employeeId, String newEmailAddress) {
		boolean isUpdated = false;
		
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "UPDATE employee_information ";
		sql += "SET email_address='" + newEmailAddress + "'";
		sql += " WHERE employee_id=" + employeeId;
			
		int noOfRowsAffected = DatabaseUtility.executeDml(statement, sql);
		if(noOfRowsAffected != 0) {
			isUpdated = true;
		}
		
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
		
		return isUpdated;
	}
	
	//DELETE AN EMPLOYEE RECORD BASED ON EMPLOYEE ID
	public boolean deleteEmployeeById(int employeeId) {
			boolean isDeleted = false;
			
			DatabaseUtility.loadDriverClass();
			Connection connection = DatabaseUtility.createConnection();
			Statement statement = DatabaseUtility.createStatement(connection);
			
			String sql = "DELETE FROM employee_information WHERE employee_id=" + employeeId;
				
			int noOfRowsAffected = DatabaseUtility.executeDml(statement, sql);
			if(noOfRowsAffected != 0) {
				isDeleted = true;
			}
			
			DatabaseUtility.closeStatement(statement);
			DatabaseUtility.closeConnection(connection);
			
			return isDeleted;
		}
	
	//RETRIEVES ALL EMPLOYEES RECORDS
	public ArrayList<Employee> selectAllEmployees() {
		ArrayList<Employee> employeesList = new ArrayList<Employee>();
		
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "SELECT * FROM employee_information";
			
		ResultSet resultSet = DatabaseUtility.createResultSet(statement, sql);
		try {
			while(resultSet.next()) {
				Employee employee = new Employee();
				employee.setEmployeeId(resultSet.getInt("employee_id"));
				employee.setFirstName(resultSet.getString("first_name"));
				employee.setLastName(resultSet.getString("last_name"));
				employee.setDateOfJoining(resultSet.getString("date_of_joining"));
				employee.setEmailAddress(resultSet.getString("email_address"));
				employee.setMobileNumber(resultSet.getString("mobile_number"));
				
				employeesList.add(employee);
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		DatabaseUtility.closeResultSet(resultSet);
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
		
		return employeesList;
	}
	
	//RETRIEVES ALL DATA OF AN EMPLOYEE BASED ON EMPLOYEE ID AND EMAIL ADDRESS
	public Employee selectEmployeeByIdAndEmail(int employeeId, String emailAddress) {
		Employee employee = null;
		
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "SELECT * FROM employee_information ";
		sql+= "WHERE employee_id=" + employeeId;
		sql+= " AND email_address='" + emailAddress + "'";
			
		ResultSet resultSet = DatabaseUtility.createResultSet(statement, sql);
		try {
			if(resultSet.next()) {
				employee = new Employee();
				employee.setEmployeeId(resultSet.getInt("employee_id"));
				employee.setFirstName(resultSet.getString("first_name"));
				employee.setLastName(resultSet.getString("last_name"));
				employee.setDateOfJoining(resultSet.getString("date_of_joining"));
				employee.setEmailAddress(resultSet.getString("email_address"));
				employee.setMobileNumber(resultSet.getString("mobile_number"));
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		DatabaseUtility.closeResultSet(resultSet);
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
		
		return employee;
	}
	
	//RETRIEVE MOBILE NUMBER OF AN EMPLOYEE BASED ON EMPLOYEE ID
	public String selectMobileNumberByEmployeeId(int employeeId) {
		//String mobileNumber = "";
		//String mobileNumber = null;
		String mobileNumber = "Unavailable";
		
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "SELECT mobile_number FROM employee_information WHERE employee_id=" + employeeId;
			
		ResultSet resultSet = DatabaseUtility.createResultSet(statement, sql);
		try {
			if(resultSet.next()) {
				mobileNumber = resultSet.getString("mobile_number");
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		DatabaseUtility.closeResultSet(resultSet);		
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
		
		return mobileNumber;
	}
	
	//RETRIEVE FULL NAME OF AN EMPLOYEE BASED ON EMPLOYEE ID
	public String selectFullNameOfEmployeeById(int employeeId) {
		String fullName = null;
		
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
				
		String sql = "SELECT first_name, last_name FROM employee_information WHERE employee_id=" + employeeId;
					
		ResultSet resultSet = DatabaseUtility.createResultSet(statement, sql);
		try {
			if(resultSet.next()) {
				fullName = resultSet.getString("first_name") + " " + resultSet.getString("last_name");
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		DatabaseUtility.closeResultSet(resultSet);
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
				
		return fullName;
	}
}