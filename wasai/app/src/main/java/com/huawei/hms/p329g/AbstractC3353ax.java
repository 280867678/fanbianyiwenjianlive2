package com.huawei.hms.p329g;

import java.util.Map;

/* renamed from: com.huawei.hms.g.ax */
/* loaded from: classes.dex */
public abstract class AbstractC3353ax {
    /* renamed from: a */
    public static String m8626a(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8523l() : "";
    }

    /* renamed from: a */
    public static void m8625a(String str, String str2, long j) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            o.m8548a(j);
        }
    }

    /* renamed from: b */
    public static String m8624b(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8529g() : "";
    }

    /* renamed from: c */
    public static String m8623c(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8527h() : "";
    }

    /* renamed from: d */
    public static String m8622d(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8526i() : "";
    }

    /* renamed from: e */
    public static String m8621e(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8525j() : "";
    }

    /* renamed from: f */
    public static String m8620f(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8524k() : "";
    }

    /* renamed from: g */
    public static int m8619g(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8540c();
        }
        return 7;
    }

    /* renamed from: h */
    public static int m8618h(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8537d();
        }
        return 10;
    }

    /* renamed from: i */
    public static boolean m8617i(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8521n();
        }
        return true;
    }

    /* renamed from: j */
    public static boolean m8616j(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8520o();
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m8615k(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8522m();
        }
        return true;
    }

    /* renamed from: l */
    public static Map<String, String> m8614l(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8550a();
        }
        return null;
    }

    /* renamed from: m */
    public static String m8613m(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        return o != null ? o.m8519p() : "";
    }

    /* renamed from: n */
    public static long m8612n(String str, String str2) {
        C3370bk o = m8611o(str, str2);
        if (o != null) {
            return o.m8518q();
        }
        return 0L;
    }

    /* renamed from: o */
    private static C3370bk m8611o(String str, String str2) {
        C3372bm a = C3368bi.m8567a().m8566a(str);
        if (a == null) {
            return null;
        }
        if (!"alltype".equals(str2)) {
            return a.m8486a(str2);
        }
        C3370bk a2 = a.m8486a("oper");
        return a2 == null ? a.m8486a("maint") : a2;
    }
}
