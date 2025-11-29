package com.tencent.bugly.proguard;

import android.util.Log;
import com.amazonaws.services.p092s3.internal.Constants;
import java.util.Locale;

/* renamed from: com.tencent.bugly.proguard.x */
/* loaded from: classes5.dex */
public final class C12296x {

    /* renamed from: a */
    public static String f41959a = "CrashReport";

    /* renamed from: b */
    public static boolean f41960b = false;

    /* renamed from: c */
    private static String f41961c = "CrashReportInfo";

    /* renamed from: a */
    private static boolean m30578a(int i, String str, Object... objArr) {
        if (!f41960b) {
            return false;
        }
        if (str == null) {
            str = Constants.f8361n;
        } else if (!(objArr == null || objArr.length == 0)) {
            str = String.format(Locale.US, str, objArr);
        }
        if (i == 0) {
            Log.i(f41959a, str);
            return true;
        } else if (i == 1) {
            Log.d(f41959a, str);
            return true;
        } else if (i == 2) {
            Log.w(f41959a, str);
            return true;
        } else if (i == 3) {
            Log.e(f41959a, str);
            return true;
        } else if (i != 5) {
            return false;
        } else {
            Log.i(f41961c, str);
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m30576a(String str, Object... objArr) {
        return m30578a(0, str, objArr);
    }

    /* renamed from: a */
    public static boolean m30577a(Class cls, String str, Object... objArr) {
        return m30578a(0, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    /* renamed from: b */
    public static boolean m30573b(String str, Object... objArr) {
        return m30578a(5, str, objArr);
    }

    /* renamed from: c */
    public static boolean m30571c(String str, Object... objArr) {
        return m30578a(1, str, objArr);
    }

    /* renamed from: b */
    public static boolean m30574b(Class cls, String str, Object... objArr) {
        return m30578a(1, String.format(Locale.US, "[%s] %s", cls.getSimpleName(), str), objArr);
    }

    /* renamed from: d */
    public static boolean m30570d(String str, Object... objArr) {
        return m30578a(2, str, objArr);
    }

    /* renamed from: a */
    public static boolean m30575a(Throwable th) {
        if (!f41960b) {
            return false;
        }
        return m30578a(2, C12300z.m30528a(th), new Object[0]);
    }

    /* renamed from: e */
    public static boolean m30569e(String str, Object... objArr) {
        return m30578a(3, str, objArr);
    }

    /* renamed from: b */
    public static boolean m30572b(Throwable th) {
        if (!f41960b) {
            return false;
        }
        return m30578a(3, C12300z.m30528a(th), new Object[0]);
    }
}
