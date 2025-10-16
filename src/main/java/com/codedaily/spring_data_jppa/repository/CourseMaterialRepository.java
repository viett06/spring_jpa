package com.codedaily.spring_data_jppa.repository;

import com.codedaily.spring_data_jppa.entity.CourseMaterial;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial,Long> {
}
