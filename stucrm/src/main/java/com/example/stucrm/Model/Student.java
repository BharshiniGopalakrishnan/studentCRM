package com.example.stucrm.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Student {
    @Id
    private long rno;
    @NotBlank(message ="Name is Mandatory")
    @Size(min =2,max = 50,message ="name must be 2-50 characters")
    private String name;
    @NotBlank(message = "Email is Mandatory")
    @Email(message = "Email must be valid")
    private String email;
    @NotBlank(message = "dept is Mandatory")
    private String dept;
    @NotBlank(message = "year is Mandatory")
    private String year;

    public Student( long rno,String name, String email, String dept, String year) {
        this.rno=rno;
        this.name = name;
        this.email = email;
        this.dept = dept;
        this.year = year;
    }
    public Student(){}
}
