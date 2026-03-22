package com.github.nmegrant.epigrams;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Epigram {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String epigram;

    // JPA requires a default constructor with no arguments because of ??? JPA magic?
    public Epigram() {}

    public Epigram(Integer id, String epigram)
    {
        this.id = id;
        this.epigram = epigram;
    }
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getEpigram() { return epigram; }
    public void setEpigram(String epigram)
    {
        this.epigram = epigram;
    }
}
