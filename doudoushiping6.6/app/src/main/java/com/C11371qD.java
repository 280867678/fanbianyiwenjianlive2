package com;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* compiled from: ۖۢۖۖۢۖۢۖۢۖۢۖۢۖۢۖۖۖۢۖۢۖۖۖۢۖۢۖۖۢ */
/* renamed from: com.qD */
/* loaded from: classes6.dex */
public final class C11371qD {

    /* renamed from: a */
    public static final double f38927a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: a */
    public static double m33716a(long j) {
        double elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() - j;
        double d = f38927a;
        Double.isNaN(elapsedRealtimeNanos);
        return elapsedRealtimeNanos * d;
    }

    @TargetApi(17)
    /* renamed from: a */
    public static long m33717a() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
