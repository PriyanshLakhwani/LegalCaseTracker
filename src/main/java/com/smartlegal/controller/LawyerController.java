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
    public List<Lawyer> getAll(
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer minExperience) {

        return service.getAllLawyers().stream()

                .filter(l -> specialization == null ||
                        (l.getSpecialization() != null &&
                         l.getSpecialization().equalsIgnoreCase(specialization)))

                .filter(l -> location == null ||
                        (l.getLocation() != null &&
                         l.getLocation().equalsIgnoreCase(location)))

                .filter(l -> minExperience == null ||
                        l.getExperience() >= minExperience)

                .filter(Lawyer::isVerified)

                .toList();
    }

    @PostMapping
    public Lawyer add(@RequestBody Lawyer lawyer) {
        return service.addLawyer(lawyer);
    }
}