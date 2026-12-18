package com.pediatricicudosagecalculator.config;

import java.util.HashMap;
import java.util.Map;

public class Config {
    private Map<String, String> configMap;

    public Config() {
        this.configMap = new HashMap<>();
    }

    public void loadConfig(String filePath) {
        // Load configuration from JSON or properties file
        // For simplicity, using a static map
        this.configMap.put("drugDataFilePath", "src/main/resources/drugData.json");
    }

    public String getDrugDataFilePath() {
        return configMap.get("drugDataFilePath");
    }
}