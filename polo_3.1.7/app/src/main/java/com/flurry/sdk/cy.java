package com.flurry.sdk;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public final class cy {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1837a = false;

    /* renamed from: b  reason: collision with root package name */
    public static int f1838b = 5;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1839c = false;

    public static void a() {
        f1837a = true;
    }

    public static void b() {
        f1837a = false;
    }

    public static int c() {
        return f1838b;
    }

    public static void d(String str, String str2) {
        b(2, str, str2);
    }

    public static void e(String str, String str2) {
        b(5, str, str2);
    }

    public static void a(int i2) {
        f1838b = i2;
    }

    public static void b(int i2, String str, String str2, Throwable th) {
        b(i2, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    public static void c(int i2, String str, String str2) {
        if (!f1839c) {
            str = "FlurryAgent";
        }
        int i3 = 0;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        while (i3 < length) {
            int i4 = 4000 > length - i3 ? length : i3 + 4000;
            if (Log.println(i2, str, str2.substring(i3, i4)) > 0) {
                i3 = i4;
            } else {
                return;
            }
        }
    }

    public static void d(int i2, String str, String str2) {
        if (f1839c) {
            c(i2, str, str2);
        }
    }

    public static void a(boolean z) {
        f1839c = z;
    }

    public static void b(int i2, String str, String str2) {
        if (!f1837a && f1838b <= i2) {
            c(i2, str, str2);
        }
    }

    public static void a(String str, String str2) {
        b(3, str, str2);
    }

    public static void a(String str, String str2, Throwable th) {
        b(6, str, str2, th);
    }

    public static void b(String str, String str2) {
        b(6, str, str2);
    }

    public static void a(int i2, String str, String str2) {
        d(i2, str, str2);
    }

    public static void b(String str, String str2, Throwable th) {
        b(5, str, str2, th);
    }

    public static void c(String str, String str2) {
        b(4, str, str2);
    }

    public static void a(int i2, String str, String str2, Throwable th) {
        d(i2, str, str2 + '\n' + Log.getStackTraceString(th));
    }
}
