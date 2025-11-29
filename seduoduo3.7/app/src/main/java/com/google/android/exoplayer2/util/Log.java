package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.net.UnknownHostException;

/* loaded from: classes.dex */
public final class Log {

    /* renamed from: a */
    public static int f19484a = 0;

    /* renamed from: b */
    public static boolean f19485b = true;

    /* renamed from: a */
    public static void m25600a(String str, String str2) {
        if (f19484a == 0) {
            android.util.Log.d(str, str2);
        }
    }

    /* renamed from: b */
    public static void m25595b(String str, String str2, @Nullable Throwable th) {
        m25592d(str, m25598a(str2, th));
    }

    /* renamed from: c */
    public static void m25593c(String str, String str2) {
        if (f19484a <= 1) {
            android.util.Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m25592d(String str, String str2) {
        if (f19484a <= 2) {
            android.util.Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m25596b(String str, String str2) {
        if (f19484a <= 3) {
            android.util.Log.e(str, str2);
        }
    }

    /* renamed from: a */
    public static void m25599a(String str, String str2, @Nullable Throwable th) {
        m25596b(str, m25598a(str2, th));
    }

    @Nullable
    /* renamed from: a */
    public static String m25597a(@Nullable Throwable th) {
        if (th == null) {
            return null;
        }
        if (m25594b(th)) {
            return "UnknownHostException (no network)";
        }
        if (!f19485b) {
            return th.getMessage();
        }
        return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    /* renamed from: b */
    public static boolean m25594b(@Nullable Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* renamed from: a */
    public static String m25598a(String str, @Nullable Throwable th) {
        String a = m25597a(th);
        if (TextUtils.isEmpty(a)) {
            return str;
        }
        String valueOf = String.valueOf(str);
        String replace = a.replace("\n", "\n  ");
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 4 + String.valueOf(replace).length());
        sb.append(valueOf);
        sb.append("\n  ");
        sb.append(replace);
        sb.append('\n');
        return sb.toString();
    }
}
