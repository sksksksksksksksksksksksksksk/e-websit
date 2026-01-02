package com.example.first.resporty;

import com.example.first.database.model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface resporty extends JpaRepository<model,Integer> {
}
