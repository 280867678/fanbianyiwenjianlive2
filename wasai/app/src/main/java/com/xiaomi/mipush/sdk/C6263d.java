package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.mipush.sdk.d */
/* loaded from: classes2.dex */
public class C6263d {

    /* renamed from: a */
    private static long f23905a = 0;

    /* renamed from: b */
    private static volatile boolean f23906b = false;

    /* renamed from: a */
    public static void m2876a(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m2877a()) {
            long j = f23905a;
            if (j <= 0 || j + 300000 <= elapsedRealtime) {
                f23905a = elapsedRealtime;
                m2875b(context);
            }
        }
    }

    /* renamed from: a */
    public static boolean m2877a() {
        return f23906b;
    }

    /* renamed from: b */
    private static void m2875b(Context context) {
        AbstractC6216a c = C6237as.m2930a(context).m2920c(EnumC6236ar.ASSEMBLE_PUSH_FTOS);
        if (c != null) {
            AbstractC6188c.m3173a("ASSEMBLE_PUSH :  register fun touch os when network change!");
            c.mo2931a();
        }
    }
}
