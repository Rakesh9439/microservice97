package com.flight_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "airlines")
public class Airlines {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "airlines_name", unique = true, nullable = false, length = 155)
    private String name;       // e.g., Air India

    @Column(name = "airlines_code", nullable = false, length = 10, unique = true)
    private String code;       // e.g., AI (IATA) or AIC (ICAO)



    @Column(name = "headquarter", nullable = false, length = 50)
    private String headquarters; // HQ city, e.g., New Delhi


    @Column(name = "phone_number", unique = true, length = 50)
    private String contactNumber; // e.g., +91-11-25672222

    @Column(name = "email", unique = true, length = 255)
    private String email;      // e.g., info@airindia.com

    @Column(name = "logo_url", length = 255)
    private String logoUrl;    // URL of airline's logo image


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(String headquarters) {
        this.headquarters = headquarters;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }
}
