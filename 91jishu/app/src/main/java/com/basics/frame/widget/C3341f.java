package com.basics.frame.widget;

/* renamed from: com.basics.frame.widget.f */
/* loaded from: classes.dex */
public class C3341f {

    /* renamed from: a */
    private static long f13644a;

    /* renamed from: a */
    public static boolean m14558a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f13644a < 500) {
            return false;
        }
        f13644a = currentTimeMillis;
        return true;
    }
}
