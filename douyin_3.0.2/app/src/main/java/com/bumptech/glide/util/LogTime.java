package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.SystemClock;

/* renamed from: com.bumptech.glide.util.g */
/* loaded from: classes.dex */
public final class LogTime {

    /* renamed from: a */
    private static final double f12610a;

    static {
        double d = 1.0d;
        if (Build.VERSION.SDK_INT >= 17) {
            d = 1.0d / Math.pow(10.0d, 6.0d);
        }
        f12610a = d;
    }

    private LogTime() {
    }

    @TargetApi(17)
    /* renamed from: a */
    public static long m24208a() {
        if (Build.VERSION.SDK_INT >= 17) {
            return SystemClock.elapsedRealtimeNanos();
        }
        return SystemClock.uptimeMillis();
    }

    /* renamed from: a */
    public static double m24207a(long j) {
        return (m24208a() - j) * f12610a;
    }
}
