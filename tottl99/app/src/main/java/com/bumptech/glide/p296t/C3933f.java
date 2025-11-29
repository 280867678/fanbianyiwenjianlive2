package com.bumptech.glide.p296t;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.SystemClock;

/* renamed from: com.bumptech.glide.t.f */
/* loaded from: classes.dex */
public final class C3933f {

    /* renamed from: a */
    private static final double f14958a;

    static {
        double d = 1.0d;
        if (Build.VERSION.SDK_INT >= 17) {
            d = 1.0d / Math.pow(10.0d, 6.0d);
        }
        f14958a = d;
    }

    /* renamed from: a */
    public static double m17422a(long j) {
        return (m17423b() - j) * f14958a;
    }

    @TargetApi(17)
    /* renamed from: b */
    public static long m17423b() {
        return Build.VERSION.SDK_INT >= 17 ? SystemClock.elapsedRealtimeNanos() : SystemClock.uptimeMillis();
    }
}
