package com.p122ta.utdid2.p123a.p124a;

import java.util.regex.Pattern;

/* renamed from: com.ta.utdid2.a.a.g */
/* loaded from: classes9.dex */
public class C8434g {

    /* renamed from: a */
    private static final Pattern f3271a = Pattern.compile("([\t\r\n])+");

    /* renamed from: a */
    public static boolean m1156a(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: a */
    public static int m1157a(String str) {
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
