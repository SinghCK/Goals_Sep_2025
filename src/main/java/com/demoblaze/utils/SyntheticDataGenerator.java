package com.demoblaze.utils;

import java.util.Random;

public class SyntheticDataGenerator {
    private static final String ALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String NUMERIC = "0123456789";
    private static final Random random = new Random();

    // Generate random name
    public static String randomName(int length) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < length; i++) {
            sb.append(ALPHA.charAt(random.nextInt(ALPHA.length())));
        }
        return sb.toString();
    }
    
 // Generate random numeric string of given length
    public static String randomNumber(int length) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < length; i++) {
            sb.append(NUMERIC.charAt(random.nextInt(NUMERIC.length())));
        }
        return sb.toString();
    }

    
    public static String randomUsername() {
        return "user_" + randomNumber(6);
    }

    public static String randomPassword() {
        return "Pass@" + randomNumber(4);
    }

    // Generate random email
    public static String randomEmail() {
        return randomName(6) + "@mail.com";
    }

    // Generate random phone number
    public static String randomPhone() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < 10; i++) {
            sb.append(NUMERIC.charAt(random.nextInt(NUMERIC.length())));
        }
        return sb.toString();
    }

    // Generate random city
    public static String randomCity() {
        String[] cities = {"New York", "London", "Paris", "Tokyo", "Delhi", "Mumbai"};
        return cities[random.nextInt(cities.length)];
    }

    // Generate random country
    public static String randomCountry() {
        String[] countries = {"USA", "UK", "France", "Japan", "India"};
        return countries[random.nextInt(countries.length)];
    }

    // Generate random text message
    public static String randomMessage(int length) {
        StringBuilder sb = new StringBuilder();
        String chars = ALPHA + " " + NUMERIC;
        for(int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
