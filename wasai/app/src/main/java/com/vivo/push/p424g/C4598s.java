package com.vivo.push.p424g;

import android.content.Context;

/* compiled from: LogUtil.java */
/* renamed from: com.vivo.push.g.s */
/* loaded from: classes2.dex */
public final class C4598s {

    /* renamed from: a */
    public static final LogProxy f19261a = new LogController();

    /* renamed from: b */
    private static boolean f19262b;

    /* renamed from: c */
    private static boolean f19263c;

    static {
        m5128b();
    }

    /* renamed from: b */
    private static void m5128b() {
        f19262b = C4596ad.m5209b("persist.sys.log.ctrl", "no").equals("yes");
    }

    /* renamed from: a */
    public static boolean m5135a() {
        return f19262b;
    }

    /* renamed from: a */
    public static void m5129a(boolean z) {
        m5128b();
        f19263c = z;
    }

    /* renamed from: a */
    public static int m5133a(String str, String str2) {
        return f19261a.mo5146a(str, str2);
    }

    /* renamed from: a */
    public static int m5131a(String str, Throwable th) {
        return f19261a.mo5144a(str, th);
    }

    /* renamed from: a */
    public static int m5132a(String str, String str2, Throwable th) {
        return f19261a.mo5145a(str, str2, th);
    }

    /* renamed from: b */
    public static int m5126b(String str, String str2) {
        return f19261a.mo5141b(str, str2);
    }

    /* renamed from: c */
    public static int m5123c(String str, String str2) {
        return f19261a.mo5138c(str, str2);
    }

    /* renamed from: d */
    public static int m5122d(String str, String str2) {
        return f19261a.mo5137d(str, str2);
    }

    /* renamed from: b */
    public static int m5125b(String str, String str2, Throwable th) {
        return f19261a.mo5140b(str, str2, th);
    }

    /* renamed from: e */
    public static int m5121e(String str, String str2) {
        return f19261a.mo5136e(str, str2);
    }

    /* renamed from: a */
    public static String m5130a(Throwable th) {
        return f19261a.mo5143a(th);
    }

    /* renamed from: a */
    public static void m5134a(Context context, String str) {
        f19261a.mo5147a(context, str);
    }

    /* renamed from: b */
    public static void m5127b(Context context, String str) {
        f19261a.mo5142b(context, str);
    }

    /* renamed from: c */
    public static void m5124c(Context context, String str) {
        f19261a.mo5139c(context, str);
    }
}
