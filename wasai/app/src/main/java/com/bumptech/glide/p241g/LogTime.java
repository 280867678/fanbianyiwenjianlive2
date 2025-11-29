package com.bumptech.glide.p241g;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.SystemClock;

/* renamed from: com.bumptech.glide.g.f */
/* loaded from: classes.dex */
public final class LogTime {

    /* renamed from: a */
    private static final double f13652a;

    static {
        double d = 1.0d;
        if (Build.VERSION.SDK_INT >= 17) {
            d = 1.0d / Math.pow(10.0d, 6.0d);
        }
        f13652a = d;
    }

    @TargetApi(17)
    /* renamed from: a */
    public static long m11226a() {
        if (Build.VERSION.SDK_INT >= 17) {
            return SystemClock.elapsedRealtimeNanos();
        }
        return SystemClock.uptimeMillis();
    }

    /* renamed from: a */
    public static double m11225a(long j) {
        return (m11226a() - j) * f13652a;
    }
}
