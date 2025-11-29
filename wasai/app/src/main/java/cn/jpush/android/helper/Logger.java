package cn.jpush.android.helper;

import cn.jiguang.api.JCoreManager;

/* loaded from: classes.dex */
public class Logger {
    /* renamed from: a */
    private static void m18399a(int i, boolean z, String str, String str2, Throwable th) {
        JCoreManager.onEvent(null, "JPush", 18, str, null, Integer.valueOf(i), Boolean.valueOf(z), str2, th);
    }

    /* renamed from: d */
    public static void m18398d(String str, String str2) {
        m18399a(3, true, str, str2, null);
    }

    /* renamed from: dd */
    public static void m18397dd(String str, String str2) {
        m18399a(3, false, str, str2, null);
    }

    /* renamed from: e */
    public static void m18396e(String str, String str2) {
        m18399a(6, true, str, str2, null);
    }

    /* renamed from: e */
    public static void m18395e(String str, String str2, Throwable th) {
        m18399a(6, true, str, str2, th);
    }

    /* renamed from: ee */
    public static void m18394ee(String str, String str2) {
        m18399a(6, false, str, str2, null);
    }

    /* renamed from: ee */
    public static void m18393ee(String str, String str2, Throwable th) {
        m18399a(6, false, str, str2, th);
    }

    /* renamed from: i */
    public static void m18392i(String str, String str2) {
        m18399a(4, true, str, str2, null);
    }

    /* renamed from: ii */
    public static void m18391ii(String str, String str2) {
        m18399a(4, false, str, str2, null);
    }

    /* renamed from: v */
    public static void m18390v(String str, String str2) {
        m18399a(2, true, str, str2, null);
    }

    /* renamed from: vv */
    public static void m18389vv(String str, String str2) {
        m18399a(2, false, str, str2, null);
    }

    /* renamed from: w */
    public static void m18388w(String str, String str2) {
        m18399a(5, true, str, str2, null);
    }

    /* renamed from: ww */
    public static void m18387ww(String str, String str2) {
        m18399a(5, false, str, str2, null);
    }

    /* renamed from: ww */
    public static void m18386ww(String str, String str2, Throwable th) {
        m18399a(5, false, str, str2, th);
    }
}
