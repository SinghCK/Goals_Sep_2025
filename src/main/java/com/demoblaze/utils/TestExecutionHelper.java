package com.demoblaze.utils;

import org.testng.SkipException;

public class TestExecutionHelper {
	/**
     * Checks test priority and skips the test if priority is lower than the required threshold
     * 
     * @param testCaseId The unique test case ID (like TC_DB_001)
     */
    public static void executeIfPriority(String testCaseId) {
        String priority = TestPriorityManager.getPriority(testCaseId);
        String executePriority = System.getProperty("executePriority", "HIGH");

        if (priority.compareTo(executePriority) < 0) {
            throw new SkipException("Skipping Test Case " + testCaseId + " | Priority: " + priority);
        }

        System.out.println("Executing Test Case: " + testCaseId + " | Priority: " + priority);
    }

}
