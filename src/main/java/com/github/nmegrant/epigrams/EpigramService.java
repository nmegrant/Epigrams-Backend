package com.github.nmegrant.epigrams;

import java.util.List;

public interface EpigramService {
    List<Epigram> epigrams();

    Epigram epigram();

    void addEpigram(String epigram);
}
