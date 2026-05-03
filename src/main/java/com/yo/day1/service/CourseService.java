package com.yo.day1.service;

import com.yo.day1.domain.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> findAll();

    Optional<Course> findById(Long id);

    Course save(Course course);
<<<<<<< HEAD
=======



    Course updateCourse(Long id, Course courseDetails);

    void deleteCourse(Long id);
>>>>>>> 1465a58 (Bai Tap Ve Nha)
}
