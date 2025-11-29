package com.p232b;

import android.content.Context;

/* renamed from: com.b.cs */
/* loaded from: classes.dex */
public final class RollBackDynamic {

    /* renamed from: a */
    static boolean f12990a = false;

    /* renamed from: b */
    static boolean f12991b = false;

    /* renamed from: c */
    static boolean f12992c = false;

    /* renamed from: d */
    static boolean f12993d = false;

    /* renamed from: e */
    static int f12994e = 0;

    /* renamed from: f */
    static int f12995f = 0;

    /* renamed from: g */
    static boolean f12996g = true;

    /* renamed from: h */
    static boolean f12997h = false;

    /* renamed from: a */
    public static void m12030a(Context context) {
        try {
            if (m12023e(context) && !f12990a) {
                C2611ct.m12022a(context, "loc", "startMark", C2611ct.m12017b(context, "loc", "startMark", 0) + 1);
                f12990a = true;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "RollBackDynamic", "AddStartMark");
        }
    }

    /* renamed from: a */
    private static void m12029a(Context context, int i) {
        try {
            if (m12023e(context)) {
                C2611ct.m12022a(context, "loc", "endMark", i);
                C2611ct.m12022a(context, "loc", "startMark", i);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "RollBackDynamic", "resetMark");
        }
    }

    /* renamed from: a */
    public static void m12028a(Context context, C2651dn dnVar) {
        if (!f12993d) {
            f12992c = C2684x.m11586b(context, dnVar);
            f12993d = true;
            if (!f12992c && C2607cm.m12088d()) {
                C2684x.m11590a(context, "loc");
                ReportUtil.m12040a("dexrollbackstatistics", "RollBack because of version error");
            }
        }
    }

    /* renamed from: a */
    public static void m12027a(Context context, String str, String str2) {
        try {
            C2684x.m11590a(context, str);
            ReportUtil.m12040a("dexrollbackstatistics", "RollBack because of " + str2);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "RollBackDynamic", "rollBackDynamicFile");
        }
    }

    /* renamed from: b */
    public static void m12026b(Context context) {
        try {
            if (m12023e(context) && !f12991b) {
                C2611ct.m12022a(context, "loc", "endMark", C2611ct.m12017b(context, "loc", "endMark", 0) + 1);
                f12991b = true;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "RollBackDynamic", "AddEndMark");
        }
    }

    /* renamed from: c */
    public static boolean m12025c(Context context) {
        try {
        } catch (Throwable th) {
            C2607cm.m12093a(th, "RollBackDynamic", "checkMark");
        }
        if (!m12023e(context)) {
            return false;
        }
        if (f12997h) {
            return f12996g;
        }
        if (f12994e == 0) {
            f12994e = C2611ct.m12017b(context, "loc", "startMark", 0);
        }
        if (f12995f == 0) {
            f12995f = C2611ct.m12017b(context, "loc", "endMark", 0);
        }
        if (!f12990a && !f12991b) {
            if (f12994e < f12995f) {
                m12029a(context, 0);
                f12996g = true;
            }
            if (f12994e - f12995f > 0 && f12994e > 99) {
                m12029a(context, 0);
                f12996g = true;
            }
            if (f12994e - f12995f > 0 && f12994e < 99) {
                m12029a(context, -2);
                f12996g = false;
            }
            if (f12994e - f12995f > 0 && f12995f < 0) {
                m12027a(context, "loc", "checkMark");
                f12996g = false;
            }
        }
        C2611ct.m12019a(context, "loc", "isload", f12996g);
        f12997h = true;
        return f12996g;
    }

    /* renamed from: d */
    public static boolean m12024d(Context context) {
        try {
            if (!m12023e(context)) {
                return false;
            }
            return C2611ct.m12014b(context, "loc", "isload", false);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "RollBackDynamic", "isLoad");
            return true;
        }
    }

    /* renamed from: e */
    private static boolean m12023e(Context context) {
        if (!f12993d) {
            m12028a(context, C2607cm.m12092b());
        }
        return f12992c;
    }
}
