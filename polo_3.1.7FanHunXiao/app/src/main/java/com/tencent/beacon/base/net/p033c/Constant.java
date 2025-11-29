package com.tencent.beacon.base.net.p033c;

import android.text.TextUtils;

/* renamed from: com.tencent.beacon.base.net.c.b */
/* loaded from: classes2.dex */
public final class Constant {

    /* renamed from: a */
    public static String f9957a = "https://otheve.beacon.qq.com/analytics/upload";

    /* renamed from: b */
    public static String f9958b = "https://othstr.beacon.qq.com/analytics/upload";

    /* renamed from: c */
    public static String f9959c = "oth.eve.mdt.qq.com";

    /* renamed from: d */
    public static String f9960d = "oth.str.mdt.qq.com";

    /* renamed from: e */
    public static boolean f9961e = false;

    /* renamed from: a */
    public static String m12796a(String str) {
        if (str == null || "".equals(str)) {
            return "";
        }
        String str2 = str.contains("https") ? "https://" : "http://";
        int indexOf = str.indexOf(str2);
        if (indexOf == -1) {
            return str;
        }
        String substring = str.substring(indexOf + str2.length(), str.indexOf("/", str2.length()));
        int indexOf2 = substring.indexOf(":");
        return indexOf2 != -1 ? substring.substring(0, indexOf2) : substring;
    }

    /* renamed from: b */
    public static void m12793b(String str) {
        if (!TextUtils.isEmpty(str) && !f9961e) {
            f9959c = str;
        }
    }

    /* renamed from: c */
    public static void m12791c(String str) {
        if (!TextUtils.isEmpty(str) && !f9961e) {
            f9957a = str;
        }
    }

    /* renamed from: d */
    public static void m12790d(String str) {
        if (!TextUtils.isEmpty(str) && !f9961e) {
            f9960d = str;
        }
    }

    /* renamed from: e */
    public static void m12789e(String str) {
        if (!TextUtils.isEmpty(str) && !f9961e) {
            f9958b = str;
        }
    }

    /* renamed from: b */
    public static String m12792b(boolean z) {
        return z ? f9960d : f9958b;
    }

    /* renamed from: a */
    public static String m12794a(boolean z) {
        return z ? f9959c : f9957a;
    }

    /* renamed from: a */
    public static void m12795a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            f9960d = str;
            f9958b = f9958b.replace("othstr.beacon.qq.com", str);
            f9961e = true;
        }
        if (!TextUtils.isEmpty(str2)) {
            f9959c = str2;
            f9957a = f9957a.replace("otheve.beacon.qq.com", str2);
            f9961e = true;
        }
    }
}
