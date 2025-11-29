package com.alipay.sdk.app;

import com.alipay.sdk.util.C1047i;

/* renamed from: com.alipay.sdk.app.j */
/* loaded from: classes.dex */
public class C0992j {

    /* renamed from: a */
    private static boolean f310a;

    /* renamed from: b */
    private static String f311b;

    /* renamed from: a */
    public static void m2388a(String str) {
        f311b = str;
    }

    /* renamed from: a */
    public static String m2390a() {
        return f311b;
    }

    /* renamed from: b */
    public static boolean m2386b() {
        return f310a;
    }

    /* renamed from: a */
    public static void m2387a(boolean z) {
        f310a = z;
    }

    /* renamed from: c */
    public static String m2385c() {
        EnumC0993k b = EnumC0993k.m2378b(EnumC0993k.CANCELED.m2382a());
        return m2389a(b.m2382a(), b.m2379b(), "");
    }

    /* renamed from: d */
    public static String m2384d() {
        EnumC0993k b = EnumC0993k.m2378b(EnumC0993k.DOUBLE_REQUEST.m2382a());
        return m2389a(b.m2382a(), b.m2379b(), "");
    }

    /* renamed from: e */
    public static String m2383e() {
        EnumC0993k b = EnumC0993k.m2378b(EnumC0993k.PARAMS_ERROR.m2382a());
        return m2389a(b.m2382a(), b.m2379b(), "");
    }

    /* renamed from: a */
    public static String m2389a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + C1047i.f651d;
    }
}
