package in.skit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.skit.binding.Student;
import in.skit.service.StudentService;

@Controller
public class StudentController 
{
	@Autowired
	private StudentService service;
	
	@GetMapping("/")
	public String loadIndexPage(Model model) 
	{
		formInitBinding(model);
		return "index";
	}

	private void formInitBinding(Model model) {
		model.addAttribute("student", new Student());//send data controller to UI, empty student obj into the model
		model.addAttribute("courses",service.getCourse());//sending courses data to the dropdown 
		model.addAttribute("prefTimings",service.gtTimings());
	}
	
	@PostMapping("/save")
	public String saveStudent(Student s,Model model) 
	{
		
		//System.out.println(s);
		boolean isSaved=service.saveStudent(s);
		if(isSaved)
		{
		model.addAttribute("msg", "Data saved....");
		} 
		formInitBinding(model);
		return "index";	
	}
}
