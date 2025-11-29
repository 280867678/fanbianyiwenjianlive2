package com.gyf.barlibrary;

import android.text.TextUtils;

/* renamed from: com.gyf.barlibrary.g */
/* loaded from: classes4.dex */
public class C7513g {

    /* renamed from: a */
    private static final String f25096a = "ro.miui.ui.version.name";

    /* renamed from: b */
    private static final String f25097b = "ro.build.version.emui";

    /* renamed from: c */
    private static final String f25098c = "ro.build.display.id";

    /* renamed from: a */
    public static boolean m44883a() {
        return !TextUtils.isEmpty(m44882a(f25096a, ""));
    }

    /* renamed from: b */
    public static boolean m44881b() {
        String c = m44880c();
        if (!c.isEmpty()) {
            try {
                return Integer.valueOf(c.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m44880c() {
        return m44883a() ? m44882a(f25096a, "") : "";
    }

    /* renamed from: d */
    public static boolean m44879d() {
        return !TextUtils.isEmpty(m44882a(f25097b, ""));
    }

    /* renamed from: e */
    public static String m44878e() {
        return m44879d() ? m44882a(f25097b, "") : "";
    }

    /* renamed from: f */
    public static boolean m44877f() {
        String e = m44878e();
        return "EmotionUI 3".equals(e) || e.contains("EmotionUI_3.1");
    }

    /* renamed from: g */
    public static boolean m44876g() {
        return m44878e().contains("EmotionUI_3.0");
    }

    /* renamed from: h */
    public static boolean m44875h() {
        return m44871l().toLowerCase().contains("flyme");
    }

    /* renamed from: i */
    public static boolean m44874i() {
        int i;
        String k = m44872k();
        if (k.isEmpty()) {
            return false;
        }
        try {
            if (k.toLowerCase().contains("os")) {
                i = Integer.valueOf(k.substring(9, 10)).intValue();
            } else {
                i = Integer.valueOf(k.substring(6, 7)).intValue();
            }
            return i >= 4;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: j */
    public static boolean m44873j() {
        int i;
        String k = m44872k();
        if (k.isEmpty()) {
            return false;
        }
        try {
            if (k.toLowerCase().contains("os")) {
                i = Integer.valueOf(k.substring(9, 10)).intValue();
            } else {
                i = Integer.valueOf(k.substring(6, 7)).intValue();
            }
            return i == 5;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: k */
    public static String m44872k() {
        return m44875h() ? m44882a(f25098c, "") : "";
    }

    /* renamed from: l */
    private static String m44871l() {
        return m44882a(f25098c, "");
    }

    /* renamed from: a */
    private static String m44882a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
