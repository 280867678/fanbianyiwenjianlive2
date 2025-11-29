package com.lxj.xpopup.p253c.p254a;

import android.text.TextUtils;

/* renamed from: com.lxj.xpopup.c.a.b */
/* loaded from: classes2.dex */
public class OSUtils {

    /* renamed from: a */
    private static final String f25629a = "ro.miui.ui.version.name";

    /* renamed from: b */
    private static final String f25630b = "ro.build.version.emui";

    /* renamed from: c */
    private static final String f25631c = "ro.build.display.id";

    /* renamed from: a */
    public static boolean m10714a() {
        return !TextUtils.isEmpty(m10712a(f25629a, ""));
    }

    /* renamed from: b */
    public static boolean m10709b() {
        return !TextUtils.isEmpty(m10712a(f25630b, ""));
    }

    /* renamed from: c */
    public static String m10707c() {
        return m10709b() ? m10712a(f25630b, "") : "";
    }

    /* renamed from: d */
    public static boolean m10706d() {
        String c = m10707c();
        return "EmotionUI 3".equals(c) || c.contains("EmotionUI_3.1");
    }

    /* renamed from: e */
    public static boolean m10705e() {
        return m10707c().contains("EmotionUI_3.0");
    }

    /* renamed from: f */
    public static boolean m10704f() {
        return m10705e() || m10706d();
    }

    /* renamed from: a */
    private static String m10712a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
