package com.placement.placement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.placement.placement.entity.College;
import com.placement.placement.repository.CollegeRepository;

@Service
public class CollegeService {

    @Autowired
    private CollegeRepository repository;

    public College addCollege(College college) {
        return repository.save(college);
    }

    public List<College> getAllColleges() {
        return repository.findAll();
    }

    public College getCollegeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public College updateCollege(Long id, College college) {
        College existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setCollegeName(college.getCollegeName());
            existing.setAddress(college.getAddress());
            existing.setEmail(college.getEmail());
            existing.setPhone(college.getPhone());
            return repository.save(existing);
        }
        return null;
    }

    public void deleteCollege(Long id) {
        repository.deleteById(id);
    }
}

