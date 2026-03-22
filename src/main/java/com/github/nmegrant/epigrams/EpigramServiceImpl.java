package com.github.nmegrant.epigrams;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class EpigramServiceImpl implements EpigramService {
    private final List<Epigram> epigrams = new ArrayList<>();
    private final Random randomGenerator;

    public EpigramServiceImpl() {
        epigrams.add(new Epigram(1, "Test saying 1"));
        epigrams.add(new Epigram(2, "Test saying 2"));
        epigrams.add(new Epigram(3, "Test saying 3"));

        randomGenerator = new Random();
    }

    @Override
    public List<Epigram> epigrams() {
        return epigrams;
    }

    @Override
    public Epigram epigram() {
        int index = randomGenerator.nextInt(epigrams.size());
        return epigrams.get(index);
    }

    @Override
    public void addEpigram(String epigram){
        epigrams.add(new Epigram(epigrams.size() + 1, epigram));
    }
}
