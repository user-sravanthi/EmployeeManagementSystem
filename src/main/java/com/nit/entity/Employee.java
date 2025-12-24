package com.nit.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="empm1")
@Data
public class Employee implements Serializable
{
    @Column
    @Id
    @SequenceGenerator(name="gen1",sequenceName ="emp_seq",initialValue = 1,allocationSize = 1)
    @GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	private Integer id;
    @Column(length=20)
	private String name;
	private Integer deptno;
	@Column(length=20)
	private String job;
	private Integer sal;
		
}
