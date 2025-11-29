package com.gyf.immersionbar;

import android.text.TextUtils;
import com.umeng.analytics.pro.C6817am;

/* renamed from: com.gyf.immersionbar.m */
/* loaded from: classes.dex */
public class C5169m {
    /* renamed from: a */
    public static String m9268a() {
        return m9263f() ? m9264e("ro.build.version.emui", "") : "";
    }

    /* renamed from: b */
    private static String m9267b() {
        return m9264e("ro.build.display.id", "");
    }

    /* renamed from: c */
    public static String m9266c() {
        return m9259j() ? m9264e("ro.build.display.id", "") : "";
    }

    /* renamed from: d */
    public static String m9265d() {
        return m9257l() ? m9264e("ro.miui.ui.version.name", "") : "";
    }

    /* renamed from: e */
    private static String m9264e(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* renamed from: f */
    public static boolean m9263f() {
        return !TextUtils.isEmpty(m9264e("ro.build.version.emui", ""));
    }

    /* renamed from: g */
    public static boolean m9262g() {
        return m9268a().contains("EmotionUI_3.0");
    }

    /* renamed from: h */
    public static boolean m9261h() {
        String m9268a = m9268a();
        return "EmotionUI 3".equals(m9268a) || m9268a.contains("EmotionUI_3.1");
    }

    /* renamed from: i */
    public static boolean m9260i() {
        return m9262g() || m9261h();
    }

    /* renamed from: j */
    public static boolean m9259j() {
        return m9267b().toLowerCase().contains("flyme");
    }

    /* renamed from: k */
    public static boolean m9258k() {
        String m9266c = m9266c();
        if (!m9266c.isEmpty()) {
            try {
                return Integer.valueOf(m9266c.toLowerCase().contains(C6817am.f26980x) ? m9266c.substring(9, 10) : m9266c.substring(6, 7)).intValue() >= 4;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m9257l() {
        return !TextUtils.isEmpty(m9264e("ro.miui.ui.version.name", ""));
    }

    /* renamed from: m */
    public static boolean m9256m() {
        String m9265d = m9265d();
        if (!m9265d.isEmpty()) {
            try {
                return Integer.valueOf(m9265d.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }
}
