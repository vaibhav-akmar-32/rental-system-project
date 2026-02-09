package com.rentalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rentalsystem.entity.Equipement;
import com.rentalsystem.service.EquipmentService;

@RestController
@CrossOrigin("*")
@RequestMapping("api/equipment")
public class EquipmentController {
@Autowired
EquipmentService equipmentservice;
@GetMapping
public List<Equipement> getAll(){
	return equipmentservice.getAll();
}
@PostMapping
public Equipement createEquipment(@RequestBody Equipement equipment)
{
	return equipmentservice.save(equipment);
}

}
