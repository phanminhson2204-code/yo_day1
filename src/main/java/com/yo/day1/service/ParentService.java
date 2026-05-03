package com.yo.day1.service;

import com.yo.day1.domain.entity.Parent;

import java.util.List;

public interface ParentService {
    List<Parent> findByAll();
    Parent create(Parent parent);
}