package com.ds.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="EMPLOYEE2.0")
public class Employee {
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "STOCK_SEQ",initialValue = 1,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy =GenerationType.SEQUENCE )
	Integer Employee_Id;
	@Column(length = 25)
	String Employee_First_Name;
	@Column(length = 25)
	String Employee_Last_Name;
	Double Salary;
	String Joining_Date;
}
