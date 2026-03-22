package com.github.nmegrant.epigrams;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class EpigramServiceImpl implements EpigramService {
    @Autowired
    private final EpigramRepository epigramRepository;
        private final Random randomGenerator;

    public EpigramServiceImpl(EpigramRepository epigramRepository) {
        this.epigramRepository = epigramRepository;
        randomGenerator = new Random();
    }

    // Read all operation - just used for testing
    @Override
    public Iterable<Epigram> epigrams() {
        return epigramRepository.findAll();
    }

    // get one epigram
    @Override
    public Epigram epigram() {
        long size = epigramRepository.count() + 1;
        int index = randomGenerator.nextInt(1, (int) size);
        return epigramRepository.findById(index).orElseThrow(); // throw an exception is nothing there
    }

    // add a new epigram
    @Override
    public void addEpigram(String epigram){
        epigramRepository.save(new Epigram(null, epigram));
    }
}
