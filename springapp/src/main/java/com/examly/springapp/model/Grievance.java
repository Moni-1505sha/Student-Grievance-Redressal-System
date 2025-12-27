package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;


@Entity
public class Grievance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long grievanceId;
    @Column
    private String title;
    @Column
    private String description;
    @Column
    private String priority;
    @ManyToOne
    private User complainant;
    @ManyToOne
    private GrievanceCategory grievanceCategory;

    public void setId(Long grievanceId){
        this.grievanceId=grievanceId;
    }
    public Long getId(){
        return grievanceId;
    }

    public void setTitle(String title){
        this.title=title;
    }
    public String getTitle(){
        return title;
    }

    public void setDescription(String description){
        this.description=description;
    }
    public String getDescription(){
        return description;
    }

    public void setPriority(String priority){
        this.priority=priority;
    }
    public String getPriority(){
        return priority;
    }

    public void setComplainant(User complainant){
        this.complainant=complainant;
    }
    public User getComplainant(){
        return complainant;
    }

    public void setGrievanceCategory(GrievanceCategory grievanceCategory){
         this.grievanceCategory=grievanceCategory;
    }
    public GrievanceCategory getGrievanceCategory(){
        return grievanceCategory;
    }
}
