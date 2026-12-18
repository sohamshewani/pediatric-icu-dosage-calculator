package com.pediatricicudosagecalculator.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class DrugInteractionValidatorTest {
    @Test
    public void testValidate() {
        DrugInteractionValidator validator = new DrugInteractionValidator();
        assertDoesNotThrow(() -> validator.validate("Paracetamol"));
    }
}