package com.bway.springproject.service;

import java.util.List;

import com.bway.springproject.model.Department;

public interface DepartmentService {

	void addDept(Department d);

	void deleteDept(int id);

	void updateDept(Department d);

	Department getDeptById(int id);

	List<Department> getAllDepts();
}
