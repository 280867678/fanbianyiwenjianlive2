package org.xutils.common.util;

import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.C16737c;
import org.xutils.C21620x;

/* loaded from: classes3.dex */
public class LogUtil {
    public static String customTagPrefix = "x_log";

    private LogUtil() {
    }

    /* renamed from: a */
    private static String m977a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        String className = stackTraceElement.getClassName();
        String format = String.format("%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty(customTagPrefix)) {
            return format;
        }
        return customTagPrefix + C16737c.f52579I + format;
    }

    /* renamed from: d */
    public static void m976d(String str) {
        if (C21620x.isDebug()) {
            Log.d(m977a(), str);
        }
    }

    /* renamed from: d */
    public static void m975d(String str, Throwable th) {
        if (C21620x.isDebug()) {
            Log.d(m977a(), str, th);
        }
    }

    /* renamed from: e */
    public static void m974e(String str) {
        if (C21620x.isDebug()) {
            Log.e(m977a(), str);
        }
    }

    /* renamed from: e */
    public static void m973e(String str, Throwable th) {
        if (C21620x.isDebug()) {
            Log.e(m977a(), str, th);
        }
    }

    /* renamed from: i */
    public static void m972i(String str) {
        if (C21620x.isDebug()) {
            Log.i(m977a(), str);
        }
    }

    /* renamed from: i */
    public static void m971i(String str, Throwable th) {
        if (C21620x.isDebug()) {
            Log.i(m977a(), str, th);
        }
    }

    /* renamed from: v */
    public static void m970v(String str) {
        if (C21620x.isDebug()) {
            Log.v(m977a(), str);
        }
    }

    /* renamed from: v */
    public static void m969v(String str, Throwable th) {
        if (C21620x.isDebug()) {
            Log.v(m977a(), str, th);
        }
    }

    /* renamed from: w */
    public static void m968w(String str) {
        if (C21620x.isDebug()) {
            Log.w(m977a(), str);
        }
    }

    /* renamed from: w */
    public static void m967w(String str, Throwable th) {
        if (C21620x.isDebug()) {
            Log.w(m977a(), str, th);
        }
    }

    /* renamed from: w */
    public static void m966w(Throwable th) {
        if (C21620x.isDebug()) {
            Log.w(m977a(), th);
        }
    }

    public static void wtf(String str) {
        if (C21620x.isDebug()) {
            Log.wtf(m977a(), str);
        }
    }

    public static void wtf(String str, Throwable th) {
        if (C21620x.isDebug()) {
            Log.wtf(m977a(), str, th);
        }
    }

    public static void wtf(Throwable th) {
        if (C21620x.isDebug()) {
            Log.wtf(m977a(), th);
        }
    }
}
