package com.codedaily.spring_data_jppa.repository;

import com.codedaily.spring_data_jppa.entity.Course;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findByTitleContaining(
            String title, Pageable pageable
    );

}
