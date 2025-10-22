package com.example.stucrm.Controller;


import com.example.stucrm.Model.Student;
import com.example.stucrm.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping("/")
    public List<Student> viewStudent(){
        return studentService.viewStudent();
    }

    @PostMapping("/")
    public Student addStudent(@Valid @RequestBody Student student){
        return studentService.addStudent(
                student.getRno(),
                student.getName(),
                student.getEmail(),
                student.getDept(),
                student.getYear()
        );
    }

    @PutMapping("/{rno}")
    public String updateStudent(@PathVariable long rno, @Valid @RequestBody Student student){
        return studentService.updateStudent(
                Math.toIntExact(rno),
                student.getName(),
                student.getEmail(),
                student.getDept(),
                student.getYear()
        );
    }

    @DeleteMapping("/{rno}")
    public String deleteById(@PathVariable int rno){
        return studentService.deleteById(rno);
    }

    @GetMapping("/{rno}")
    public Student searchId(@PathVariable int rno){
        return studentService.searchId(rno);
    }

    @GetMapping("/search")
    public List<Student> searchName(@RequestParam String name){
        return studentService.searchByName(name);
    }
}
