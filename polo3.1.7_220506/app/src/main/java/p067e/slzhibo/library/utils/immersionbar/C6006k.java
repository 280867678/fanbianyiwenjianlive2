package p067e.slzhibo.library.utils.immersionbar;

import android.text.TextUtils;

/* compiled from: OSUtils.java */
/* renamed from: e.t.a.i.j0.k */
/* loaded from: classes2.dex */
public class C6006k {
    /* renamed from: a */
    public static String m1415a() {
        return m1410e() ? m1414a("ro.build.version.emui", "") : "";
    }

    /* renamed from: b */
    public static String m1413b() {
        return m1414a("ro.build.display.id", "");
    }

    /* renamed from: c */
    public static String m1412c() {
        return m1406i() ? m1414a("ro.build.display.id", "") : "";
    }

    /* renamed from: d */
    public static String m1411d() {
        return m1404k() ? m1414a("ro.miui.ui.version.name", "") : "";
    }

    /* renamed from: e */
    public static boolean m1410e() {
        return !TextUtils.isEmpty(m1414a("ro.build.version.emui", ""));
    }

    /* renamed from: f */
    public static boolean m1409f() {
        return m1415a().contains("EmotionUI_3.0");
    }

    /* renamed from: g */
    public static boolean m1408g() {
        String a = m1415a();
        return "EmotionUI 3".equals(a) || a.contains("EmotionUI_3.1");
    }

    /* renamed from: h */
    public static boolean m1407h() {
        return m1409f() || m1408g();
    }

    /* renamed from: i */
    public static boolean m1406i() {
        return m1413b().toLowerCase().contains("flyme");
    }

    /* renamed from: j */
    public static boolean m1405j() {
        int i;
        String c = m1412c();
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

    /* renamed from: k */
    public static boolean m1404k() {
        return !TextUtils.isEmpty(m1414a("ro.miui.ui.version.name", ""));
    }

    /* renamed from: l */
    public static boolean m1403l() {
        String d = m1411d();
        if (!d.isEmpty()) {
            try {
                return Integer.valueOf(d.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m1414a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
