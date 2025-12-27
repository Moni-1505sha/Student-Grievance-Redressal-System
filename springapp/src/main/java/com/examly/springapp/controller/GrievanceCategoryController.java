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

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService service;

    @PostMapping
    public ResponseEntity<GrievanceCategory> Add(@RequestBody GrievanceCategory gc){
        GrievanceCategory g=service.Add(gc);
        return new ResponseEntity<>(g,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAll(){
        List<GrievanceCategory> g=service.getAll();
        return new ResponseEntity<>(g,HttpStatus.OK);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<GrievanceCategory> getById(@PathVariable Long categoryId){
        GrievanceCategory g=service.getById(categoryId);
        return new ResponseEntity<>(g,HttpStatus.OK);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<GrievanceCategory> update(@PathVariable Long categoryId,@RequestBody GrievanceCategory gc){
        GrievanceCategory g=service.update(categoryId,gc);
        return new ResponseEntity<>(g,HttpStatus.OK);
    }

    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> search(@PathVariable String query){
        List<GrievanceCategory> g=service.search(query);
        return new ResponseEntity<>(g,HttpStatus.OK);
    }
    
}
