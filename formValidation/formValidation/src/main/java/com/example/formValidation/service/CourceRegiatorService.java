package com.example.formValidation.service;

import com.example.formValidation.model.CourceRegister;
import com.example.formValidation.model.Cources;
import com.example.formValidation.repo.CourceDetailsRepo;
import com.example.formValidation.repo.CourceRegitorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourceRegiatorService {

    @Autowired
    CourceRegitorRepo CourceRegistorRepo;


    public List<CourceRegister> courcesRegistor() {
        return CourceRegistorRepo.findAll();
    }


    public void endrolledCource(int sNo, String name, String cource, String email, String gender, int phoneNumber) {
        CourceRegister CourceRegister = new CourceRegister(sNo,name,cource,email,gender,phoneNumber);
    }
}
