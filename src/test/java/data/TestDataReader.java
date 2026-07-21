package data;

import config.ConfigReader;

public class TestDataReader {

    public static String readDefaultUsername() {

        String env =
                ConfigReader.getProperty("env");

        return ConfigReader.getProperty(
                env + ".username"
        );
    }

    public static String readDefaultPassword() {

        String env =
                ConfigReader.getProperty("env");

        return ConfigReader.getProperty(
                env + ".password"
        );
    }
}