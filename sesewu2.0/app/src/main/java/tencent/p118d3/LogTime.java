package tencent.p118d3;

import android.os.SystemClock;

/* renamed from: tencent.d3.f */
/* loaded from: classes.dex */
public final class LogTime {

    /* renamed from: a */
    public static final double f7201a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: b */
    public static final /* synthetic */ int f7202b = 0;

    /* renamed from: a */
    public static double m9262a(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) * f7201a;
    }
}
