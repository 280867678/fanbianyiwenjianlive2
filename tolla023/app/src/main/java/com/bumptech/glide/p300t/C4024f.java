package com.bumptech.glide.p300t;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.SystemClock;

/* renamed from: com.bumptech.glide.t.f */
/* loaded from: classes.dex */
public final class C4024f {

    /* renamed from: a */
    private static final double f15137a;

    static {
        double d = 1.0d;
        if (Build.VERSION.SDK_INT >= 17) {
            d = 1.0d / Math.pow(10.0d, 6.0d);
        }
        f15137a = d;
    }

    /* renamed from: a */
    public static double m13889a(long j) {
        return (m13888b() - j) * f15137a;
    }

    @TargetApi(17)
    /* renamed from: b */
    public static long m13888b() {
        return Build.VERSION.SDK_INT >= 17 ? SystemClock.elapsedRealtimeNanos() : SystemClock.uptimeMillis();
    }
}
