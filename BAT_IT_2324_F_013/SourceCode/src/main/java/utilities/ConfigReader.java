package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (FileInputStream file = new FileInputStream("src/main/resources/config.properties")) {
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties file. Check path: src/main/resources/config.properties", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getBrowser() {
        return properties.getProperty("browser", "chrome").trim();
    }

    public static String getBaseUrl() {
        return properties.getProperty("baseUrl").trim();
    }

    public static int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout", "10").trim());
    }

    public static String getUsername() {
        return properties.getProperty("username").trim();
    }

    public static String getPassword() {
        return properties.getProperty("password").trim();
    }
}