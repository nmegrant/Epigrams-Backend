package com.github.nmegrant.epigrams;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EpigramController {
    private static final Logger logger = LoggerFactory.getLogger(EpigramController.class);

    @Autowired
    private EpigramService epigramService;

    @GetMapping("/")
    public String home() {
        return "Welcome to the Epigram API!";
    }

    @GetMapping("/epigram")
    public Epigram epigram() {
        return epigramService.epigram();
    }

    @GetMapping("/epigrams")
    public List<Epigram> epigrams() {
        return epigramService.epigrams();
    }

    @PostMapping("/addEpigram")
    public String addEpigram(@RequestBody String epigram) {
        try {
            epigramService.addEpigram(epigram);
            return "Epigram added successfully!";
        } catch (Exception e) {
            logger.error("Failed to add epigram; returning generic error message", e);
            return "Failed to add Epigram";
        }
    }
}
