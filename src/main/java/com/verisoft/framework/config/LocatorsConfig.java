package com.verisoft.framework.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

public class LocatorsConfig {

    private static Map<String, String> locators;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = LocatorsConfig.class.getClassLoader().getResourceAsStream("locators.json");
            locators = mapper.readValue(is, new TypeReference<Map<String, String>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to load locators.json", e);
        }
    }

    public static String getRaw(String key) {
        if (!locators.containsKey(key))
            throw new RuntimeException("Locator key not found: " + key);

        return locators.get(key);
    }
}
