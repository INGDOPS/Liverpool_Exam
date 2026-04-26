package com.liverpool.liverpool.utils;

public final class ConfigReader {
    private ConfigReader() {}

    public static String get(String key, String defaultValue) {
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isBlank()) return sysValue;
        String envValue = System.getenv(key.toUpperCase());
        if (envValue != null && !envValue.isBlank()) return envValue;
        return defaultValue;
    }
}
