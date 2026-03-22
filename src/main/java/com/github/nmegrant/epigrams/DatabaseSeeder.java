package com.github.nmegrant.epigrams;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DatabaseSeeder {

    @Autowired
    private EpigramRepository repository;

    @Bean
    public void insertData() {
        repository.saveAll(Arrays.asList(
            new Epigram(null, "Strive not to be a success, but rather to be of value."),
            new Epigram(null, "Be the change that you wish to see in the world."),
            new Epigram(null, "Success is not final, failure is not fatal: it is the courage to continue that counts."),
            new Epigram(null, "Believe you can and you're halfway there.")
        ));
    }
}