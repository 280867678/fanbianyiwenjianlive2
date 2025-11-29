package com.flurry.sdk;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: com.flurry.sdk.cy */
/* loaded from: classes.dex */
public final class C1150cy {

    /* renamed from: a */
    public static boolean f2619a = false;

    /* renamed from: b */
    public static int f2620b = 5;

    /* renamed from: c */
    public static boolean f2621c = false;

    /* renamed from: a */
    public static void m19611a() {
        f2619a = true;
    }

    /* renamed from: b */
    public static void m19604b() {
        f2619a = false;
    }

    /* renamed from: c */
    public static int m19599c() {
        return f2620b;
    }

    /* renamed from: d */
    public static void m19595d(String str, String str2) {
        m19603b(2, str, str2);
    }

    /* renamed from: e */
    public static void m19594e(String str, String str2) {
        m19603b(5, str, str2);
    }

    /* renamed from: a */
    public static void m19610a(int i) {
        f2620b = i;
    }

    /* renamed from: b */
    public static void m19602b(int i, String str, String str2, Throwable th) {
        m19603b(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* renamed from: c */
    public static void m19598c(int i, String str, String str2) {
        if (!f2621c) {
            str = "FlurryAgent";
        }
        int i2 = 0;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        while (i2 < length) {
            int i3 = 4000 > length - i2 ? length : i2 + 4000;
            if (Log.println(i, str, str2.substring(i2, i3)) > 0) {
                i2 = i3;
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    public static void m19596d(int i, String str, String str2) {
        if (f2621c) {
            m19598c(i, str, str2);
        }
    }

    /* renamed from: a */
    public static void m19605a(boolean z) {
        f2621c = z;
    }

    /* renamed from: b */
    public static void m19603b(int i, String str, String str2) {
        if (!f2619a && f2620b <= i) {
            m19598c(i, str, str2);
        }
    }

    /* renamed from: a */
    public static void m19607a(String str, String str2) {
        m19603b(3, str, str2);
    }

    /* renamed from: a */
    public static void m19606a(String str, String str2, Throwable th) {
        m19602b(6, str, str2, th);
    }

    /* renamed from: b */
    public static void m19601b(String str, String str2) {
        m19603b(6, str, str2);
    }

    /* renamed from: a */
    public static void m19609a(int i, String str, String str2) {
        m19596d(i, str, str2);
    }

    /* renamed from: b */
    public static void m19600b(String str, String str2, Throwable th) {
        m19602b(5, str, str2, th);
    }

    /* renamed from: c */
    public static void m19597c(String str, String str2) {
        m19603b(4, str, str2);
    }

    /* renamed from: a */
    public static void m19608a(int i, String str, String str2, Throwable th) {
        m19596d(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }
}
