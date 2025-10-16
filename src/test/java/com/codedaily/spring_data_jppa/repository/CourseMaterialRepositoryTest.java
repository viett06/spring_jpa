package com.codedaily.spring_data_jppa.repository;

import com.codedaily.spring_data_jppa.entity.Course;
import com.codedaily.spring_data_jppa.entity.CourseMaterial;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;


@Slf4j
@SpringBootTest
class CourseMaterialRepositoryTest {
    @Autowired
    private CourseMaterialRepository courseMaterialRepository;
    @Test
    public void saveCourseMaterial(){
        Course course = Course.builder()
                .title("DSA")
                .credit(6)
                .build();
        CourseMaterial courseMaterial = CourseMaterial.builder()
                .url("www.google.com")
                .course(course)
                .build();
        courseMaterialRepository.save(courseMaterial);
    }
    @Test
    public void printCourseMaterial(){
        List<CourseMaterial> courseMaterials = courseMaterialRepository.findAll();
        log.info("CourseMaterials = " + courseMaterials);
    }

}