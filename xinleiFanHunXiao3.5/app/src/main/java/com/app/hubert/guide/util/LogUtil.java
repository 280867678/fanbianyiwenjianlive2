package com.app.hubert.guide.util;

import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes7.dex */
public class LogUtil {
    private static final int NONE = 8;
    public static final int level = 8;
    private static final String tagPrefix = "NewbieGuide";

    /* renamed from: d */
    public static void m1764d(String str) {
    }

    /* renamed from: d */
    public static void m1763d(String str, Throwable th) {
    }

    /* renamed from: e */
    public static void m1762e(String str) {
    }

    /* renamed from: e */
    public static void m1761e(String str, Throwable th) {
    }

    /* renamed from: i */
    public static void m1760i(String str) {
    }

    /* renamed from: i */
    public static void m1759i(String str, Throwable th) {
    }

    /* renamed from: v */
    public static void m1758v(String str) {
    }

    /* renamed from: v */
    public static void m1757v(String str, Throwable th) {
    }

    /* renamed from: w */
    public static void m1756w(String str) {
    }

    /* renamed from: w */
    public static void m1755w(String str, Throwable th) {
    }

    private static String generateTag() {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String format = String.format(Locale.CHINA, "%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty("NewbieGuide")) {
            return format;
        }
        return "NewbieGuide:" + format;
    }
}
