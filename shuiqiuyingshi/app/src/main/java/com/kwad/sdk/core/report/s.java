package com.kwad.sdk.core.report;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* loaded from: classes6.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    private static String f3399a = f();

    /* renamed from: b  reason: collision with root package name */
    private static long f3400b = 0;
    private static Context c;

    public static String a() {
        com.kwad.sdk.core.d.b.a("ReportIdManager", ">> updateSessionId");
        String f = f();
        f3399a = f;
        return f;
    }

    public static void a(Context context) {
        c = context;
    }

    private static boolean a(Context context, long j) {
        if (context != null) {
            SharedPreferences.Editor edit = context.getSharedPreferences("ksadsdk_seq", 0).edit();
            edit.putLong("seq", j);
            return edit.commit();
        }
        return false;
    }

    private static long b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_seq", 0)) == null) {
            return 0L;
        }
        return sharedPreferences.getLong("seq", 1L);
    }

    public static String b() {
        return f3399a;
    }

    private static boolean b(Context context, long j) {
        if (context != null) {
            SharedPreferences.Editor edit = context.getSharedPreferences("ksadsdk_mplogseq", 0).edit();
            edit.putLong("seq", j);
            return edit.commit();
        }
        return false;
    }

    public static long c() {
        long b2 = b(c);
        a(c, 1 + b2);
        return b2;
    }

    private static long c(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_mplogseq", 0)) == null) {
            return 0L;
        }
        return sharedPreferences.getLong("seq", 1L);
    }

    public static synchronized long d() {
        long c2;
        synchronized (s.class) {
            c2 = c(c);
            b(c, 1 + c2);
        }
        return c2;
    }

    public static long e() {
        return f3400b;
    }

    private static String f() {
        return UUID.randomUUID().toString();
    }
}
