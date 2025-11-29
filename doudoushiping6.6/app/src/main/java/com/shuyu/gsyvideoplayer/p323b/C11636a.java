package com.shuyu.gsyvideoplayer.p323b;

/* renamed from: com.shuyu.gsyvideoplayer.b.a */
/* loaded from: classes4.dex */
public class C11636a {

    /* renamed from: a */
    public static final int f39743a = -1;

    /* renamed from: b */
    public static final int f39744b = 0;

    /* renamed from: c */
    public static final int f39745c = 1;

    /* renamed from: d */
    private static int f39746d;

    /* renamed from: a */
    public static AbstractC11638c m33130a(int i) {
        int i2 = f39746d;
        if (i2 == -1) {
            return null;
        }
        if (i == 2 && i2 == 0) {
            return new C11637b();
        }
        return new C11640d();
    }

    /* renamed from: b */
    public static void m33129b(int i) {
        f39746d = i;
    }
}
