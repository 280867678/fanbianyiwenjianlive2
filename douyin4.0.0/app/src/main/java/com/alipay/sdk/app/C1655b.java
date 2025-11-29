package com.alipay.sdk.app;

import com.alipay.sdk.util.C1705g;

/* renamed from: com.alipay.sdk.app.b */
/* loaded from: classes.dex */
public class C1655b {

    /* renamed from: a */
    private static boolean f11300a;

    /* renamed from: b */
    private static String f11301b;

    /* renamed from: a */
    public static void m32745a(String str) {
        f11301b = str;
    }

    /* renamed from: a */
    public static String m32747a() {
        return f11301b;
    }

    /* renamed from: b */
    public static boolean m32743b() {
        return f11300a;
    }

    /* renamed from: a */
    public static void m32744a(boolean z) {
        f11300a = z;
    }

    /* renamed from: c */
    public static String m32742c() {
        EnumC1656c b = EnumC1656c.m32735b(EnumC1656c.CANCELED.m32739a());
        return m32746a(b.m32739a(), b.m32736b(), "");
    }

    /* renamed from: d */
    public static String m32741d() {
        EnumC1656c b = EnumC1656c.m32735b(EnumC1656c.DOUBLE_REQUEST.m32739a());
        return m32746a(b.m32739a(), b.m32736b(), "");
    }

    /* renamed from: e */
    public static String m32740e() {
        EnumC1656c b = EnumC1656c.m32735b(EnumC1656c.PARAMS_ERROR.m32739a());
        return m32746a(b.m32739a(), b.m32736b(), "");
    }

    /* renamed from: a */
    public static String m32746a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + C1705g.f11538d;
    }
}
