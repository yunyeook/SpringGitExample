package com.example.myapp.hr.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.myapp.hr.model.Emp;
import com.example.myapp.hr.service.EmpService;
import com.example.myapp.hr.service.IEmpService;

@Controller
@RequestMapping("/hr")
public class EmpController {

	@Autowired
	IEmpService empService;

	
	@GetMapping("/count")
	public String empCount(Model model) {
		model.addAttribute("count", empService.getEmpCount());
		return "hr/view";
	}
	
	@GetMapping("/{employeeId}")
	public String getEmpInfo(@PathVariable int employeeId, Model model) {
		Map<String,Object> emp = empService.getEmpInfo(employeeId);
		model.addAttribute("emp",emp);
		return "hr/view";
	}
	
	@GetMapping("/list")
	public String getAllEmpInfo(Model model) {
		  List<Emp> empList = empService.getAllEmpInfo();
		    System.out.println(empList);
		    System.out.println(empList.get(0).getClass());
		model.addAttribute("empList", empList);
		return "hr/list";
	}
}
