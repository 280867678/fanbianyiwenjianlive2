package com.gyf.immersionbar;

import android.text.TextUtils;

/* renamed from: com.gyf.immersionbar.m */
/* loaded from: classes4.dex */
public class C7541m {

    /* renamed from: a */
    private static final String f25244a = "ro.miui.ui.version.name";

    /* renamed from: b */
    private static final String f25245b = "ro.build.version.emui";

    /* renamed from: c */
    private static final String f25246c = "ro.build.display.id";

    /* renamed from: a */
    public static boolean m44633a() {
        return !TextUtils.isEmpty(m44632a(f25244a, ""));
    }

    /* renamed from: b */
    public static boolean m44631b() {
        String c = m44630c();
        if (!c.isEmpty()) {
            try {
                return Integer.valueOf(c.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m44630c() {
        return m44633a() ? m44632a(f25244a, "") : "";
    }

    /* renamed from: d */
    public static boolean m44629d() {
        return !TextUtils.isEmpty(m44632a(f25245b, ""));
    }

    /* renamed from: e */
    public static String m44628e() {
        return m44629d() ? m44632a(f25245b, "") : "";
    }

    /* renamed from: f */
    public static boolean m44627f() {
        String e = m44628e();
        return "EmotionUI 3".equals(e) || e.contains("EmotionUI_3.1");
    }

    /* renamed from: g */
    public static boolean m44626g() {
        return m44628e().contains("EmotionUI_3.0");
    }

    /* renamed from: h */
    public static boolean m44625h() {
        return m44626g() || m44627f();
    }

    /* renamed from: i */
    public static boolean m44624i() {
        return m44620m().toLowerCase().contains("flyme");
    }

    /* renamed from: j */
    public static boolean m44623j() {
        int i;
        String l = m44621l();
        if (l.isEmpty()) {
            return false;
        }
        try {
            if (l.toLowerCase().contains("os")) {
                i = Integer.valueOf(l.substring(9, 10)).intValue();
            } else {
                i = Integer.valueOf(l.substring(6, 7)).intValue();
            }
            return i >= 4;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: k */
    public static boolean m44622k() {
        int i;
        String l = m44621l();
        if (l.isEmpty()) {
            return false;
        }
        try {
            if (l.toLowerCase().contains("os")) {
                i = Integer.valueOf(l.substring(9, 10)).intValue();
            } else {
                i = Integer.valueOf(l.substring(6, 7)).intValue();
            }
            return i == 5;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: l */
    public static String m44621l() {
        return m44624i() ? m44632a(f25246c, "") : "";
    }

    /* renamed from: m */
    private static String m44620m() {
        return m44632a(f25246c, "");
    }

    /* renamed from: a */
    private static String m44632a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
