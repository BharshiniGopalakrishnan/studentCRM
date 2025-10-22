package com.example.stucrm.Service;

import com.example.stucrm.Model.Student;
import com.example.stucrm.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepo studentRepo;

    public List<Student> viewStudent() {
        return studentRepo.findAll();
    }

    public Student addStudent(long rno,String name, String email, String dept, String year) {
        Student s=new Student(rno,name,email,dept,year);
        return studentRepo.save(s);

    }

    public String updateStudent(int rno, String name, String email, String dept, String year) {
    return studentRepo.findById(rno).map(student ->
    {
        student.setName(name);
        student.setEmail(email);
        student.setDept(dept);
        student.setYear(year);
        studentRepo.save(student);
        return "Successfully updated the id "+rno;
    }).orElse("OOPs! can't found "+rno);

    }

    public String deleteById(int rno) {
        studentRepo.deleteById(rno);
        return "Student removed Successfully: "+rno;
    }

    public Student searchId(int rno) {
       return studentRepo.findById(rno).orElseThrow(()->new RuntimeException("Sorry! can't found"));
    }

    public List<Student> searchByName(String name) {
        return studentRepo.findByNameContainingIgnoreCase(name);
    }
}
