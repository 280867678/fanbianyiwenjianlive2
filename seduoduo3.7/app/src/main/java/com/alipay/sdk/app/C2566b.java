package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.b */
/* loaded from: classes.dex */
public class C2566b {

    /* renamed from: a */
    public static boolean f8816a;

    /* renamed from: b */
    public static String f8817b;

    /* renamed from: a */
    public static void m35676a(String str) {
        f8817b = str;
    }

    /* renamed from: b */
    public static boolean m35674b() {
        return f8816a;
    }

    /* renamed from: c */
    public static String m35673c() {
        EnumC2567c a = EnumC2567c.m35670a(EnumC2567c.CANCELED.m35669c());
        return m35677a(a.m35669c(), a.m35668d(), "");
    }

    /* renamed from: d */
    public static String m35672d() {
        EnumC2567c a = EnumC2567c.m35670a(EnumC2567c.DOUBLE_REQUEST.m35669c());
        return m35677a(a.m35669c(), a.m35668d(), "");
    }

    /* renamed from: e */
    public static String m35671e() {
        EnumC2567c a = EnumC2567c.m35670a(EnumC2567c.PARAMS_ERROR.m35669c());
        return m35677a(a.m35669c(), a.m35668d(), "");
    }

    /* renamed from: a */
    public static String m35678a() {
        return f8817b;
    }

    /* renamed from: a */
    public static void m35675a(boolean z) {
        f8816a = z;
    }

    /* renamed from: a */
    public static String m35677a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + "}";
    }
}
