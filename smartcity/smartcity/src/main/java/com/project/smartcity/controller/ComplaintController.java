package com.project.smartcity.controller;

import com.project.smartcity.model.Complaint;

import com.project.smartcity.service.ComplaintService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
@Controller

public class ComplaintController {

    @Autowired

    ComplaintService service;
    @PostMapping("/submit")

    public String submit(
            @ModelAttribute Complaint complaint){

        complaint.setStatus(
                "Pending"
        );

        service.saveComplaint(
                complaint
        );

        return "redirect:/complaint?success=true";

    }
    @PostMapping("/trackComplaint")

    public String track(

            @RequestParam Long id,

            Model model

    ){

        Complaint complaint =
                service.getComplaint(id);

        model.addAttribute(
                "complaint",
                complaint
        );

        return "track";

    }
    @GetMapping("/admin")

    public String admin(

            Model model

    ){

        model.addAttribute(

                "complaints",

                service.getAllComplaints()

        );

        return "admin";

    }

}