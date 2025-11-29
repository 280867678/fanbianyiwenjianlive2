package com.amazonaws.util;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class TimingInfo {
    private final long a;
    private Long b;

    /* JADX INFO: Access modifiers changed from: protected */
    public TimingInfo(Long l, long j, Long l2) {
        this.a = j;
        this.b = l2;
    }

    public static TimingInfo a(long j) {
        return new TimingInfoFullSupport(null, j, null);
    }

    public static TimingInfo i() {
        return new TimingInfo(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    public static TimingInfo j() {
        return new TimingInfoFullSupport(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    public void a(String str) {
    }

    public void a(String str, long j) {
    }

    public void a(String str, TimingInfo timingInfo) {
    }

    public Map<String, Number> b() {
        return Collections.emptyMap();
    }

    public final long c() {
        Long l = this.b;
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    public final long d() {
        return this.a;
    }

    public Map<String, List<TimingInfo>> e() {
        return Collections.emptyMap();
    }

    @Deprecated
    public final double f() {
        Double g = g();
        if (g == null) {
            return -1.0d;
        }
        return g.doubleValue();
    }

    public final Double g() {
        if (h()) {
            return Double.valueOf(a(this.a, this.b.longValue()));
        }
        return null;
    }

    public final boolean h() {
        return this.b != null;
    }

    public final String toString() {
        return String.valueOf(f());
    }

    public static TimingInfo a(long j, Long l) {
        return new TimingInfoUnmodifiable(null, j, l);
    }

    public static double a(long j, long j2) {
        return TimeUnit.NANOSECONDS.toMicros(j2 - j) / 1000.0d;
    }

    public TimingInfo a() {
        this.b = Long.valueOf(System.nanoTime());
        return this;
    }
}
