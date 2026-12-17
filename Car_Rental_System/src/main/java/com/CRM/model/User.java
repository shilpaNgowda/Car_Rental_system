package com.CRM.model;

import jakarta.persistence.Entity;

import java.util.List;

import com.CRM.enums.Role;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String firstName;
	    private String lastName;

	    @Column(unique = true, nullable = false)
	    private String email;

	    private String password;

	    @Enumerated(EnumType.STRING)
	    private Role role;

	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)

	    private List<Booking> bookings;
}

