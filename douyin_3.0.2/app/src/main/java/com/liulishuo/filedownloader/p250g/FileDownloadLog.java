package com.liulishuo.filedownloader.p250g;

import android.util.Log;

/* renamed from: com.liulishuo.filedownloader.g.e */
/* loaded from: classes2.dex */
public class FileDownloadLog {

    /* renamed from: a */
    public static boolean f25240a = false;

    /* renamed from: b */
    private static final String f25241b = "FileDownloader.";

    /* renamed from: a */
    public static void m11337a(Object obj, Throwable th, String str, Object... objArr) {
        m11340a(6, obj, th, str, objArr);
    }

    /* renamed from: a */
    public static void m11338a(Object obj, String str, Object... objArr) {
        m11341a(6, obj, str, objArr);
    }

    /* renamed from: b */
    public static void m11336b(Object obj, String str, Object... objArr) {
        m11341a(4, obj, str, objArr);
    }

    /* renamed from: c */
    public static void m11335c(Object obj, String str, Object... objArr) {
        m11341a(3, obj, str, objArr);
    }

    /* renamed from: d */
    public static void m11334d(Object obj, String str, Object... objArr) {
        m11341a(5, obj, str, objArr);
    }

    /* renamed from: e */
    public static void m11333e(Object obj, String str, Object... objArr) {
        m11341a(2, obj, str, objArr);
    }

    /* renamed from: a */
    private static void m11341a(int i, Object obj, String str, Object... objArr) {
        m11340a(i, obj, null, str, objArr);
    }

    /* renamed from: a */
    private static void m11340a(int i, Object obj, Throwable th, String str, Object... objArr) {
        if ((i >= 5) || f25240a) {
            Log.println(i, m11339a(obj), FileDownloadUtils.m11304a(str, objArr));
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static String m11339a(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(f25241b);
        sb.append((obj instanceof Class ? (Class) obj : obj.getClass()).getSimpleName());
        return sb.toString();
    }
}
