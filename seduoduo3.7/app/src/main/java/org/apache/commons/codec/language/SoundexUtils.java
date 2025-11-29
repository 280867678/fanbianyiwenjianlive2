package org.apache.commons.codec.language;

import java.util.Locale;

/* loaded from: classes3.dex */
public final class SoundexUtils {
    /* renamed from: a */
    public static String m2288a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.isLetter(str.charAt(i2))) {
                i++;
                cArr[i] = str.charAt(i2);
            }
        }
        if (i == length) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        return new String(cArr, 0, i).toUpperCase(Locale.ENGLISH);
    }
}
