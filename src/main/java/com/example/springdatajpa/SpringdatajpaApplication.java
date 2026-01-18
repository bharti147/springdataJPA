package com.example.springdatajpa;

import com.example.springdatajpa.model.Student;
import com.example.springdatajpa.repo.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringdatajpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringdatajpaApplication.class, args);

        StudentRepository repo = context.getBean(StudentRepository.class);

//        Student s1 = context.getBean(Student.class);
//        s1.setName("Navin");
//        s1.setRollNo(104);
//        s1.setMarks(78);
//
//        Student s2 = context.getBean(Student.class);
//        s2.setName("Ates");
//        s2.setRollNo(103);
//        s2.setMarks(73);
//
//        Student s3 = context.getBean(Student.class);
//        s3.setName("Jack");
//        s3.setRollNo(102);
//        s3.setMarks(69);
//
// CREATE
//        repo.save(s1);
//        repo.save(s2);
//        repo.save(s3);

//  READ (ALL)
//        System.out.println(repo.findAll());

//  READ (BY ID)
//        Optional<Student> s= repo.findById(102);
//        System.out.println(s.orElse(new Student()));

//  READ (BY NAME)
//        System.out.println(repo.findByName("Navin"));


//  UPDATE
//        s1.setName("Navin");
//        s1.setRollNo(104);
//        s1.setMarks(34);
//        repo.save(s1);

//  DELETE
//         repo.delete(s2);


	}
}
