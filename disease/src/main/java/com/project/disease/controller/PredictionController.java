package com.project.disease.controller;

import com.project.disease.service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class PredictionController {

    @Autowired
    private PredictionService service;

    @GetMapping("/predict")
    public String predict(@RequestParam String symptoms){

        return service.predictDisease(symptoms);

    }

}