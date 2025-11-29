package com.app.hubert.guide.p094b;

import android.text.TextUtils;
import java.util.Locale;

/* renamed from: com.app.hubert.guide.b.a */
/* loaded from: classes2.dex */
public class C3206a {

    /* renamed from: a */
    public static final int f9595a = 8;

    /* renamed from: b */
    private static final int f9596b = 8;

    /* renamed from: c */
    private static final String f9597c = "NewbieGuide";

    /* renamed from: a */
    public static void m61411a(String str) {
    }

    /* renamed from: a */
    public static void m61410a(String str, Throwable th) {
    }

    /* renamed from: b */
    public static void m61409b(String str) {
    }

    /* renamed from: b */
    public static void m61408b(String str, Throwable th) {
    }

    /* renamed from: c */
    public static void m61407c(String str) {
    }

    /* renamed from: c */
    public static void m61406c(String str, Throwable th) {
    }

    /* renamed from: d */
    public static void m61405d(String str) {
    }

    /* renamed from: d */
    public static void m61404d(String str, Throwable th) {
    }

    /* renamed from: e */
    public static void m61403e(String str) {
    }

    /* renamed from: e */
    public static void m61402e(String str, Throwable th) {
    }

    /* renamed from: a */
    private static String m61412a() {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String format = String.format(Locale.CHINA, "%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty("NewbieGuide")) {
            return format;
        }
        return "NewbieGuide:" + format;
    }
}
