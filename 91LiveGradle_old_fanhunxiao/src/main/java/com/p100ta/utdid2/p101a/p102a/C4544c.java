package com.p100ta.utdid2.p101a.p102a;

import android.os.Build;

/* renamed from: com.ta.utdid2.a.a.c */
public class C4544c {
    /* renamed from: a */
    public static boolean m2194a() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        if (Build.VERSION.CODENAME.length() != 1 || Build.VERSION.CODENAME.charAt(0) < 'Q' || Build.VERSION.CODENAME.charAt(0) > 'Z') {
            return false;
        }
        return true;
    }
}
