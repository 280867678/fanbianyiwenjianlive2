package com.p122ta.utdid2.p123a.p124a;

import android.os.Build;

/* renamed from: com.ta.utdid2.a.a.c */
/* loaded from: classes12.dex */
public class C8422c {
    /* renamed from: a */
    public static boolean m1294a() {
        if (Build.VERSION.SDK_INT < 29) {
            return Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'Q' && Build.VERSION.CODENAME.charAt(0) <= 'Z';
        }
        return true;
    }
}
