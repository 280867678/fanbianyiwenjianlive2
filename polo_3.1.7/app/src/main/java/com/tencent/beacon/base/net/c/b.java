package com.tencent.beacon.base.net.c;

import android.text.TextUtils;

/* compiled from: Constant.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f6047a = "https://otheve.beacon.qq.com/analytics/upload";

    /* renamed from: b  reason: collision with root package name */
    public static String f6048b = "https://othstr.beacon.qq.com/analytics/upload";

    /* renamed from: c  reason: collision with root package name */
    public static String f6049c = "oth.eve.mdt.qq.com";

    /* renamed from: d  reason: collision with root package name */
    public static String f6050d = "oth.str.mdt.qq.com";

    /* renamed from: e  reason: collision with root package name */
    public static boolean f6051e = false;

    public static String a(String str) {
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

    public static void b(String str) {
        if (!TextUtils.isEmpty(str) && !f6051e) {
            f6049c = str;
        }
    }

    public static void c(String str) {
        if (!TextUtils.isEmpty(str) && !f6051e) {
            f6047a = str;
        }
    }

    public static void d(String str) {
        if (!TextUtils.isEmpty(str) && !f6051e) {
            f6050d = str;
        }
    }

    public static void e(String str) {
        if (!TextUtils.isEmpty(str) && !f6051e) {
            f6048b = str;
        }
    }

    public static String b(boolean z) {
        return z ? f6050d : f6048b;
    }

    public static String a(boolean z) {
        return z ? f6049c : f6047a;
    }

    public static void a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            f6050d = str;
            f6048b = f6048b.replace("othstr.beacon.qq.com", str);
            f6051e = true;
        }
        if (!TextUtils.isEmpty(str2)) {
            f6049c = str2;
            f6047a = f6047a.replace("otheve.beacon.qq.com", str2);
            f6051e = true;
        }
    }
}
