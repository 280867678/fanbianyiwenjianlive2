package com.basics.frame.widget;

/* renamed from: com.basics.frame.widget.f */
/* loaded from: classes.dex */
public class C3323f {

    /* renamed from: a */
    private static long f13638a;

    /* renamed from: a */
    public static boolean m15249a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f13638a < 500) {
            return false;
        }
        f13638a = currentTimeMillis;
        return true;
    }
}
