package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    @Autowired
    private DepartmentRepository repo;

    @PostMapping
    public ResponseEntity<Department> creaDepartment(@RequestBody Department dpt){
        return new ResponseEntity<>(repo.save(dpt),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAll(){
        return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
    }

    @GetMapping("/{departmentId}")
    public ResponseEntity<Department> getbyId(@PathVariable Long departmentId){
        return new ResponseEntity<>(repo.findById(departmentId).orElseThrow(),HttpStatus.OK);
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<?> getbyId(@PathVariable int pageNumber,@PathVariable int pageSize){
        Pageable pageable=PageRequest.of(pageNumber, pageSize);
        return new ResponseEntity<>(repo.findAll(pageable),HttpStatus.OK);
    }

    @PutMapping("/{departmentId}")
    public ResponseEntity<Department> update(@PathVariable Long departmentId,@RequestBody Department department){
        Department d=repo.findById(departmentId).orElseThrow();
        d.setDepartmentName(department.getDepartmentName());
        d.setContactEmail(department.getContactEmail());
        d.setContactPhone(department.getContactPhone());
        return new ResponseEntity<>(repo.save(d),HttpStatus.OK);
    }

    @DeleteMapping("/{departmentId}")
    public String deleted(@PathVariable Long departmentId){
        repo.deleteById(departmentId);
        return "Deleted Successsfully";
    }

}
