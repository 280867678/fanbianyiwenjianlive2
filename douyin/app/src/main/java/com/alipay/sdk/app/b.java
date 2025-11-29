package com.alipay.sdk.app;

import com.alipay.sdk.util.g;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f3153a;

    /* renamed from: b  reason: collision with root package name */
    private static String f3154b;

    public static void a(String str) {
        f3154b = str;
    }

    public static boolean b() {
        return f3153a;
    }

    public static String c() {
        c b2 = c.b(c.CANCELED.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String d() {
        c b2 = c.b(c.DOUBLE_REQUEST.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String e() {
        c b2 = c.b(c.PARAMS_ERROR.a());
        return a(b2.a(), b2.b(), "");
    }

    public static String a() {
        return f3154b;
    }

    public static void a(boolean z) {
        f3153a = z;
    }

    public static String a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + g.f3195d;
    }
}
