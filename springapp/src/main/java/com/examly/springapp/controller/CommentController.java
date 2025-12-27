package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping("/api")
public class CommentController {

    @Autowired
    private CommentService service;

    @PostMapping("/comments")
    public ResponseEntity<Comment> addComment(@RequestBody Comment cmt){
        Comment c=service.add(cmt);
        return new ResponseEntity<>(c,HttpStatus.CREATED);
    }
    @GetMapping("/comments")
    public ResponseEntity<List<Comment>> getAll(){
        List<Comment> c=service.getAll();
        return new ResponseEntity<>(c,HttpStatus.OK);
    }

    @GetMapping("/comments/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        Comment c=service.getById(id);
         return new ResponseEntity<>(c,HttpStatus.OK);
    }

    @PutMapping("/comments/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Comment cmt){
        Comment c=service.update(id,cmt);
        return new ResponseEntity<>(c,HttpStatus.OK);
    }

}
