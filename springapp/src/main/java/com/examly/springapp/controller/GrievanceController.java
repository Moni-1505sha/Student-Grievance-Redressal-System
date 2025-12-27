package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;


@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {
      
    @Autowired
    private GrievanceService service;

    @PostMapping
    public ResponseEntity<Grievance> Create(@RequestBody Grievance g){
        Grievance gv=service.Create(g);
        if(gv==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(gv,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAll(){
        List<Grievance> gv=service.getAll();
        if(gv==null || gv.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(gv,HttpStatus.OK);
    }


    @GetMapping("/{grievanceId}")
    public ResponseEntity<?> getById(@PathVariable Long grievanceId){
        Grievance gv=service.getById(grievanceId);
        if(gv==null){
            return new ResponseEntity<>("Grievance not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(gv,HttpStatus.OK);
    }

    @PutMapping("/{grievanceId}")
    public ResponseEntity<Grievance> update(@PathVariable Long grievanceId,@RequestBody Grievance g){
        Grievance gv=service.update(grievanceId,g);
        if(gv==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(gv,HttpStatus.OK);
    }

    @DeleteMapping("/{grievanceId}")
    public ResponseEntity<String> delete(@PathVariable Long grievanceId){
        boolean gv=service.delete(grievanceId);
        if(!gv){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
 
    
}
