package com.project.smartcity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class HomeController {

    @GetMapping("/")
    public String home(){

        return "home";

    }

    @GetMapping("/complaint")
    public String complaint(){

        return "complaint";

    }

    @GetMapping("/login")
    public String login(){

        return "login";

    }

    @GetMapping("/dashboard")
    public String dashboard(){

        return "dashboard";

    }
    @GetMapping("/track")

    public String track(){

        return "track";

    }
}