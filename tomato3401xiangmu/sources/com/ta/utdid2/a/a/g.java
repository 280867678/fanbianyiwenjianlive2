package com.ta.utdid2.a.a;

import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class g {

    /* renamed from: a */
    private static final Pattern f666a = Pattern.compile("([\t\r\n])+");

    /* renamed from: a */
    public static boolean m2a(String str) {
        return str == null || str.length() <= 0;
    }

    public static int a(String str) {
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
