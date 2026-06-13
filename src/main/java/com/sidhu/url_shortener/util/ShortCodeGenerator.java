package com.sidhu.url_shortener.util;


public class ShortCodeGenerator {

    private static final String BASE62 =
            "Q7mZa2LxPw9YbRtUcVnKdH5EfGiSjXkMo1N3ApqrsTu4vW8yzBCDeFg6hJIlOn";

    private static final long SECRET_KEY = 987654321L;
    private static final long SECRET_MULTIPLIER = 2654435761L;

    public static String generate(long id) {

        long value = (id * SECRET_MULTIPLIER) ^ SECRET_KEY;

        StringBuilder code = new StringBuilder();

        while (value > 0) {
            code.append(BASE62.charAt((int) (value % 62)));
            value /= 62;
        }

        while (code.length() < 6) {
            code.append(BASE62.charAt(0));
        }

        return code.reverse().toString();
    }

}