package com.rentalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rentalsystem.entity.Equipement;

public interface EquipmentRepository extends JpaRepository<Equipement,Long> {

}
