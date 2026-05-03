package com.yo.day1.service.impl;

import com.yo.day1.domain.entity.Parent;
import com.yo.day1.repository.ParentRepository;
import com.yo.day1.service.ParentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {
    private final ParentRepository parentRepository;

    @Override
    public List<Parent> findByAll() {
        return parentRepository.findAll();
    }

    @Override
    public Parent create(Parent parent) {
        return parentRepository.save(parent);
    }
}