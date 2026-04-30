package com.smartlegal.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.smartlegal.model.Lawyer;

@Service
public class LawyerService {

    private List<Lawyer> lawyers = new ArrayList<>();

    public LawyerService() {
        lawyers.add(new Lawyer(1, "Rahul Sharma", "Criminal", 5, "Delhi"));
    }

    public List<Lawyer> getAllLawyers() {
        return lawyers;
    }

    public Lawyer addLawyer(Lawyer lawyer) {
        lawyers.add(lawyer);
        return lawyer;
    }
}