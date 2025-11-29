package cn.jiguang.p135y;

import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.AbstractC1230c;

/* renamed from: cn.jiguang.y.h */
/* loaded from: classes.dex */
public class C1289h {

    /* renamed from: a */
    private static String f6442a = "";

    /* renamed from: b */
    private static String f6443b = "";

    /* renamed from: c */
    private static String f6444c = "";

    /* renamed from: d */
    private static String f6445d = "";

    /* renamed from: e */
    private static String f6446e = "";

    /* renamed from: f */
    private static String f6447f = "";

    /* renamed from: a */
    public static String m18835a() {
        try {
            String lowerCase = AbstractC1230c.C1231a.f6271b.toLowerCase();
            if (lowerCase.contains("huawei")) {
                return m18833b();
            }
            if (lowerCase.contains("xiaomi")) {
                return m18829f();
            }
            if (lowerCase.contains("meizu")) {
                return m18830e();
            }
            if (!lowerCase.contains("oppo") && !lowerCase.contains("realme")) {
                return lowerCase.contains("vivo") ? m18832c() : lowerCase.contains("oneplus") ? m18828g() : "";
            }
            return m18831d();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m18834a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            C0972a.m20676d("JRomVersionHelper", "get " + str + " version is:" + str2);
            return str2;
        } catch (Throwable th) {
            C0972a.m20673g("JRomVersionHelper", " get " + str + "wrong error:" + th.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    private static String m18833b() {
        if (!TextUtils.isEmpty(f6442a)) {
            return f6442a;
        }
        f6442a = m18834a("ro.build.version.emui");
        return f6442a;
    }

    /* renamed from: c */
    private static String m18832c() {
        if (!TextUtils.isEmpty(f6444c)) {
            return f6444c;
        }
        f6444c = m18834a("ro.vivo.os.build.display.id");
        return f6444c;
    }

    /* renamed from: d */
    private static String m18831d() {
        if (!TextUtils.isEmpty(f6443b)) {
            return f6443b;
        }
        f6443b = m18834a("ro.build.version.opporom");
        return f6443b;
    }

    /* renamed from: e */
    private static String m18830e() {
        if (!TextUtils.isEmpty(f6447f)) {
            return f6447f;
        }
        f6447f = m18834a("ro.build.display.id");
        return f6447f;
    }

    /* renamed from: f */
    private static String m18829f() {
        if (!TextUtils.isEmpty(f6446e)) {
            return f6446e;
        }
        f6446e = m18834a("ro.miui.ui.version.name");
        return f6446e;
    }

    /* renamed from: g */
    private static String m18828g() {
        if (!TextUtils.isEmpty(f6445d)) {
            return f6445d;
        }
        f6445d = m18834a("ro.rom.version");
        return f6445d;
    }
}
