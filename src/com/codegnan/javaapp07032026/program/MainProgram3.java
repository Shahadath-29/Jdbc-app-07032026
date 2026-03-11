package com.codegnan.javaapp07032026.program;

import com.codegnan.javaapp07032026.dao.EmployeeDao;

public class MainProgram3 {
	public static void main(String[] args) {
		EmployeeDao employeeDao = new EmployeeDao();
		
		employeeDao.selectAllEmployees();		
	}
} 