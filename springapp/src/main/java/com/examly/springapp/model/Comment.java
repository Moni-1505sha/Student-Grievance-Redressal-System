package com.examly.springapp.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentId;
    @Column
    private String content;
    @Column
    private Boolean isInternal;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="grievance_id")
    private Grievance grievance;
    @ManyToOne
    private User user;

    public void setId(Long commentId){
        this.commentId=commentId;
    }
    public Long getId(){
        return commentId;
    }

    public void setContent(String content){
        this.content=content;
    }
    public String getContent(){
        return content;
    }

    public void setIsInternal(Boolean isInternal){
        this.isInternal=isInternal;
    }
    public Boolean getIsInternal(){
        return isInternal;
    }

    public void setGrievance(Grievance grievance){
        this.grievance=grievance;
    }
    public Grievance getGrievance(){
         return grievance;
    }

    public void setUser(User user){
        this.user=user;
    }
    public User getUser(){
        return user;
    }
}
