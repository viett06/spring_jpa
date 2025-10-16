package com.codedaily.spring_data_jppa;

import com.codedaily.spring_data_jppa.entity.Guardian;
import com.codedaily.spring_data_jppa.entity.Student;
import com.codedaily.spring_data_jppa.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest

class RepositoryTest {
    @Autowired
    private StudentRepository studentRepository;
    @Test
    public void saveStudent(){
        Student student = Student.builder()
                .emailId("vanviet0611@gmail.com")
                .firstName("van")
                .lastName("viet")
                //.guardianName("han")
                //.guardianEmail("hanle0611@gamail.com")
                //.guardianMobile("0942323232")
                .build();
        studentRepository.save(student);
    }
    @Test
    public void saveStudentWithGuardian(){
        Guardian guardian = Guardian.builder()
                .name("han")
                .email("hanle0611@gmail.com")
                .mobile("1942323232")
                .build();
        Student student = Student.builder()
                .firstName("le")
                .lastName("nhat")
                .emailId("lenhat076@gmail.com")
                .guardian(guardian)
                .build();
        studentRepository.save(student);
    }
@Test
    public void printAllStudent(){
    List<Student> students = studentRepository.findAll();
    System.out.println("studentList = "+ students);
    }
    @Test
    public void  printStudentByFirstName(){
        List<Student> students = studentRepository.findByFirstName("le");
        System.out.println("student = " + students);
    }
    @Test
    public void printStudentByFirstNameContaining(){
        List<Student> students = studentRepository.findByFirstNameContaining("l");
        System.out.println("students = "+ students);
    }
    @Test
    public void printStudentByGuardianName(){
        List<Student> students = studentRepository.findByGuardianName("han");
        System.out.println("students = " + students);
    }
    @Test
    public void printStudentByEmailAddress(){
        Student student = studentRepository.getStudentByEmailAddress("lenhat076@gmail.com");
        log.info("Student = " + student);
    }
    @Test
    public void printStudentFirstNameByEmailAddress(){
        String firstName = studentRepository.getStudentFirstNameByEmailAddress("lenhat076@gmail.com");
        log.info("Student = " + firstName);
    }
    @Test
    public void printStudentByEmailAddressNative(){
        Student student = studentRepository.getStudentByEmailAddressNative("lenhat076@gmail.com");
        log.info("Student = " + student);
    }
    @Test
    public void printStudentByEmailAddressNativeParam(){
        Student student = studentRepository.getStudentByEmailAddressNativeParam("lenhat076@gmail.com");
        log.info("student = " + student);
    }
    @Test
    public void printUpdateStudentNameByEmailIdTest(){
         int field = studentRepository.updateStudentNameByEmailId("lee","lenhat076@gmail.com");
         log.info("affect field = " + field);
    }



}