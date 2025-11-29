package com.alipay.sdk.app;

import com.alipay.sdk.util.C2794j;

/* renamed from: com.alipay.sdk.app.j */
/* loaded from: classes2.dex */
public class C2743j {

    /* renamed from: a */
    private static boolean f5546a;

    /* renamed from: b */
    private static String f5547b;

    /* renamed from: a */
    public static void m66790a(String str) {
        f5547b = str;
    }

    /* renamed from: a */
    public static String m66792a() {
        return f5547b;
    }

    /* renamed from: b */
    public static boolean m66788b() {
        return f5546a;
    }

    /* renamed from: a */
    public static void m66789a(boolean z) {
        f5546a = z;
    }

    /* renamed from: c */
    public static String m66787c() {
        EnumC2744k b = EnumC2744k.m66780b(EnumC2744k.CANCELED.m66784a());
        return m66791a(b.m66784a(), b.m66781b(), "");
    }

    /* renamed from: d */
    public static String m66786d() {
        EnumC2744k b = EnumC2744k.m66780b(EnumC2744k.DOUBLE_REQUEST.m66784a());
        return m66791a(b.m66784a(), b.m66781b(), "");
    }

    /* renamed from: e */
    public static String m66785e() {
        EnumC2744k b = EnumC2744k.m66780b(EnumC2744k.PARAMS_ERROR.m66784a());
        return m66791a(b.m66784a(), b.m66781b(), "");
    }

    /* renamed from: a */
    public static String m66791a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + C2794j.f5766d;
    }
}
