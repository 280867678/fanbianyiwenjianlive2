package com.zly.utils;

/* loaded from: classes3.dex */
public class CharUtil {
    private static boolean matches(char c) {
        if (!(c == ' ' || c == 133 || c == 5760)) {
            if (c == 8199) {
                return false;
            }
            if (!(c == 8287 || c == 12288 || c == 8232 || c == 8233)) {
                switch (c) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        return c >= 8192 && c <= 8202;
                }
            }
        }
        return true;
    }

    public static CharSequence trimFrom(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        while (length > 0 && matches(charSequence.charAt(length))) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }
}
