package com.example.dashboard.model;

import jakarta.persistence.*;

@Entity
@Table(name = "dashboard_data")
public class DashboardData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Double value;
    private String category;

    public DashboardData() {
    }

    public DashboardData(Long id, String title, Double value, String category) {
        this.id = id;
        this.title = title;
        this.value = value;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}