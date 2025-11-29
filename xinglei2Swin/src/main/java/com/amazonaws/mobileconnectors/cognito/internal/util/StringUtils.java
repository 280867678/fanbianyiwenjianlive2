package com.amazonaws.mobileconnectors.cognito.internal.util;

import java.nio.charset.Charset;

public final class StringUtils {
    private static final Charset UTF_8 = Charset.forName("UTF-8");

    public static long utf8ByteLength(String str) {
        return str == null ? 0 : (long) str.getBytes(UTF_8).length;
    }

    public static boolean isEmpty(String str) {
        if (str != null) {
            if (str.trim().isEmpty() == null) {
                return null;
            }
        }
        return true;
    }

    public static boolean equals(String str, String str2) {
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null ? true : null;
    }
}
