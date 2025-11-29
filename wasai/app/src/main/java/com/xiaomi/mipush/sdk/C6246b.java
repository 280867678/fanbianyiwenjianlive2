package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.mipush.sdk.b */
/* loaded from: classes2.dex */
public class C6246b {

    /* renamed from: a */
    private static volatile boolean f23885a = false;

    /* renamed from: b */
    private static long f23886b;

    /* renamed from: a */
    public static void m2903a(Context context) {
        AbstractC6216a c = C6237as.m2930a(context).m2920c(EnumC6236ar.ASSEMBLE_PUSH_COS);
        if (c != null) {
            AbstractC6188c.m3173a("ASSEMBLE_PUSH :  register cos when network change!");
            c.mo2931a();
        }
    }

    /* renamed from: a */
    public static boolean m2904a() {
        return f23885a;
    }

    /* renamed from: b */
    public static void m2902b(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m2904a()) {
            long j = f23886b;
            if (j <= 0 || j + 300000 <= elapsedRealtime) {
                f23886b = elapsedRealtime;
                m2903a(context);
            }
        }
    }
}
