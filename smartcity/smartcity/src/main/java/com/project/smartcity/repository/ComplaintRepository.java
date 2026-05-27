package com.project.smartcity.repository;

import com.project.smartcity.model.Complaint;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository
        extends JpaRepository<Complaint,Long>{

    List<Complaint> findAll();

}