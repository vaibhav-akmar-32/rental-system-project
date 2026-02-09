package com.rentalsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Rental {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
   @JoinColumn(name="equipmentid")
    private Equipement equipment;

    private String customerName;
    private LocalDate rentDate;
    private LocalDate returnDate;
    private String status;

   
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Equipement getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipement equipment) {
        this.equipment = equipment;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getRentDate() {
        return rentDate;
    }

    public void setRentDate(LocalDate rentDate) {
        this.rentDate = rentDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
