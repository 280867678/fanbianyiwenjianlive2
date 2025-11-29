package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public final class Ascii {
    /* renamed from: a */
    public static int m19143a(char c) {
        return (char) ((c | ' ') - 97);
    }

    /* renamed from: a */
    public static String m19140a(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m19137c(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m19137c(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: b */
    public static String m19138b(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m19139b(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m19139b(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: b */
    public static boolean m19139b(char c) {
        return c >= 'a' && c <= 'z';
    }

    /* renamed from: c */
    public static boolean m19137c(char c) {
        return c >= 'A' && c <= 'Z';
    }

    /* renamed from: d */
    public static char m19136d(char c) {
        return m19139b(c) ? (char) (c ^ ' ') : c;
    }

    /* renamed from: a */
    public static String m19142a(CharSequence charSequence, int i, String str) {
        Preconditions.m19035a(charSequence);
        int length = i - str.length();
        Preconditions.m19028a(length >= 0, "maxLength (%s) must be >= length of the truncation indicator (%s)", i, str.length());
        int length2 = charSequence.length();
        String str2 = charSequence;
        if (length2 <= i) {
            String charSequence2 = charSequence.toString();
            int length3 = charSequence2.length();
            str2 = charSequence2;
            if (length3 <= i) {
                return charSequence2;
            }
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append((CharSequence) str2, 0, length);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m19141a(CharSequence charSequence, CharSequence charSequence2) {
        int a;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char charAt = charSequence.charAt(i);
            char charAt2 = charSequence2.charAt(i);
            if (charAt != charAt2 && ((a = m19143a(charAt)) >= 26 || a != m19143a(charAt2))) {
                return false;
            }
        }
        return true;
    }
}
