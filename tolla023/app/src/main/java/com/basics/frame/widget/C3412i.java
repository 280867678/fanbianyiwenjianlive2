package com.basics.frame.widget;

/* renamed from: com.basics.frame.widget.i */
/* loaded from: classes.dex */
public class C3412i {

    /* renamed from: a */
    private static long f13809a;

    /* renamed from: a */
    public static boolean m15482a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f13809a < 500) {
            return false;
        }
        f13809a = currentTimeMillis;
        return true;
    }
}
