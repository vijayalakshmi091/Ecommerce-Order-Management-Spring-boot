package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Orderentity;

@Repository

public interface Orderrepo extends JpaRepository<Orderentity,Integer> {

}