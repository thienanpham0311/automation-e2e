package data;

import config.ConfigReader;

public class TestDataReader {

    public static String readDefaultUsername(String account) {

        String env =
                ConfigReader.getProperty("env");

        return ConfigReader.getProperty(
                env + "." + account + ".username"
        );
    }

    public static String readDefaultPassword(String account) {

        String env =
                ConfigReader.getProperty("env");

        return ConfigReader.getProperty(
                env + "." + account + ".password"
        );
    }
}