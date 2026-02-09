package com.rentalsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rentalsystem.entity.Rental;
import com.rentalsystem.service.RentalService;

@RestController
@RequestMapping("/api/rentals")
@CrossOrigin("*")
public class RentalController {

    @Autowired
    private RentalService service;

    @PostMapping("/rent/{id}")
    public Rental rent(
            @PathVariable Long id,
            @RequestParam String customerName
    ) throws Exception {
        return service.rentEquipement(id, customerName);
    }
}


