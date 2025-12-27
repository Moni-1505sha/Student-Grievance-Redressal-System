package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceService {
    @Autowired
    private GrievanceRepository repo;

    public Grievance Create(Grievance g){
        return repo.save(g);
    }
    public List<Grievance> getAll(){
        return repo.findAll();
    }
    public Grievance getById(Long grievanceId){
       return repo.findById(grievanceId).orElse(null);
    }

    public Grievance update(Long grievanceId,Grievance g){
        Grievance gv=repo.findById(grievanceId).orElse(null);
        gv.setTitle(g.getTitle());
        gv.setDescription(g.getDescription());
        gv.setPriority(g.getPriority());
        gv.setComplainant(g.getComplainant());
        gv.setGrievanceCategory(g.getGrievanceCategory());
        return repo.save(gv);
    }

    public boolean delete(Long grievanceId){
        if(repo.existsById(grievanceId)){
            repo.deleteById(grievanceId);
            return true;
        }
        return false;
    }
}
