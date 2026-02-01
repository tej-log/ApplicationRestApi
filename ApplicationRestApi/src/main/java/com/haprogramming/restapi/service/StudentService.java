package com.haprogramming.restapi.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.haprogramming.restapi.model.Student;

@Service
public class StudentService {
	
  private final Map<Long ,Student>studentMap= new HashMap<>();
  private long idCounter=1;
  
  public List<Student>getAllStudents(){
	  return new ArrayList<>(studentMap.values());
  }
  
  public Student AddStudent(Student student) {
	  student.setId(idCounter++);
	  studentMap.put(student.getId(),student);
	  return student;
  }
  public Student updateStudent(Long id ,Student student) {
	  if(studentMap.containsKey(id)) {
		  student.setId(id);
		  studentMap.put(id, student);
		  return student;
	  }
	  return null;
  }
  

}
