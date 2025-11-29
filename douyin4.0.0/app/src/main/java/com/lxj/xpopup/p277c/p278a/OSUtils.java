package com.lxj.xpopup.p277c.p278a;

import android.text.TextUtils;

/* renamed from: com.lxj.xpopup.c.a.b */
/* loaded from: classes2.dex */
public class OSUtils {

    /* renamed from: a */
    private static final String f27813a = "ro.miui.ui.version.name";

    /* renamed from: b */
    private static final String f27814b = "ro.build.version.emui";

    /* renamed from: c */
    private static final String f27815c = "ro.build.display.id";

    /* renamed from: a */
    public static boolean m13116a() {
        return !TextUtils.isEmpty(m13114a(f27813a, ""));
    }

    /* renamed from: b */
    public static boolean m13111b() {
        return !TextUtils.isEmpty(m13114a(f27814b, ""));
    }

    /* renamed from: c */
    public static String m13109c() {
        return m13111b() ? m13114a(f27814b, "") : "";
    }

    /* renamed from: d */
    public static boolean m13108d() {
        String c = m13109c();
        return "EmotionUI 3".equals(c) || c.contains("EmotionUI_3.1");
    }

    /* renamed from: e */
    public static boolean m13107e() {
        return m13109c().contains("EmotionUI_3.0");
    }

    /* renamed from: f */
    public static boolean m13106f() {
        return m13107e() || m13108d();
    }

    /* renamed from: a */
    private static String m13114a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
