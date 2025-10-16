package com.codedaily.spring_data_jppa.repository;

import com.codedaily.spring_data_jppa.entity.Course;
import com.codedaily.spring_data_jppa.entity.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TeacherRepositoryTest {
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private CourseRepository courseRepository;
//@Test
//    public void saveTeacher(){
//    Course courseDBA = Course.builder()
//            .title("DBA")
//            .credit(5)
//            .build();
//    Course courseJava = Course.builder()
//            .title("Java")
//            .credit(5)
//            .build();
//        Teacher teacher = Teacher.builder()
//                .firstName("nguyen")
//                .lastName("hoa")
//                .courses(List.of(courseDBA,courseJava))
//                .build();
//        teacherRepository.save(teacher);
//    }


}