package com.CRM.model;



import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "cars")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long carId;

    @Column(nullable = false)
    private String make;

    @Column(nullable = false)
    private String model;
   
    @Column(name = "image_url")
    private String imageUrl; // New field for storing image URL or path

    @Column(nullable = false)
    private int year;

    @Column(name = "price_per_day", nullable = false)
    private double pricePerDay;

    @Column(nullable = false)
    private boolean availability;

    public boolean isAvailability() {
        return availability;
    
	}

    // You can add additional fields or methods if necessary
}
