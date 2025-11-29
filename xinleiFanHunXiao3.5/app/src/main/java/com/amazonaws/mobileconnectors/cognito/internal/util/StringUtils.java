package com.amazonaws.mobileconnectors.cognito.internal.util;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class StringUtils {
    private static final Charset UTF_8 = Charset.forName("UTF-8");

    public static long utf8ByteLength(String str) {
        if (str == null) {
            return 0L;
        }
        return str.getBytes(UTF_8).length;
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean equals(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
