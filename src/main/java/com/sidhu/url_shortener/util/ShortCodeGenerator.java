package com.sidhu.url_shortener.util;


public class ShortCodeGenerator {

    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String generate(long id) {

        StringBuilder code = new StringBuilder();

        while (id > 0) {

            code.append(BASE62.charAt((int) (id % 62)));

            id /= 62;

        }

        return code.reverse().toString();
    }
}