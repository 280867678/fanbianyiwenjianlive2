package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.j */
public class C0942j {

    /* renamed from: a */
    private static boolean f947a;

    /* renamed from: b */
    private static String f948b;

    /* renamed from: a */
    public static void m1094a(String str) {
        f948b = str;
    }

    /* renamed from: a */
    public static String m1092a() {
        return f948b;
    }

    /* renamed from: b */
    public static boolean m1096b() {
        return f947a;
    }

    /* renamed from: a */
    public static void m1095a(boolean z) {
        f947a = z;
    }

    /* renamed from: c */
    public static String m1097c() {
        EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.CANCELED.mo12662a());
        return m1093a(b.mo12662a(), b.mo12665b(), "");
    }

    /* renamed from: d */
    public static String m1098d() {
        EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.DOUBLE_REQUEST.mo12662a());
        return m1093a(b.mo12662a(), b.mo12665b(), "");
    }

    /* renamed from: e */
    public static String m1099e() {
        EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.PARAMS_ERROR.mo12662a());
        return m1093a(b.mo12662a(), b.mo12665b(), "");
    }

    /* renamed from: a */
    public static String m1093a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + "}";
    }
}
