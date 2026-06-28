package com.example.formValidation.controller;

import com.example.formValidation.model.CourceRegister;
import com.example.formValidation.model.Cources;
import com.example.formValidation.service.CourceRegiatorService;
import com.example.formValidation.service.CourcesSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourceController {

    @Autowired
    CourcesSerivce CourcesSerivce;

    @Autowired
    CourceRegiatorService CourceRegistorService;

    @GetMapping("/CourceRegistor")
    public List<CourceRegister> courcesRegistor() {
        return CourceRegistorService.courcesRegistor();
    }

    @GetMapping("/Cources")
    public List<Cources> CourceDetails(){
        return CourcesSerivce.courcesList();
    }

    @PostMapping("/CourceS/registor")
    public String endrolled(@RequestParam("s_no") int s_no,
                            @RequestParam("Name") String Name,
                            @RequestParam("Cource") String Cource,
                            @RequestParam("email") String email,
                            @RequestParam("Gender") String Gender,
                            @RequestParam("PhoneNumber") int PhoneNumber){
        CourceRegistorService.endrolledCource(s_no,Name,Cource,email,Gender,PhoneNumber);
        return "SUCCESSFULLY ADDED";
    }

}
