package com.smartlegal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.smartlegal.model.Lawyer;
import com.smartlegal.service.LawyerService;

@RestController
@RequestMapping("/lawyers")
public class LawyerController {

    @Autowired
    private LawyerService service;

    @GetMapping
    public List<Lawyer> getAll() {
        return service.getAllLawyers();
    }

    @PostMapping
    public Lawyer add(@RequestBody Lawyer lawyer) {
        return service.addLawyer(lawyer);
    }
}