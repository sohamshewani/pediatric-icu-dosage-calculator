package com.pediatricicudosagecalculator.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DoseCalculatorTest {
    @Test
    public void testCalculateDose() {
        Config config = new Config();
        config.loadConfig("src/test/resources/config.json");
        DoseCalculator doseCalculator = new DoseCalculator(new PatientData("John Doe", 30.5), new DrugInteractionValidator());
        double dose = doseCalculator.calculateDose("Paracetamol", 30.5);
        assertEquals(4.575, dose, 0.01);
    }
}