package com.firstporject.controller;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import javax.swing.*;

@Controller
public class HomeController {
    @GetMapping ({"/","","/home"})
    public String show(Model model) {
        model.addAttribute("title", "home");
        return "master";

    }

    @GetMapping ("/projects")
    public String showprojectpage(Model model){
        model.addAttribute("title", "projects");
        return "master";
    }


    @GetMapping ("/resume")
    public String showresumepage(Model model){
        model.addAttribute("title", "resume");
        return "master";
    }


    @GetMapping ("/contacts")
    public String showcontactpage(Model model)
    {
        model.addAttribute("title", "contacts");
        return "master";
    }
}
