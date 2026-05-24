package com.itsaga.hello_api.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itsaga.hello_api.model.Employee;

@RestController
public class HelloController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello Spring Boot.....I'm Gnana";
	}
	
	@GetMapping("/company")
	public String company() {
		return "ITSAGA";
	}
	@GetMapping("/employee")
	public Employee emp() {
		Employee employee=new Employee(357357, "Gnana", "BackendDev");
		return employee;
	}
	@GetMapping("/date")
	public LocalDate date() {
		return LocalDate.now();
	}
	@GetMapping("/time")
	public LocalTime time() {
		return LocalTime.now();
		
	}
	@GetMapping("/zone")
	public ZonedDateTime zone_dt() {
		return ZonedDateTime.now();
	}

}

/*


Spring Boot automatically converts Java object → JSON using:: Jackson library
You don’t write JSON manually.


*/