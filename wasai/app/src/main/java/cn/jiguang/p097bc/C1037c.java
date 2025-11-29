package cn.jiguang.p097bc;

import cn.jiguang.internal.JConstants;

/* renamed from: cn.jiguang.bc.c */
/* loaded from: classes.dex */
public class C1037c {
    /* renamed from: a */
    public static void m20348a(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 2, str2, null);
    }

    /* renamed from: a */
    public static void m20347a(String str, String str2, Throwable th) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 5, str2, th);
    }

    /* renamed from: b */
    public static void m20346b(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 2, str2, null);
    }

    /* renamed from: b */
    public static void m20345b(String str, String str2, Throwable th) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 5, str2, th);
    }

    /* renamed from: c */
    public static void m20344c(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 3, str2, null);
    }

    /* renamed from: c */
    public static void m20343c(String str, String str2, Throwable th) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 6, str2, th);
    }

    /* renamed from: d */
    public static void m20342d(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 3, str2, null);
    }

    /* renamed from: d */
    public static void m20341d(String str, String str2, Throwable th) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 6, str2, th);
    }

    /* renamed from: e */
    public static void m20340e(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 4, str2, null);
    }

    /* renamed from: e */
    public static void m20339e(String str, String str2, Throwable th) {
        m20341d(str, str2, th);
        if (JConstants.INTERNAL_USE) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: f */
    public static void m20338f(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 4, str2, null);
    }

    /* renamed from: g */
    public static void m20337g(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 5, str2, null);
    }

    /* renamed from: h */
    public static void m20336h(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 5, str2, null);
    }

    /* renamed from: i */
    public static void m20335i(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, true, 6, str2, null);
    }

    /* renamed from: j */
    public static void m20334j(String str, String str2) {
        C1034a.m20356a(JConstants.SDK_TYPE, str, false, 6, str2, null);
    }
}
