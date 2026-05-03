package com.yo.day1.service.impl;

import com.yo.day1.domain.entity.Course;
import com.yo.day1.repository.CourseRepository;
import com.yo.day1.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    public List<Course> findAll(){
        return courseRepository.findAll();
    }

    public Optional<Course> findById(Long id){
        return courseRepository.findById(id);
    }

    public Course save(Course course){
        return courseRepository.save(course);
    }
<<<<<<< HEAD
=======

    @Override
    public Course updateCourse(Long id, Course courseDetails) {

        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        existingCourse.setName(courseDetails.getName());
        existingCourse.setCourseCode(courseDetails.getCourseCode());
        existingCourse.setDescriptionl(courseDetails.getDescriptionl());
        existingCourse.setTuitionFee(courseDetails.getTuitionFee());
        existingCourse.setTotalSessions(courseDetails.getTotalSessions());
        existingCourse.setIsActive(courseDetails.getIsActive());

        return courseRepository.save(existingCourse);
    }

    @Override
    public void deleteCourse(Long id) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        courseRepository.delete(existingCourse);
    }
>>>>>>> 1465a58 (Bai Tap Ve Nha)
}
