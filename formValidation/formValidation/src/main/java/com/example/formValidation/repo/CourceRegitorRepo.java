package com.example.formValidation.repo;

import com.example.formValidation.model.CourceRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourceRegitorRepo extends JpaRepository<CourceRegister, Integer> {
}
