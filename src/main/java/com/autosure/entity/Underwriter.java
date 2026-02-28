package com.autosure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "underwriter")
public class Underwriter {

    // @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    // private Long underwriterId;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "underwriter_seq")
    @SequenceGenerator(
            name = "underwriter_seq",
            sequenceName = "underwriter_sequence",
            initialValue = 100000,
            allocationSize = 1
    )
    private Long underwriterId;

    private String name;

    private LocalDate dob;

    private LocalDate dateOfJoining;

    private String password;

    public Underwriter() {}

    public Underwriter(String name, LocalDate dob, LocalDate dateOfJoining, String password) {
        this.name = name;
        this.dob = dob;
        this.dateOfJoining = dateOfJoining;
        this.password = password;
    }

    public Long getUnderwriterId() {
        return underwriterId;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnderwriterId(Long underwriterId) {
        this.underwriterId = underwriterId;
    }
    
    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}