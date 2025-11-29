package com.tencent.bugly.proguard;

import android.util.Log;
import java.util.Locale;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.x */
/* loaded from: classes.dex */
public final class C3971x {

    /* renamed from: a */
    public static String f18608a = "CrashReport";

    /* renamed from: b */
    public static boolean f18609b = false;

    /* renamed from: c */
    private static String f18610c = "CrashReportInfo";

    /* renamed from: a */
    private static boolean m5873a(int i, String str, Object... objArr) {
        if (!f18609b) {
            return false;
        }
        if (str == null) {
            str = "null";
        } else if (!(objArr == null || objArr.length == 0)) {
            str = String.format(Locale.US, str, objArr);
        }
        if (i != 5) {
            switch (i) {
                case 0:
                    Log.i(f18608a, str);
                    return true;
                case 1:
                    Log.d(f18608a, str);
                    return true;
                case 2:
                    Log.w(f18608a, str);
                    return true;
                case 3:
                    Log.e(f18608a, str);
                    return true;
                default:
                    return false;
            }
        } else {
            Log.i(f18610c, str);
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m5871a(String str, Object... objArr) {
        return m5873a(0, str, objArr);
    }

    /* renamed from: a */
    public static boolean m5872a(Class cls, String str, Object... objArr) {
        return m5873a(0, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    /* renamed from: b */
    public static boolean m5868b(String str, Object... objArr) {
        return m5873a(5, str, objArr);
    }

    /* renamed from: c */
    public static boolean m5866c(String str, Object... objArr) {
        return m5873a(1, str, objArr);
    }

    /* renamed from: b */
    public static boolean m5869b(Class cls, String str, Object... objArr) {
        return m5873a(1, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    /* renamed from: d */
    public static boolean m5865d(String str, Object... objArr) {
        return m5873a(2, str, objArr);
    }

    /* renamed from: a */
    public static boolean m5870a(Throwable th) {
        if (!f18609b) {
            return false;
        }
        return m5873a(2, C3975z.m5824a(th), new Object[0]);
    }

    /* renamed from: e */
    public static boolean m5864e(String str, Object... objArr) {
        return m5873a(3, str, objArr);
    }

    /* renamed from: b */
    public static boolean m5867b(Throwable th) {
        if (!f18609b) {
            return false;
        }
        return m5873a(3, C3975z.m5824a(th), new Object[0]);
    }
}
