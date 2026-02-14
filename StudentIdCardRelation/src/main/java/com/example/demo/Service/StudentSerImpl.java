package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repo.StudentRepo;
@Service
public class StudentSerImpl implements StudentService{
	
	@Autowired
	StudentRepo studentRepo;

	@Override
	public void saveStudent(Student student) {
		studentRepo.save(student);
		
	}

	@Override
	public Student getStudent(int id) {
		return studentRepo.findById(id).get();
	}

	@Override
	public List<Student> getAllStudent() {
		return studentRepo.findAll();
	}

}
