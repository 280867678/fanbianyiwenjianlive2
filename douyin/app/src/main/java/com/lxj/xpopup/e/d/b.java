package com.lxj.xpopup.e.d;

import android.text.TextUtils;

/* compiled from: OSUtils.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8102a = "ro.miui.ui.version.name";

    /* renamed from: b  reason: collision with root package name */
    private static final String f8103b = "ro.build.version.emui";

    /* renamed from: c  reason: collision with root package name */
    private static final String f8104c = "ro.build.display.id";

    public static String a() {
        return b() ? a(f8103b, "") : "";
    }

    public static boolean b() {
        return !TextUtils.isEmpty(a(f8103b, ""));
    }

    public static boolean c() {
        return a().contains("EmotionUI_3.0");
    }

    public static boolean d() {
        String a2 = a();
        return "EmotionUI 3".equals(a2) || a2.contains("EmotionUI_3.1");
    }

    public static boolean e() {
        return c() || d();
    }

    public static boolean f() {
        return !TextUtils.isEmpty(a(f8102a, ""));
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
