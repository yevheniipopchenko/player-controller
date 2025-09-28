package com.playercontroller.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Properties;

public final class ConfigurationManager {

    private static final Logger logger = LoggerFactory.getLogger(ConfigurationManager.class);
    private static final Properties properties = new Properties();

    static {
        loadProperties();
    }

    private ConfigurationManager() {
        throw new IllegalStateException("Utility class");
    }

    private static void loadProperties() {
        try (var inputStream = ConfigurationManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new RuntimeException("config.properties file not found in classpath");
            }
            properties.load(inputStream);
            logger.info("Configuration loaded successfully");
        } catch (IOException e) {
            logger.error("Failed to load configuration properties", e);
            throw new RuntimeException("Failed to load configuration properties", e);
        }
    }

    public static String getBaseUrl() {
        return getProperty("app.base.url");
    }

    public static int getThreadCount() {
        return Integer.parseInt(getProperty("test.thread.count"));
    }

    public static int getTimeoutSeconds() {
        return Integer.parseInt(getProperty("test.timeout.seconds"));
    }

    public static String getSupervisorLogin() {
        return getProperty("default.supervisor.login");
    }

    public static String getAdminLogin() {
        return getProperty("default.admin.login");
    }

    public static int getMinAge() {
        return Integer.parseInt(getProperty("test.user.age.min"));
    }

    public static int getMaxAge() {
        return Integer.parseInt(getProperty("test.user.age.max"));
    }

    private static String getProperty(String key) {
        var value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value;
    }

}