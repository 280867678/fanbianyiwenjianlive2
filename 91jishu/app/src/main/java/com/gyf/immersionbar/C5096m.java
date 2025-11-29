package com.gyf.immersionbar;

import android.text.TextUtils;
import com.umeng.analytics.pro.C6475am;

/* renamed from: com.gyf.immersionbar.m */
/* loaded from: classes.dex */
public class C5096m {
    /* renamed from: a */
    public static String m8358a() {
        return m8353f() ? m8354e("ro.build.version.emui", "") : "";
    }

    /* renamed from: b */
    private static String m8357b() {
        return m8354e("ro.build.display.id", "");
    }

    /* renamed from: c */
    public static String m8356c() {
        return m8349j() ? m8354e("ro.build.display.id", "") : "";
    }

    /* renamed from: d */
    public static String m8355d() {
        return m8347l() ? m8354e("ro.miui.ui.version.name", "") : "";
    }

    /* renamed from: e */
    private static String m8354e(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* renamed from: f */
    public static boolean m8353f() {
        return !TextUtils.isEmpty(m8354e("ro.build.version.emui", ""));
    }

    /* renamed from: g */
    public static boolean m8352g() {
        return m8358a().contains("EmotionUI_3.0");
    }

    /* renamed from: h */
    public static boolean m8351h() {
        String m8358a = m8358a();
        return "EmotionUI 3".equals(m8358a) || m8358a.contains("EmotionUI_3.1");
    }

    /* renamed from: i */
    public static boolean m8350i() {
        return m8352g() || m8351h();
    }

    /* renamed from: j */
    public static boolean m8349j() {
        return m8357b().toLowerCase().contains("flyme");
    }

    /* renamed from: k */
    public static boolean m8348k() {
        String m8356c = m8356c();
        if (!m8356c.isEmpty()) {
            try {
                return Integer.valueOf(m8356c.toLowerCase().contains(C6475am.f26222x) ? m8356c.substring(9, 10) : m8356c.substring(6, 7)).intValue() >= 4;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m8347l() {
        return !TextUtils.isEmpty(m8354e("ro.miui.ui.version.name", ""));
    }

    /* renamed from: m */
    public static boolean m8346m() {
        String m8355d = m8355d();
        if (!m8355d.isEmpty()) {
            try {
                return Integer.valueOf(m8355d.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }
}
