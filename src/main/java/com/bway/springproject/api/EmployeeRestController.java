package com.bway.springproject.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.bway.springproject.model.Employee;
import com.bway.springproject.model.Product;
import com.bway.springproject.repository.ProductRepository;
import com.bway.springproject.service.EmployeeService;

@RestController
public class EmployeeRestController {
	
	@Autowired
	private ProductRepository prodRepo;
	
	@Autowired
	private EmployeeService empService;
	
	@GetMapping("/api/emp/list")
	public  List<Employee> getAll() {
		
		return empService.getAllEmpls();
	}

	@GetMapping("/api/emp/{id}")
	public Employee getOne(@PathVariable("id") Long id) {
		
		return empService.getEmpById(id);
	}
	
	@PostMapping("/api/emp/add")
	public String add(@RequestBody Employee emp) {
		
		empService.addEmp(emp);
		
		return "added success";
	}
	
	@PutMapping("/api/emp/update")
	public String update(@RequestBody Employee emp) {
		
		empService.updateEmp(emp);
		return "update success";
	}
	
	@DeleteMapping("/api/emp/delete/{id}")
	public String delete(@PathVariable("id") Long id) {
		
		empService.deleteEmp(id);
		return "delete success";
	}
	
	@GetMapping("/api/emp/j2o")
	public String jsonToObjet() {
		
		RestTemplate  temp = new RestTemplate();
		Employee emp = temp.getForObject("http://localhost:8080/api/emp/1", Employee.class);
		
		return "FirstName = "+emp.getFname();
	}
	
	@GetMapping("/api/emp/ja2oa")
	public String jsonArrayToObjArray() {
		RestTemplate  temp = new RestTemplate();
		Employee[] emps = temp.getForObject("http://localhost:8080/api/emp/list", Employee[].class);
		
		return " Name  = "+emps[1].getFname()+" "+emps[1].getLname();
	}
	
	
	
	@GetMapping("/api/callApi")
	public String loadProducts() {
		
		RestTemplate  temp = new RestTemplate();
		Product[]  plist = temp.getForObject("https://fakestoreapi.com/products", Product[].class);
	
		prodRepo.saveAll(List.of(plist));
		
		return "success";
	}
	
}
