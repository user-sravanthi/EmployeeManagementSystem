package com.nit.conclass;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.entity.Employee;
import com.nit.service.ServiceClass;

@Controller
@RequestMapping("/employee")
public class ConClass {

	@Autowired
	private ServiceClass ser;
	
	@GetMapping("/")
	public String home()
	{
		return "home";
	}
	
	@GetMapping("/report")
	public String showAllEmps(Map<String,Object> map)
	{
		List<Employee> list = ser.showAll();
		map.put("allEmps", list);
		return "report";
	}
	
	@GetMapping("/add")
	public String regEmps(@ModelAttribute("e") Employee emp)
	{
		return "register";
	}
	
	@PostMapping("/add")
	public String addEmps(@ModelAttribute("e") Employee emp,RedirectAttributes ra)
	{
		ra.addFlashAttribute("resultMsg",ser.addEmp(emp));
		return "redirect:report";
	}
	
	@GetMapping("/edit")
	public String editEmp(@RequestParam("id") Integer id,@ModelAttribute("emp")Employee emp)
	{	
		BeanUtils.copyProperties(ser.getById(id), emp);
		return "edit";
	}
	
	@PostMapping("/edit")
	public String updateEmp(@ModelAttribute("emp") Employee emp,RedirectAttributes ra)
	{
		ra.addFlashAttribute("resultMsg",ser.updateEmp(emp));
		return "redirect:report";
	}
	
	@GetMapping("/delete")
	public String deleteEmp(@RequestParam("id") Integer id,RedirectAttributes ra)
	{
		ra.addFlashAttribute("resultMsg",ser.deleteEmp(id));
		return "redirect:report";
	}
}
