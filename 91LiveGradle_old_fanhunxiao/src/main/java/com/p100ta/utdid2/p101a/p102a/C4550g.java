package com.p100ta.utdid2.p101a.p102a;

import java.util.regex.Pattern;

/* renamed from: com.ta.utdid2.a.a.g */
public class C4550g {

    /* renamed from: a */
    private static final Pattern f2022a = Pattern.compile("([\t\r\n])+");

    /* renamed from: a */
    public static boolean m2205a(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: a */
    public static int m2204a(String str) {
        char[] charArray;
        if (str.length() <= 0) {
            return 0;
        }
        int i = 0;
        for (char c : str.toCharArray()) {
            i = (i * 31) + c;
        }
        return i;
    }
}
