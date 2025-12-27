package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;

import com.examly.springapp.repository.CommentRepository;


@Service
public class CommentService{
    @Autowired
    private CommentRepository repo;

    public Comment add(Comment c){
        return repo.save(c);
    }
    public List<Comment> getAll(){
        return repo.findAll();
    }
    public Comment getById(Long commentId){
        return repo.findById(commentId).orElse(null);
    }

    public Comment update(Long commentId,Comment c){
        Comment ct=repo.findById(commentId).orElse(null);
        ct.setContent(c.getContent());
        ct.setGrievance(c.getGrievance());
        ct.setIsInternal(c.getIsInternal());
        ct.setUser(c.getUser());
        return repo.save(ct);
    }
}
