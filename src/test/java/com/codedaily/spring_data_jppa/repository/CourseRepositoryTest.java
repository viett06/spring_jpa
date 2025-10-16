package com.codedaily.spring_data_jppa.repository;

import com.codedaily.spring_data_jppa.entity.Course;
import com.codedaily.spring_data_jppa.entity.Student;
import com.codedaily.spring_data_jppa.entity.Teacher;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


import java.util.List;


@Slf4j
@SpringBootTest

class CourseRepositoryTest {
    @Autowired
    private CourseRepository courseRepository;


    @Test
    public void printCourses(){
        List<Course> courses = courseRepository.findAll();
        log.info("Courses = " + courses);
    }
    @Test
    public void saveCourseWithTeacher(){
        Teacher teacher = Teacher.builder()
                .firstName("le")
                .lastName("hanh")
                .build();

        Course course = Course.builder()
                .credit(6)
                .title("Python")
                .teacher(teacher)
                .build();
        courseRepository.save(course);
    }
    @Test
    public void findAllPagination(){
       Pageable firstPageWithThreeRecord =
               PageRequest.of(0,3);
       Pageable secondPageWithTwoRecords =
               PageRequest.of(1,2);
       List<Course> courses = courseRepository.findAll(firstPageWithThreeRecord).getContent();
       Long totalElements = courseRepository.findAll(firstPageWithThreeRecord).getTotalElements();
       Integer totalPages = courseRepository.findAll(firstPageWithThreeRecord).getTotalPages();
       log.info("totalPages = " + totalPages);
       log.info("totalElements = " + totalElements);
       log.info("course = "+ courses);
    }
    @Test
    public void findAllSorting(){
        Pageable sortByTitle = PageRequest.of(0,2, Sort.by("title"));
        Pageable sortByCreditDesc = PageRequest.of(0,2,Sort.by("credit").descending());
        Pageable sortByTitleAndCreditDesc = PageRequest.of(0,2, Sort.by("title").descending()
                .and(Sort.by("credit")));
        List<Course> courses1 = courseRepository.findAll(sortByTitle).getContent();
        List<Course> courses2 = courseRepository.findAll(sortByCreditDesc).getContent();
        List<Course> courses3 = courseRepository.findAll(sortByTitleAndCreditDesc).getContent();

        log.info("courses = "+ courses1);
        log.info("courses = "+ courses2);
        log.info("courses = "+ courses3);
    }
    @Test
    public void printFindByTitleContaining(){
        Pageable firstPageTenRecords =
                PageRequest.of(0,4);
        List<Course> courses = courseRepository.findByTitleContaining("D", firstPageTenRecords).getContent();
        log.info("course = "+ courses);
    }
    @Test
    public void saveCourseWithStudentAndTeacher(){
        Teacher teacher = Teacher.builder()
                .firstName("hieu")
                .lastName("nguyen")
                .build();
        Student student = Student.builder()
                .firstName("hai")
                .lastName("nguyen")
                .emailId("hainguyen@gamil.com")
                .build();
        Course course = Course.builder()
                .title("AI")
                .credit(12)
                .teacher(teacher)
                .build();
        course.aadStudents(student);
        courseRepository.save(course);


    }

}