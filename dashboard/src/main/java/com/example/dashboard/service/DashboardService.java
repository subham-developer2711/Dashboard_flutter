package com.example.dashboard.service;

import com.example.dashboard.model.DashboardData;
import com.example.dashboard.repository.DashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private DashboardRepository repository;

    public List<DashboardData> getAll() {
        return repository.findAll();
    }

    public DashboardData save(DashboardData data) {
        return repository.save(data);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}