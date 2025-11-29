package cn.jiguang.p109bo;

import cn.jiguang.api.JCoreManager;

/* renamed from: cn.jiguang.bo.d */
/* loaded from: classes.dex */
public class C1137d {
    /* renamed from: a */
    private static void m19786a(int i, boolean z, String str, String str2, Throwable th) {
        JCoreManager.onEvent(null, "JSupport", 18, str, null, Integer.valueOf(i), Boolean.valueOf(z), str2, th);
    }

    /* renamed from: a */
    public static void m19785a(String str, String str2) {
        m19786a(2, true, str, str2, null);
    }

    /* renamed from: b */
    public static void m19784b(String str, String str2) {
        m19786a(3, true, str, str2, null);
    }

    /* renamed from: c */
    public static void m19783c(String str, String str2) {
        m19786a(5, true, str, str2, null);
    }

    /* renamed from: d */
    public static void m19782d(String str, String str2) {
        m19786a(5, false, str, str2, null);
    }

    /* renamed from: e */
    public static void m19781e(String str, String str2) {
        m19786a(6, true, str, str2, null);
    }

    /* renamed from: f */
    public static void m19780f(String str, String str2) {
        m19786a(6, false, str, str2, null);
    }
}
