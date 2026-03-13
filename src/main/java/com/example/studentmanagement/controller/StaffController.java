package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Staff;
import com.example.studentmanagement.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/staff")
@CrossOrigin(origins="*")
public class StaffController {
    @Autowired
    private StaffService service;

    @PostMapping
    public Staff createStaff(@RequestBody Staff staff) {
        return service.createStaff(staff);
    }

    @GetMapping
    public List<Staff> getStaffs() {
        return service.getAllStaffs();
    }

    @GetMapping("/{id}")
    public Optional<Staff> getStaffById(@PathVariable String id) {
        return service.getStaffById(id);
    }
}