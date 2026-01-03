package in.skit.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.skit.binding.Student;
import in.skit.controller.StudentController;
import in.skit.entity.StudentEntity;
import in.skit.repository.StudentRepository;

@Service
public class StudentService 
{

   
	@Autowired
	private StudentRepository repo;

	public boolean saveStudent(Student student)
	{
		System.err.println(student);
		StudentEntity entity = new StudentEntity();
		BeanUtils.copyProperties(student, entity);
		entity.setTimings(Arrays.toString(student.getTimings()));
		repo.save(entity);
		System.out.println(entity);
		return true;
	}
	public List<String> getCourse()
	{
		return Arrays.asList("Java","Python","Devops","AWS");
	}
	
	public List<String> gtTimings()
	{
		return Arrays.asList("Morning","Afternoon","Evening");
	}
}
