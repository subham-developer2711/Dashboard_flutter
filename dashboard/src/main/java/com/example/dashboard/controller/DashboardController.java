package com.example.dashboard.controller;

import com.example.dashboard.model.DashboardData;
import com.example.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private DashboardService service;

    @GetMapping
    public List<DashboardData> getAll() {
        return service.getAll();
    }

    @PostMapping
    public DashboardData create(@RequestBody DashboardData data) {
        return service.save(data);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}