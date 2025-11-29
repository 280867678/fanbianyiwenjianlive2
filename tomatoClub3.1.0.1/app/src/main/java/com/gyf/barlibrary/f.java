package com.gyf.barlibrary;

import android.text.TextUtils;

/* compiled from: OSUtils.java */
/* loaded from: classes.dex */
public class f {
    public static String a() {
        return e() ? a("ro.build.version.emui", "") : "";
    }

    private static String b() {
        return a("ro.build.display.id", "");
    }

    public static String c() {
        return h() ? a("ro.build.display.id", "") : "";
    }

    public static String d() {
        return j() ? a("ro.miui.ui.version.name", "") : "";
    }

    public static boolean e() {
        return !TextUtils.isEmpty(a("ro.build.version.emui", ""));
    }

    public static boolean f() {
        return a().contains("EmotionUI_3.0");
    }

    public static boolean g() {
        String a = a();
        return "EmotionUI 3".equals(a) || a.contains("EmotionUI_3.1");
    }

    public static boolean h() {
        return b().toLowerCase().contains("flyme");
    }

    public static boolean i() {
        int i;
        String c = c();
        if (c.isEmpty()) {
            return false;
        }
        try {
            if (c.toLowerCase().contains("os")) {
                i = Integer.valueOf(c.substring(9, 10)).intValue();
            } else {
                i = Integer.valueOf(c.substring(6, 7)).intValue();
            }
            return i >= 4;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean j() {
        return !TextUtils.isEmpty(a("ro.miui.ui.version.name", ""));
    }

    public static boolean k() {
        String d = d();
        if (!d.isEmpty()) {
            try {
                return Integer.valueOf(d.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    private static String a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
