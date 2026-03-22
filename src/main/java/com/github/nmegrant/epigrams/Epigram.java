package com.github.nmegrant.epigrams;

public class Epigram {
    private int id;
    private String epigram;

    public Epigram(int id, String epigram)
    {
        this.id = id;
        this.epigram = epigram;
    }
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEpigram() { return epigram; }
    public void setEpigram(String epigram)
    {
        this.epigram = epigram;
    }
}
