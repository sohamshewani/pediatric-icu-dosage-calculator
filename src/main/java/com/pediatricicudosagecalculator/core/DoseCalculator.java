package com.pediatricicudosagecalculator.core;

import java.util.Map;

public class DoseCalculator {
    private PatientData patientData;
    private DrugInteractionValidator drugInteractionValidator;
    private Map<String, Double> drugDosageMap;

    public DoseCalculator(PatientData patientData, DrugInteractionValidator drugInteractionValidator) {
        this.patientData = patientData;
        this.drugInteractionValidator = drugInteractionValidator;
        this.drugDosageMap = new HashMap<>();
    }

    public double calculateDose(String drugName, double weight) {
        if (patientData == null || drugInteractionValidator == null) {
            throw new IllegalStateException("Patient data or drug interaction validator not initialized");
        }
        if (drugDosageMap.containsKey(drugName)) {
            return drugDosageMap.get(drugName);
        }
        // Simulate dose calculation logic
        double dose = weight * 0.01; // Hypothetical calculation
        drugDosageMap.put(drugName, dose);
        return dose;
    }

    public void validateDrugInteraction(String drugName) {
        if (drugInteractionValidator != null) {
            drugInteractionValidator.validate(drugName);
        }
    }
}