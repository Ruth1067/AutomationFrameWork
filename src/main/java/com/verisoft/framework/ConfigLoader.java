package com.verisoft.framework;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * ConfigLoader - Utility class to load configuration from properties file
 * Fully generic and reusable.
 */
public class ConfigLoader {

    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config.properties"; // placed in resources folder

    // Static block - loads properties once when class is loaded
    static {
        try (InputStream input = ConfigLoader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException("Configuration file '" + CONFIG_FILE + "' not found in resources folder.");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file '" + CONFIG_FILE + "'", e);
        }
    }

    /**
     * Get value of a property by key
     * @param key property name
     * @return property value as String
     */
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in " + CONFIG_FILE);
        }
        return value;
    }

    // Optional: convenience method for integer properties
    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
