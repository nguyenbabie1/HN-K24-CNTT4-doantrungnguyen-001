package com.example.DGNL_001.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String redirectToArtworkPage() {
        return "redirect:/artworks";
    }
}
