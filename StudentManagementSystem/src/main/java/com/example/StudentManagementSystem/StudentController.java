package com.example.StudentManagementSystem;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
@Autowired
StudentService ser;
@GetMapping("/get")
private List<Student> getStudentDetail()
{
return ser.getData();
}

@PostMapping("/post")
private Student createStudent(@RequestBody Student stud) {
return ser.saveStudent(stud);
}
@PutMapping("/{id}")
public ResponseEntity<Student> updateStudent(@PathVariable int id,@RequestBody Student studentData)
{
    Student updated = ser.updateStudent(id, studentData);
    return updated != null? ResponseEntity.ok(updated): ResponseEntity.notFound().build();
}

@GetMapping("/{id}")
public ResponseEntity<Student> getStudentById(@PathVariable int id)
{
    Student stud1 = ser.getStudentById(id);
    return (stud1 != null)? ResponseEntity.ok(stud1): ResponseEntity.notFound().build();
}

}



