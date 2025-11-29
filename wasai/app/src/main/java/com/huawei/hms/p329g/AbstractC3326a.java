package com.huawei.hms.p329g;

/* renamed from: com.huawei.hms.g.a */
/* loaded from: classes.dex */
public abstract class AbstractC3326a {
    /* renamed from: a */
    public static String m8752a(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null ? k.m8554e() : "";
    }

    /* renamed from: b */
    public static String m8751b(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null ? k.m8553f() : "";
    }

    /* renamed from: c */
    public static String m8750c(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null ? k.m8552g() : "";
    }

    /* renamed from: d */
    public static String m8749d(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null ? k.m8551h() : "";
    }

    /* renamed from: e */
    public static boolean m8748e(String str, String str2) {
        C3370bk a;
        C3372bm a2 = C3368bi.m8567a().m8566a(str);
        if (a2 == null || (a = a2.m8486a(str2)) == null) {
            return false;
        }
        return a.m8534e();
    }

    /* renamed from: f */
    public static boolean m8747f(String str, String str2) {
        C3370bk a;
        C3372bm a2 = C3368bi.m8567a().m8566a(str);
        if (a2 == null || (a = a2.m8486a(str2)) == null) {
            return false;
        }
        return a.m8531f();
    }

    /* renamed from: g */
    public static boolean m8746g(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null && k.m8561a();
    }

    /* renamed from: h */
    public static boolean m8745h(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null && k.m8557c();
    }

    /* renamed from: i */
    public static boolean m8744i(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null && k.m8555d();
    }

    /* renamed from: j */
    public static boolean m8743j(String str, String str2) {
        C3369bj k = m8742k(str, str2);
        return k != null && k.m8559b();
    }

    /* renamed from: k */
    private static C3369bj m8742k(String str, String str2) {
        C3370bk a;
        C3372bm a2 = C3368bi.m8567a().m8566a(str);
        if (a2 == null || (a = a2.m8486a(str2)) == null) {
            return null;
        }
        return a.m8544b();
    }
}
