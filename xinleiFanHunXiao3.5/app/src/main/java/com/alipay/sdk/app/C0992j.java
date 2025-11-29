package com.alipay.sdk.app;

import com.alipay.sdk.util.C1047i;

/* renamed from: com.alipay.sdk.app.j */
/* loaded from: classes.dex */
public class C0992j {

    /* renamed from: a */
    private static boolean f310a = false;

    /* renamed from: b */
    private static String f311b;

    /* renamed from: a */
    public static void m2261a(String str) {
        f311b = str;
    }

    /* renamed from: a */
    public static String m2263a() {
        return f311b;
    }

    /* renamed from: b */
    public static boolean m2259b() {
        return f310a;
    }

    /* renamed from: a */
    public static void m2260a(boolean z) {
        f310a = z;
    }

    /* renamed from: c */
    public static String m2258c() {
        EnumC0993k b = EnumC0993k.m2251b(EnumC0993k.CANCELED.m2255a());
        return m2262a(b.m2255a(), b.m2252b(), "");
    }

    /* renamed from: d */
    public static String m2257d() {
        EnumC0993k b = EnumC0993k.m2251b(EnumC0993k.DOUBLE_REQUEST.m2255a());
        return m2262a(b.m2255a(), b.m2252b(), "");
    }

    /* renamed from: e */
    public static String m2256e() {
        EnumC0993k b = EnumC0993k.m2251b(EnumC0993k.PARAMS_ERROR.m2255a());
        return m2262a(b.m2255a(), b.m2252b(), "");
    }

    /* renamed from: a */
    public static String m2262a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + C1047i.f651d;
    }
}
