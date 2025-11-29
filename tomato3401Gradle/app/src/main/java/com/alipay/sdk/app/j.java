package com.alipay.sdk.app;

/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f367a;

    /* renamed from: b  reason: collision with root package name */
    private static String f368b;

    public static void a(String str) {
        f368b = str;
    }

    public static String a() {
        return f368b;
    }

    public static boolean b() {
        return f367a;
    }

    public static void a(boolean z) {
        f367a = z;
    }

    public static String c() {
        k b2 = k.b(k.CANCELED.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String d() {
        k b2 = k.b(k.DOUBLE_REQUEST.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String e() {
        k b2 = k.b(k.PARAMS_ERROR.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + "}";
    }
}
