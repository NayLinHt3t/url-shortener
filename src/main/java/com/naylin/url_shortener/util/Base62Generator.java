package com.naylin.url_shortener.util;

import java.util.Random;

public class Base62Generator {
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int LENGTH = 6;
    public static String generate(){
        Random random = new Random();
        StringBuilder sb = new StringBuilder(LENGTH);
        for(int i=0;i<LENGTH;i++){
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }
}
