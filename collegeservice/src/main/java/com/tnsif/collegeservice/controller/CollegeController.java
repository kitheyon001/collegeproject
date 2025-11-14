package com.tnsif.collegeservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

import com.tnsif.collegeservice.entity.College;
import com.tnsif.collegeservice.service.*;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    // Get all colleges
    @GetMapping
    public List<College> getAllColleges() {
        return collegeService.getAllColleges();
    }

    // Get a specific college by ID
    @GetMapping("/{collegeId}")
    public ResponseEntity<College> getCollegeById(@PathVariable int collegeId) {
        College college = collegeService.getCollegeById(collegeId);
        if (college != null) {
            return new ResponseEntity<>(college, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Add a new college
    @PostMapping
    public ResponseEntity<String> addCollege(@RequestBody College newCollege) {
        collegeService.addCollege(newCollege);
        return new ResponseEntity<>("College added successfully!", HttpStatus.CREATED);
    }

    // Update existing college details
    @PutMapping("/{collegeId}")
    public ResponseEntity<College> updateCollege(@PathVariable int collegeId, @RequestBody College updatedCollege) {
        College existingCollege = collegeService.getCollegeById(collegeId);

        if (existingCollege != null) {
            existingCollege.setCollegeName(updatedCollege.getCollegeName());
            existingCollege.setUniversity(updatedCollege.getUniversity());
            existingCollege.setLocation(updatedCollege.getLocation());
            existingCollege.setEstablishedYear(updatedCollege.getEstablishedYear());
            existingCollege.setPrincipalName(updatedCollege.getPrincipalName());
            existingCollege.setContactEmail(updatedCollege.getContactEmail());
            existingCollege.setContactNumber(updatedCollege.getContactNumber());

            collegeService.updateCollege(existingCollege);
            return new ResponseEntity<>(existingCollege, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete a college by ID
    @DeleteMapping("/{collegeId}")
    public ResponseEntity<String> deleteCollege(@PathVariable int collegeId) {
        College existingCollege = collegeService.getCollegeById(collegeId);
        if (existingCollege != null) {
            collegeService.deleteCollege(collegeId);
            return new ResponseEntity<>("College deleted successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("College not found!", HttpStatus.NOT_FOUND);
        }
    }
}
