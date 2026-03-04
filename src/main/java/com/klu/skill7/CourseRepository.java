package com.klu.skill7;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Integer> {

    List<Course> findByTitleContainingIgnoreCase(String title);

}