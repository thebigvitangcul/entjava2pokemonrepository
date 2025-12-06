package com.example.demo.repository;

import com.example.demo.entity.Runner;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RunnerRepository extends JpaRepository<Runner, Long>{
    
    List<Runner> findByNameContainingIgnoreCase(String keyword);

}
