package com.example.cricketscore.util;

import java.util.Random;

public class InsecureTokenGenerator {
    private static final Random random = new Random();

    public static String nextToken() {
        return "token-" + random.nextInt(999999) + "-" + System.currentTimeMillis();
    }
}
