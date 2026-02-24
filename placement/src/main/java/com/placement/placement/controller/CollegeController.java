package com.placement.placement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.placement.placement.entity.College;
import com.placement.placement.service.CollegeService;

@RestController
@RequestMapping("/college")
@CrossOrigin(origins = "http://localhost:4200")

public class CollegeController {

    @Autowired
    private CollegeService service;

    @PostMapping("/add")
    public College addCollege(@RequestBody College college) {
        return service.addCollege(college);
    }

    @GetMapping("/all")
    public List<College> getAllColleges() {
        return service.getAllColleges();
    }

    @GetMapping("/{id}")
    public College getCollege(@PathVariable Long id) {
        return service.getCollegeById(id);
    }

    @PutMapping("/update/{id}")
    public College updateCollege(@PathVariable Long id, @RequestBody College college) {
        return service.updateCollege(id, college);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCollege(@PathVariable Long id) {
        service.deleteCollege(id);
        return "College deleted successfully";
    }
}
