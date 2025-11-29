package com.gyf.immersionbar;

import android.text.TextUtils;
import com.umeng.analytics.pro.C6448am;

/* renamed from: com.gyf.immersionbar.m */
/* loaded from: classes.dex */
public class C5071m {
    /* renamed from: a */
    public static String m22747a() {
        return m22752f() ? m22751e("ro.build.version.emui", "") : "";
    }

    /* renamed from: b */
    private static String m22748b() {
        return m22751e("ro.build.display.id", "");
    }

    /* renamed from: c */
    public static String m22749c() {
        return m22756j() ? m22751e("ro.build.display.id", "") : "";
    }

    /* renamed from: d */
    public static String m22750d() {
        return m22758l() ? m22751e("ro.miui.ui.version.name", "") : "";
    }

    /* renamed from: e */
    private static String m22751e(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* renamed from: f */
    public static boolean m22752f() {
        return !TextUtils.isEmpty(m22751e("ro.build.version.emui", ""));
    }

    /* renamed from: g */
    public static boolean m22753g() {
        return m22747a().contains("EmotionUI_3.0");
    }

    /* renamed from: h */
    public static boolean m22754h() {
        String m22747a = m22747a();
        return "EmotionUI 3".equals(m22747a) || m22747a.contains("EmotionUI_3.1");
    }

    /* renamed from: i */
    public static boolean m22755i() {
        return m22753g() || m22754h();
    }

    /* renamed from: j */
    public static boolean m22756j() {
        return m22748b().toLowerCase().contains("flyme");
    }

    /* renamed from: k */
    public static boolean m22757k() {
        String m22749c = m22749c();
        if (!m22749c.isEmpty()) {
            try {
                return Integer.valueOf(m22749c.toLowerCase().contains(C6448am.f24061x) ? m22749c.substring(9, 10) : m22749c.substring(6, 7)).intValue() >= 4;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m22758l() {
        return !TextUtils.isEmpty(m22751e("ro.miui.ui.version.name", ""));
    }

    /* renamed from: m */
    public static boolean m22759m() {
        String m22750d = m22750d();
        if (!m22750d.isEmpty()) {
            try {
                return Integer.valueOf(m22750d.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }
}
