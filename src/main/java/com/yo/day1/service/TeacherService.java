package com.yo.day1.service;

import com.yo.day1.domain.entity.Teacher;

import java.util.List;

public interface TeacherService {
    List<Teacher> findByAll();
    Teacher create(Teacher teacher);

}