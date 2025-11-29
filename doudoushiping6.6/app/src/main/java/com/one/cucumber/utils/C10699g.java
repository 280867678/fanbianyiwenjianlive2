package com.one.cucumber.utils;

import android.os.Build;
import com.youdao.sdk.app.C17324e;

/* renamed from: com.one.cucumber.utils.g */
/* loaded from: classes4.dex */
public class C10699g {
    /* renamed from: a */
    public static String m36211a() {
        return Build.BRAND;
    }

    /* renamed from: b */
    public static boolean m36210b() {
        return m36211a().toLowerCase().equals("xiaomi");
    }

    /* renamed from: c */
    public static boolean m36209c() {
        return m36211a().toLowerCase().equals("onePlus");
    }

    /* renamed from: d */
    public static boolean m36208d() {
        return m36211a().toLowerCase().equals("htc");
    }

    /* renamed from: e */
    public static boolean m36207e() {
        return m36211a().toLowerCase().equals("honor") || m36211a().toLowerCase().equals("huawei");
    }

    /* renamed from: f */
    public static boolean m36206f() {
        return m36211a().toLowerCase().equals("smartisan");
    }

    /* renamed from: g */
    public static boolean m36205g() {
        return m36211a().toLowerCase().equals("meizu");
    }

    /* renamed from: h */
    public static boolean m36204h() {
        return m36211a().toLowerCase().equals("samsung");
    }

    /* renamed from: i */
    public static boolean m36203i() {
        return m36211a().toLowerCase().equals("vivo");
    }

    /* renamed from: j */
    public static boolean m36202j() {
        return m36211a().toLowerCase().equals(C17324e.f55076a);
    }

    /* renamed from: k */
    public static boolean m36201k() {
        return m36211a().toLowerCase().equals("sony");
    }

    /* renamed from: l */
    public static boolean m36200l() {
        return m36211a().toLowerCase().equals("gionee");
    }

    /* renamed from: m */
    public static boolean m36199m() {
        return m36211a().toLowerCase().equals("lenovo") || m36211a().toLowerCase().equals("zuk");
    }

    /* renamed from: n */
    public static boolean m36198n() {
        return m36211a().toLowerCase().equals("coolpad");
    }

    /* renamed from: o */
    public static boolean m36197o() {
        return m36211a().toLowerCase().equals("nubia");
    }

    /* renamed from: p */
    public static boolean m36196p() {
        return m36211a().toLowerCase().equals("nokia");
    }
}
