package com.demoblaze.utils;

import java.util.Properties;

public class Config {
    private static final Properties props = new Properties();
    static {
        props.setProperty("base.url", "https://www.demoblaze.com/"); 
    }
    public static String get(String key) {
        return props.getProperty(key);
    }
}
