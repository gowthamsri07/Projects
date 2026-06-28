package com.example.formValidation.service;

import com.example.formValidation.model.Cources;
import com.example.formValidation.repo.CourceDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourcesSerivce {

    @Autowired
    CourceDetailsRepo CourceDetailsRepo;

    public List<Cources> courcesList() {
        return CourceDetailsRepo.findAll();
    }
}
