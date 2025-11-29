package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.mipush.sdk.b */
/* loaded from: classes3.dex */
public class C16719b {

    /* renamed from: a */
    private static volatile boolean f52547a;

    /* renamed from: b */
    private static long f52548b;

    /* renamed from: a */
    public static void m21729a(Context context, String str) {
        C16720ba.m21720a(context, EnumC16739e.ASSEMBLE_PUSH_COS, str);
    }

    /* renamed from: a */
    public static void m21728a(Intent intent) {
        C16720ba.m21718a(intent);
    }

    /* renamed from: a */
    public static synchronized void m21727a(boolean z) {
        synchronized (C16719b.class) {
            f52547a = z;
        }
    }

    /* renamed from: a */
    public static boolean m21731a() {
        return f52547a;
    }

    /* renamed from: a */
    public static boolean m21730a(Context context) {
        return C16720ba.m21713b(context);
    }

    /* renamed from: b */
    public static void m21726b(Context context) {
        AbstractC16690a c = C16716ax.m21743a(context).m21733c(EnumC16739e.ASSEMBLE_PUSH_COS);
        if (c != null) {
            AbstractC16662c.m22023a("ASSEMBLE_PUSH :  register cos when network change!");
            c.mo21744a();
        }
    }

    /* renamed from: b */
    public static void m21725b(Context context, String str) {
    }

    /* renamed from: c */
    public static void m21724c(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m21731a()) {
            long j = f52548b;
            if (j <= 0 || j + C16737c.f52584N <= elapsedRealtime) {
                f52548b = elapsedRealtime;
                m21726b(context);
            }
        }
    }

    /* renamed from: c */
    public static void m21723c(Context context, String str) {
    }
}
