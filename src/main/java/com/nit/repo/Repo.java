package com.nit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.Employee;

public interface Repo extends JpaRepository<Employee, Integer> {

}
