package com.example.helpers;

import io.github.cdimascio.dotenv.Dotenv;

public class Env {
    private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    public static String get(String key, String defaultValue) {
        String val = dotenv.get(key);
        return val != null ? val : defaultValue;
    }

    public static String get(String key) {
        return dotenv.get(key);
    }
}
