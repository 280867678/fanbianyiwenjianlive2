package com.alipay.sdk.app;

import com.alipay.sdk.util.C1493g;

/* renamed from: com.alipay.sdk.app.b */
/* loaded from: classes.dex */
public class C1443b {

    /* renamed from: a */
    private static boolean f9770a;

    /* renamed from: b */
    private static String f9771b;

    /* renamed from: a */
    public static void m28901a(String str) {
        f9771b = str;
    }

    /* renamed from: a */
    public static String m28903a() {
        return f9771b;
    }

    /* renamed from: b */
    public static boolean m28899b() {
        return f9770a;
    }

    /* renamed from: a */
    public static void m28900a(boolean z) {
        f9770a = z;
    }

    /* renamed from: c */
    public static String m28898c() {
        EnumC1444c b = EnumC1444c.m28891b(EnumC1444c.CANCELED.m28895a());
        return m28902a(b.m28895a(), b.m28892b(), "");
    }

    /* renamed from: d */
    public static String m28897d() {
        EnumC1444c b = EnumC1444c.m28891b(EnumC1444c.DOUBLE_REQUEST.m28895a());
        return m28902a(b.m28895a(), b.m28892b(), "");
    }

    /* renamed from: e */
    public static String m28896e() {
        EnumC1444c b = EnumC1444c.m28891b(EnumC1444c.PARAMS_ERROR.m28895a());
        return m28902a(b.m28895a(), b.m28892b(), "");
    }

    /* renamed from: a */
    public static String m28902a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + C1493g.f10008d;
    }
}
