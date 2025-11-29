package com.p339ta.utdid2.p340a.p341a;

import java.util.regex.Pattern;

/* renamed from: com.ta.utdid2.a.a.g */
/* loaded from: classes5.dex */
public class C12087g {

    /* renamed from: a */
    private static final Pattern f41010a = Pattern.compile("([\t\r\n])+");

    /* renamed from: a */
    public static boolean m31453a(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: a */
    public static int m31454a(String str) {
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
