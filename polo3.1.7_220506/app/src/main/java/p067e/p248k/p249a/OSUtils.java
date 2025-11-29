package p067e.p248k.p249a;

import android.text.TextUtils;

/* renamed from: e.k.a.l */
/* loaded from: classes.dex */
public class OSUtils {
    /* renamed from: a */
    public static String m5021a() {
        return m5016e() ? m5020a("ro.build.version.emui", "") : "";
    }

    /* renamed from: b */
    public static String m5019b() {
        return m5020a("ro.build.display.id", "");
    }

    /* renamed from: c */
    public static String m5018c() {
        return m5012i() ? m5020a("ro.build.display.id", "") : "";
    }

    /* renamed from: d */
    public static String m5017d() {
        return m5010k() ? m5020a("ro.miui.ui.version.name", "") : "";
    }

    /* renamed from: e */
    public static boolean m5016e() {
        return !TextUtils.isEmpty(m5020a("ro.build.version.emui", ""));
    }

    /* renamed from: f */
    public static boolean m5015f() {
        return m5021a().contains("EmotionUI_3.0");
    }

    /* renamed from: g */
    public static boolean m5014g() {
        String a = m5021a();
        return "EmotionUI 3".equals(a) || a.contains("EmotionUI_3.1");
    }

    /* renamed from: h */
    public static boolean m5013h() {
        return m5015f() || m5014g();
    }

    /* renamed from: i */
    public static boolean m5012i() {
        return m5019b().toLowerCase().contains("flyme");
    }

    /* renamed from: j */
    public static boolean m5011j() {
        int i;
        String c = m5018c();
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
    public static boolean m5010k() {
        return !TextUtils.isEmpty(m5020a("ro.miui.ui.version.name", ""));
    }

    /* renamed from: l */
    public static boolean m5009l() {
        String d = m5017d();
        if (!d.isEmpty()) {
            try {
                return Integer.valueOf(d.substring(1)).intValue() >= 6;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m5020a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
