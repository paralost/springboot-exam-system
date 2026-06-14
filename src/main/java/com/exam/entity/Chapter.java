package com.exam.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "chapters")
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(name = "sort_order")
    private Integer sortOrder = 0;
    
    // Getter methods
    public Integer getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public Integer getSortOrder() {
        return sortOrder;
    }
    
    // Setter methods
    public void setId(Integer id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }
    
    // toString method
    @Override
    public String toString() {
        return "Chapter{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sortOrder=" + sortOrder +
                '}';
    }
}
