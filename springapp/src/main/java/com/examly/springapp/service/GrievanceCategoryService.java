package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryService {
     @Autowired
     private GrievanceCategoryRepository repo;

     public GrievanceCategory Add(GrievanceCategory g){
        return repo.save(g);
     }

     public List<GrievanceCategory> getAll(){
        return repo.findAll();
     }

     public GrievanceCategory getById(Long categoryId){
        return repo.findById(categoryId).orElse(null);
     }

     public GrievanceCategory update(Long categoryId,GrievanceCategory g){
        GrievanceCategory gc=repo.findById(categoryId).orElse(null);
        gc.setCategoryName(g.getCategoryName());
        gc.setDescription(g.getDescription());
        return repo.save(gc);
     }
     public List<GrievanceCategory>search(String query){
      return repo.findByCategoryNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query,query);
     }
   

}
