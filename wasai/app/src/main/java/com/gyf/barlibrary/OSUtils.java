package com.gyf.barlibrary;

import android.text.TextUtils;

/* renamed from: com.gyf.barlibrary.g */
/* loaded from: classes.dex */
public class OSUtils {
    /* renamed from: a */
    public static boolean m9640a() {
        return !TextUtils.isEmpty(m9639a("ro.miui.ui.version.name", ""));
    }

    /* renamed from: b */
    public static boolean m9638b() {
        String c = m9637c();
        if (c.isEmpty()) {
            return false;
        }
        try {
            return Integer.valueOf(c.substring(1)).intValue() >= 6;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static String m9637c() {
        return m9640a() ? m9639a("ro.miui.ui.version.name", "") : "";
    }

    /* renamed from: d */
    public static boolean m9636d() {
        return !TextUtils.isEmpty(m9639a("ro.build.version.emui", ""));
    }

    /* renamed from: e */
    public static String m9635e() {
        return m9636d() ? m9639a("ro.build.version.emui", "") : "";
    }

    /* renamed from: f */
    public static boolean m9634f() {
        String e = m9635e();
        return "EmotionUI 3".equals(e) || e.contains("EmotionUI_3.1");
    }

    /* renamed from: g */
    public static boolean m9633g() {
        return m9635e().contains("EmotionUI_3.0");
    }

    /* renamed from: h */
    public static boolean m9632h() {
        return m9629k().toLowerCase().contains("flyme");
    }

    /* renamed from: i */
    public static boolean m9631i() {
        int i;
        String j = m9630j();
        if (j.isEmpty()) {
            return false;
        }
        try {
            if (j.toLowerCase().contains("os")) {
                i = Integer.valueOf(j.substring(9, 10)).intValue();
            } else {
                i = Integer.valueOf(j.substring(6, 7)).intValue();
            }
            return i >= 4;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: j */
    public static String m9630j() {
        return m9632h() ? m9639a("ro.build.display.id", "") : "";
    }

    /* renamed from: k */
    private static String m9629k() {
        return m9639a("ro.build.display.id", "");
    }

    /* renamed from: a */
    private static String m9639a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
