package com.github.nmegrant.epigrams;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpigramRepository extends CrudRepository<Epigram, Integer> { }
