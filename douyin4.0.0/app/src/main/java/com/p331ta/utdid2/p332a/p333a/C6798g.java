package com.p331ta.utdid2.p332a.p333a;

import java.util.regex.Pattern;

/* renamed from: com.ta.utdid2.a.a.g */
/* loaded from: classes2.dex */
public class C6798g {

    /* renamed from: a */
    private static final Pattern f34350a = Pattern.compile("([\t\r\n])+");

    /* renamed from: a */
    public static boolean m4857a(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: a */
    public static int m4858a(String str) {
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
