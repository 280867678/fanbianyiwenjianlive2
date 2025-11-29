package com.p401ta.utdid2.p402a.p403a;

import java.util.regex.Pattern;

/* renamed from: com.ta.utdid2.a.a.f */
/* loaded from: classes.dex */
public class C3826f {

    /* renamed from: a */
    private static final Pattern f17910a = Pattern.compile("([\t\r\n])+");

    public static boolean isEmpty(String str) {
        return str == null || str.length() <= 0;
    }

    public static int hashCode(String str) {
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
