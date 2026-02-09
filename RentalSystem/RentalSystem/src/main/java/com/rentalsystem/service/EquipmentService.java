package com.rentalsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.rentalsystem.entity.Equipement;
import com.rentalsystem.repository.EquipmentRepository;

@Service
public class EquipmentService {
@Autowired
EquipmentRepository equipmentrepository;
public List<Equipement> getAll(){
	return equipmentrepository.findAll();
}
public Equipement save(Equipement e) {
	return equipmentrepository.save(e);
}
public Equipement getbyid(Long id) {
	return equipmentrepository.findById(id).get();
	
}
}
