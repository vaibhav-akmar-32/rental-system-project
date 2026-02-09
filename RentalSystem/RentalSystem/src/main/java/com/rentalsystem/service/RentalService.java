package com.rentalsystem.service;



import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalsystem.entity.Equipement;
import com.rentalsystem.entity.Rental;
import com.rentalsystem.repository.EquipmentRepository;
import com.rentalsystem.repository.RentalRepository;

@Service
public class RentalService {

    @Autowired
    private RentalRepository rentalRepository;

    @Autowired
    private EquipmentRepository equipementRepository;

    public Rental rentEquipement(Long equipmentId, String customerName) throws Exception {

        Equipement equipement = equipementRepository.findById(equipmentId)
                .orElseThrow(() -> new Exception("Equipment not found"));

        Rental rental = new Rental();
        rental.setEquipment(equipement);
        rental.setCustomerName(customerName);
        rental.setRentDate(LocalDate.now());
        rental.setStatus("RENTED");
        rental.setReturnDate(LocalDate.of(2026, 2, 10));

        return rentalRepository.save(rental);
    }
}
