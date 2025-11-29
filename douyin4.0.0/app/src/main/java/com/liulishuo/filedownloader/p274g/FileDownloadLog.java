package com.liulishuo.filedownloader.p274g;

import android.util.Log;

/* renamed from: com.liulishuo.filedownloader.g.e */
/* loaded from: classes2.dex */
public class FileDownloadLog {

    /* renamed from: a */
    public static boolean f27424a = false;

    /* renamed from: b */
    private static final String f27425b = "FileDownloader.";

    /* renamed from: a */
    public static void m13739a(Object obj, Throwable th, String str, Object... objArr) {
        m13742a(6, obj, th, str, objArr);
    }

    /* renamed from: a */
    public static void m13740a(Object obj, String str, Object... objArr) {
        m13743a(6, obj, str, objArr);
    }

    /* renamed from: b */
    public static void m13738b(Object obj, String str, Object... objArr) {
        m13743a(4, obj, str, objArr);
    }

    /* renamed from: c */
    public static void m13737c(Object obj, String str, Object... objArr) {
        m13743a(3, obj, str, objArr);
    }

    /* renamed from: d */
    public static void m13736d(Object obj, String str, Object... objArr) {
        m13743a(5, obj, str, objArr);
    }

    /* renamed from: e */
    public static void m13735e(Object obj, String str, Object... objArr) {
        m13743a(2, obj, str, objArr);
    }

    /* renamed from: a */
    private static void m13743a(int i, Object obj, String str, Object... objArr) {
        m13742a(i, obj, null, str, objArr);
    }

    /* renamed from: a */
    private static void m13742a(int i, Object obj, Throwable th, String str, Object... objArr) {
        if ((i >= 5) || f27424a) {
            Log.println(i, m13741a(obj), FileDownloadUtils.m13706a(str, objArr));
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static String m13741a(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(f27425b);
        sb.append((obj instanceof Class ? (Class) obj : obj.getClass()).getSimpleName());
        return sb.toString();
    }
}
