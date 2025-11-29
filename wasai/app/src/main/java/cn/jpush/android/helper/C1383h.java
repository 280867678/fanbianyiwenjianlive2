package cn.jpush.android.helper;

import android.os.Build;
import android.text.TextUtils;

/* renamed from: cn.jpush.android.helper.h */
/* loaded from: classes.dex */
public class C1383h {

    /* renamed from: a */
    private static String f6796a = "";

    /* renamed from: b */
    private static String f6797b = "";

    /* renamed from: c */
    private static String f6798c = "";

    /* renamed from: d */
    private static String f6799d = "";

    /* renamed from: e */
    private static String f6800e = "";

    /* renamed from: f */
    private static String f6801f = "";

    /* renamed from: g */
    private static String f6802g = "";

    /* renamed from: h */
    private static String f6803h = "";

    /* renamed from: a */
    public static String m18349a() {
        try {
            String lowerCase = Build.MANUFACTURER.toLowerCase();
            if (!lowerCase.contains("huawei") && !lowerCase.contains("honor")) {
                if (lowerCase.contains("xiaomi")) {
                    return m18343f();
                }
                if (lowerCase.contains("meizu")) {
                    return m18347b();
                }
                if (!lowerCase.contains("oppo") && !lowerCase.contains("realme")) {
                    return lowerCase.contains("vivo") ? m18345d() : lowerCase.contains("oneplus") ? m18342g() : lowerCase.contains("samsung") ? m18341h() : lowerCase.contains("meitu") ? m18340i() : "";
                }
                return m18344e();
            }
            return m18346c();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m18348a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            Logger.m18392i("RomVersionHelper", "get " + str + " version is:" + str2);
            return str2;
        } catch (Throwable th) {
            Logger.m18396e("RomVersionHelper", " get " + str + "wrong error:" + th.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static String m18347b() {
        if (!TextUtils.isEmpty(f6801f)) {
            return f6801f;
        }
        f6801f = m18348a("ro.build.display.id");
        return f6801f;
    }

    /* renamed from: c */
    private static String m18346c() {
        if (!TextUtils.isEmpty(f6796a)) {
            return f6796a;
        }
        f6796a = m18348a("ro.build.version.emui");
        return f6796a;
    }

    /* renamed from: d */
    private static String m18345d() {
        if (!TextUtils.isEmpty(f6798c)) {
            return f6798c;
        }
        f6798c = m18348a("ro.vivo.os.build.display.id");
        return f6798c;
    }

    /* renamed from: e */
    private static String m18344e() {
        if (!TextUtils.isEmpty(f6797b)) {
            return f6797b;
        }
        f6797b = "OPPO_" + m18348a("ro.build.version.opporom");
        return f6797b;
    }

    /* renamed from: f */
    private static String m18343f() {
        if (!TextUtils.isEmpty(f6800e)) {
            return f6800e;
        }
        f6800e = "MIUI_" + m18348a("ro.miui.ui.version.name");
        return f6800e;
    }

    /* renamed from: g */
    private static String m18342g() {
        if (!TextUtils.isEmpty(f6799d)) {
            return f6799d;
        }
        f6799d = m18348a("ro.rom.version");
        if (TextUtils.isEmpty(f6799d)) {
            f6799d = "OXYGEN_" + m18348a("ro.oxygen.version");
        }
        if (!TextUtils.isEmpty(f6799d) && !f6799d.startsWith("Hydrogen") && !f6799d.startsWith("OXYGEN_")) {
            f6799d = "ONEPLUS_" + f6799d;
        }
        Logger.m18398d("RomVersionHelper", "getOnePlusVersion = " + f6799d);
        return f6799d;
    }

    /* renamed from: h */
    private static String m18341h() {
        String str;
        if (!TextUtils.isEmpty(f6802g)) {
            return f6802g;
        }
        String a = m18348a("ro.build.version.sem");
        if ("2601".equals(a)) {
            str = "SAMSUNG_EXUI_9.0";
        } else if ("2801".equals(a)) {
            str = "SAMSUNG_ONEUI_1.0";
        } else if ("2802".equals(a)) {
            str = "SAMSUNG_ONEUI_1.x";
        } else if ("2803".equals(a)) {
            str = "SAMSUNG_ONEUI_1.5";
        } else if ("2901".equals(a)) {
            str = "SAMSUNG_ONEUI_2.0";
        } else {
            if ("2902".equals(a)) {
                str = "SAMSUNG_ONEUI_2.1";
            }
            return f6802g;
        }
        f6802g = str;
        return f6802g;
    }

    /* renamed from: i */
    private static String m18340i() {
        if (!TextUtils.isEmpty(f6803h)) {
            return f6803h;
        }
        f6803h = "MEIOS_" + m18348a("ro.build.version.meios");
        return f6803h;
    }
}
