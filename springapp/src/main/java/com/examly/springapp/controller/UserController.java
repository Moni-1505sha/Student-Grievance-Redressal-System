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

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserRepository repo;

    @PostMapping
    public ResponseEntity<User> creagrievance(@RequestBody User user){
        return new ResponseEntity<>(repo.save(user),HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAll(){
        return repo.findAll();
    }

    @GetMapping("/{userId}")
    public User getbyId(@PathVariable Long userId){
        return repo.findById(userId).orElseThrow();
    }

    @PutMapping("/{userId}")
    public User update(@PathVariable Long userId,@RequestBody User user){
        User u=repo.findById(userId).orElseThrow();
        u.setUsername(user.getUsername());
        u.setEmail(user.getEmail());
        u.setPassword(user.getPassword());
        u.setRole(user.getRole());
        u.setPhoneNumber(user.getPhoneNumber());
        u.setDepartment(user.getDepartment());
        return repo.save(u);
    }

    @DeleteMapping("/{userId}")
    public String deleted(@PathVariable Long userId){
        repo.deleteById(userId);
        return "Deleted Successsfully";
    }
}
