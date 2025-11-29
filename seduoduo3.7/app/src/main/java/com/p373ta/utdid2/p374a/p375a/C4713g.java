package com.p373ta.utdid2.p374a.p375a;

import java.util.regex.Pattern;

/* renamed from: com.ta.utdid2.a.a.g */
/* loaded from: classes2.dex */
public class C4713g {

    /* renamed from: a */
    public static final Pattern f33094a = Pattern.compile("([\t\r\n])+");

    /* renamed from: a */
    public static boolean m8301a(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: a */
    public static int m8302a(String str) {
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
