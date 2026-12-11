package utils;

import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties P = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            P.load(in);
        } catch (Exception e) {
            throw new RuntimeException("config.properties tapılmadı", e);
        }
    }

    public static String get(String key) {
        return P.getProperty(key);
    }
}