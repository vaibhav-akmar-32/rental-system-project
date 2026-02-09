package com.rentalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rentalsystem.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental,Long> {

}
