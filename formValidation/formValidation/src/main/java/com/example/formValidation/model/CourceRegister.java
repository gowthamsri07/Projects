package com.example.formValidation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class CourceRegister {
    @Id
    private int s_no;
    private String Name;
    private String Cource;
    private String email;
    private String Gender;
    private int PhoneNumber;
}

public CourceRegister(int sNo,String name, String cource,String email,String gender,int phonenumber){

}
