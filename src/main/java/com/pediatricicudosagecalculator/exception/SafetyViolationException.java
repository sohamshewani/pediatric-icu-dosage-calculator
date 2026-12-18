package com.pediatricicudosagecalculator.exception;

public class SafetyViolationException extends RuntimeException {
    public SafetyViolationException(String message) {
        super(message);
    }
}