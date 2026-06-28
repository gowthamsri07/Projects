package com.example.formValidation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Cources {
    @Id
    private int s_no;
    private String Cource;
    private String Courdinator;
    private int Price;
}
