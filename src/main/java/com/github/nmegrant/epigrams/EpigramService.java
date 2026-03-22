package com.github.nmegrant.epigrams;

public interface EpigramService {
    Iterable<Epigram> epigrams();

    Epigram epigram();

    void addEpigram(String epigram);
}
