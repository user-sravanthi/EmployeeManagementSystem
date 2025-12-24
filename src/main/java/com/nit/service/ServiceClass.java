package com.nit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nit.entity.Employee;
import com.nit.repo.Repo;

@Service
public class ServiceClass {
	
	@Autowired
	private Repo repo;
	
	
	public List<Employee> showAll()
	{
		return repo.findAll();
	}
	
	public String addEmp(Employee e)
	{
		return "Employee record is save with id value ::"+repo.save(e);
	}
	
	public String updateEmp(Employee e)
	{
		Employee emp = repo.save(e);
		return "Employee record is udated with id value ::"+emp.getId();
	}
	
	public String deleteEmp(Integer id)
	{
		repo.deleteById(id);
		return "Employee id is deletd having id value ::"+id;
	}
	
	public Employee getById(Integer id)
	{
		return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid id"));
	}

}
