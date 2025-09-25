package com.demoblaze.utils;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestPriorityManager {
	private static Properties priorities = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream("src/main/java/test-priorities.properties");
            priorities.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getPriority(String testCaseId) {
        return priorities.getProperty(testCaseId, "LOW");
    }

}
