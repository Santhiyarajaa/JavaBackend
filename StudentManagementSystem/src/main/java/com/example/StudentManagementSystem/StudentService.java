package com.example.StudentManagementSystem;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class StudentService {
@Autowired
StudentRepository repo;
//getmapping`
public List<Student> getData() {
	
	return repo.findAll();
}

//postmapping (inserting)
public Student saveStudent (Student stud) {
return repo.save(stud);
}
//getmapping by id
public Student getStudentById(int id) 
{
	return repo.findById(id).orElse(null);
}
//updatemapping by 
public Student updateStudent(int id, Student stud) {
    Student existing = repo.findById(id).orElse(null);
    if (existing != null) {
        existing.setName(stud.getName());
        existing.setMarks(stud.getMarks());
        return repo.save(existing);
    }
    return null;
}

}


