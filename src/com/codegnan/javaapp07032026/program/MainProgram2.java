package com.codegnan.javaapp07032026.program;

import java.util.ArrayList;

import com.codegnan.javaapp07032026.dao.EmployeeDao;
import com.codegnan.javaapp07032026.entity.Employee;

public class MainProgram2 {
	public static void main(String[] args) {
		EmployeeDao employeeDao = new EmployeeDao();
		
		ArrayList<Employee> employeesList = employeeDao.selectAllEmployees();
		for (Employee employee : employeesList) {
			System.out.println(employee);
		}
		
		System.out.println();
		
		boolean updateStatus = employeeDao.updateEmailAddressById(101, "abc@gmail.com");
		if (updateStatus) {
			System.out.println("Email address updated successfully.");
		} else {
			System.out.println("Error updating Email address.");
		}
		
		boolean deleteStatus = employeeDao.deleteEmployeeById(103);
		if (deleteStatus) {
			System.out.println("Employee deleted successfully.");
		} else {
			System.out.println("Error deleting employee.");
		}
		
		System.out.println();
		
		employeesList = employeeDao.selectAllEmployees();
		for (Employee employee : employeesList) {
			System.out.println(employee);
		}
		
		//String fullName = employeeDao.selectFullNameOfEmployeeById(101);
		//String fullName = employeeDao.selectFullNameOfEmployeeById(103);
		/*String fullName = employeeDao.selectFullNameOfEmployeeById(107);
		if (fullName != null) {
			System.out.println("Full name for Employee with id " + 101 + " is " + fullName);
		} else {
			System.out.println("Employee with id " + 107 + " is not found. ");
		}*/
		
		//String mobileNumber = employeeDao.selectMobileNumberByEmployeeId(101);
		//String mobileNumber = employeeDao.selectMobileNumberByEmployeeId(102);
		/*String mobileNumber = employeeDao.selectMobileNumberByEmployeeId(107);
		//if (!(mobileNumber.isEmpty())) {
		//if (mobileNumber != null) {
		if (!(mobileNumber.equals("Unavailable"))) {
			System.out.println("Mobile Number for Employee with id " + 101 + " is " + mobileNumber);
		} else {
			System.out.println("Mobile Number for Employee with id " + 107 + " not found. ");
		}*/
		
		//Employee employee = employeeDao.selectEmployeeByIdAndEmail(101, "akshaykumar@gmail.com");
		//Employee employee = employeeDao.selectEmployeeByIdAndEmail(102, "gauravsharma@gmail.com");
		/*Employee employee = employeeDao.selectEmployeeByIdAndEmail(102, "akshaykumar@gmail.com");
		if (employee != null) {
			System.out.println("Valid Credentials.");
			System.out.println("Welcome " + employee.getFirstName() + " " + employee.getLastName());
		} else {
			System.out.println("Invalid Credentials.");
		}*/
		
		/*ArrayList<Employee> employeesList = employeeDao.selectAllEmployees();
		for (Employee employee : employeesList) {
			System.out.println(employee.getEmployeeId());
			System.out.println(employee.getFirstName());
			System.out.println(employee.getLastName());
			System.out.println(employee.getDateOfJoining());
			System.out.println(employee.getEmailAddress());
			System.out.println(employee.getMobileNumber());
			System.out.println();
		}*/
	}
} 