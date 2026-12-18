package com.pediatricicudosagecalculator.core;

public class PatientData {
    private String name;
    private double weight;

    public PatientData(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }
}