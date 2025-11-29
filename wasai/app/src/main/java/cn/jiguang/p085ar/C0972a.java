package cn.jiguang.p085ar;

import cn.jiguang.api.JCoreManager;

/* renamed from: cn.jiguang.ar.a */
/* loaded from: classes.dex */
public class C0972a {
    /* renamed from: a */
    private static void m20681a(int i, boolean z, String str, String str2, Throwable th) {
        JCoreManager.onEvent(null, "JCommon", 18, str, null, Integer.valueOf(i), Boolean.valueOf(z), str2, th);
    }

    /* renamed from: a */
    public static void m20680a(String str, String str2) {
        m20681a(2, true, str, str2, null);
    }

    /* renamed from: a */
    public static void m20679a(String str, String str2, Throwable th) {
        m20681a(6, false, str, str2, th);
    }

    /* renamed from: b */
    public static void m20678b(String str, String str2) {
        m20681a(3, true, str, str2, null);
    }

    /* renamed from: c */
    public static void m20677c(String str, String str2) {
        m20681a(3, false, str, str2, null);
    }

    /* renamed from: d */
    public static void m20676d(String str, String str2) {
        m20681a(4, true, str, str2, null);
    }

    /* renamed from: e */
    public static void m20675e(String str, String str2) {
        m20681a(5, true, str, str2, null);
    }

    /* renamed from: f */
    public static void m20674f(String str, String str2) {
        m20681a(5, false, str, str2, null);
    }

    /* renamed from: g */
    public static void m20673g(String str, String str2) {
        m20681a(6, true, str, str2, null);
    }

    /* renamed from: h */
    public static void m20672h(String str, String str2) {
        m20681a(6, false, str, str2, null);
    }
}
