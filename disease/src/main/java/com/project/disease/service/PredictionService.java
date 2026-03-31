package com.project.disease.service;

import org.springframework.stereotype.Service;

@Service
public class PredictionService {

    public String predictDisease(String symptoms){

        symptoms = symptoms.toLowerCase();

        if(symptoms.contains("rapid weight loss") && symptoms.contains("persistent fever")){
            return "AIDS";
        }

        if(symptoms.contains("frequent urination") && symptoms.contains("increased thirst")){
            return "Diabetes";
        }

        if(symptoms.contains("headaches") && symptoms.contains("dizziness")){
            return "Hypertension";
        }

        if(symptoms.contains("persistent cough") && symptoms.contains("weight loss")){
            return "Tuberculosis";
        }

        if(symptoms.contains("fever with chills") && symptoms.contains("sweating")){
            return "Malaria";
        }

        if(symptoms.contains("high fever") && symptoms.contains("severe body pain")){
            return "Dengue";
        }

        if(symptoms.contains("shortness of breath") && symptoms.contains("wheezing")){
            return "Asthma";
        }

        if(symptoms.contains("fever") && symptoms.contains("cough")){
            return "COVID-19 / Flu";
        }

        if(symptoms.contains("yellow eyes") && symptoms.contains("dark urine")){
            return "Jaundice";
        }

        return "Disease not identified. Please consult a doctor.";
    }

}