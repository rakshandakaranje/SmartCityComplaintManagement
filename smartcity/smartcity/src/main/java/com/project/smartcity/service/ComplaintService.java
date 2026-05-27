package com.project.smartcity.service;

import com.project.smartcity.model.Complaint;

import com.project.smartcity.repository.ComplaintRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ComplaintService {

    @Autowired

    ComplaintRepository repo;

    public void saveComplaint(

            Complaint complaint

    ){

        repo.save(

                complaint

        );

    }

    public Complaint getComplaint(

            Long id

    ){

        return repo

                .findById(id)

                .orElse(null);

    }

    public List<Complaint>

    getAllComplaints(){

        return repo.findAll();

    }

}