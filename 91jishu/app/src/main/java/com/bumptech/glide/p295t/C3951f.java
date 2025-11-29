package com.bumptech.glide.p295t;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.SystemClock;

/* renamed from: com.bumptech.glide.t.f */
/* loaded from: classes.dex */
public final class C3951f {

    /* renamed from: a */
    private static final double f14964a;

    static {
        double d = 1.0d;
        if (Build.VERSION.SDK_INT >= 17) {
            d = 1.0d / Math.pow(10.0d, 6.0d);
        }
        f14964a = d;
    }

    /* renamed from: a */
    public static double m12978a(long j) {
        return (m12977b() - j) * f14964a;
    }

    @TargetApi(17)
    /* renamed from: b */
    public static long m12977b() {
        return Build.VERSION.SDK_INT >= 17 ? SystemClock.elapsedRealtimeNanos() : SystemClock.uptimeMillis();
    }
}
