package com.amazonaws.util;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class TimingInfo {

    /* renamed from: a */
    static final int f9205a = -1;

    /* renamed from: b */
    private static final double f9206b = 1000.0d;

    /* renamed from: c */
    private final Long f9207c;

    /* renamed from: d */
    private final long f9208d;

    /* renamed from: e */
    private Long f9209e;

    /* renamed from: a */
    public TimingInfo mo61864a(String str) {
        return null;
    }

    /* renamed from: a */
    public TimingInfo mo61863a(String str, int i) {
        return null;
    }

    /* renamed from: a */
    public void mo61862a(String str, long j) {
    }

    /* renamed from: a */
    public void mo61861a(String str, TimingInfo timingInfo) {
    }

    /* renamed from: b */
    public TimingInfo mo61860b(String str) {
        return null;
    }

    /* renamed from: c */
    public List<TimingInfo> mo61859c(String str) {
        return null;
    }

    /* renamed from: d */
    public Number mo61858d(String str) {
        return null;
    }

    /* renamed from: e */
    public void mo61857e(String str) {
    }

    /* renamed from: a */
    public static TimingInfo m61886a() {
        return new TimingInfo(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    /* renamed from: b */
    public static TimingInfo m61880b() {
        return new TimingInfoFullSupport(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    /* renamed from: a */
    public static TimingInfo m61885a(long j) {
        return new TimingInfoFullSupport(null, j, null);
    }

    /* renamed from: a */
    public static TimingInfo m61884a(long j, long j2) {
        return new TimingInfoFullSupport(null, j, Long.valueOf(j2));
    }

    /* renamed from: a */
    public static TimingInfo m61883a(long j, long j2, long j3) {
        return new TimingInfoFullSupport(Long.valueOf(j), j2, Long.valueOf(j3));
    }

    /* renamed from: a */
    public static TimingInfo m61881a(long j, Long l) {
        return new TimingInfoUnmodifiable(null, j, l);
    }

    /* renamed from: a */
    public static TimingInfo m61882a(long j, long j2, Long l) {
        return new TimingInfoUnmodifiable(Long.valueOf(j), j2, l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TimingInfo(Long l, long j, Long l2) {
        this.f9207c = l;
        this.f9208d = j;
        this.f9209e = l2;
    }

    @Deprecated
    /* renamed from: c */
    public final long m61878c() {
        if (m61865p()) {
            return this.f9207c.longValue();
        }
        return TimeUnit.NANOSECONDS.toMillis(this.f9208d);
    }

    @Deprecated
    /* renamed from: d */
    public final long m61877d() {
        Long e = m61876e();
        if (e == null) {
            return -1L;
        }
        return e.longValue();
    }

    /* renamed from: e */
    public final Long m61876e() {
        return this.f9207c;
    }

    /* renamed from: f */
    public final long m61875f() {
        return this.f9208d;
    }

    @Deprecated
    /* renamed from: g */
    public final long m61874g() {
        return m61873h();
    }

    @Deprecated
    /* renamed from: h */
    public final long m61873h() {
        Long i = m61872i();
        if (i == null) {
            return -1L;
        }
        return i.longValue();
    }

    /* renamed from: i */
    public final Long m61872i() {
        if (!m61865p() || !m61866o()) {
            return null;
        }
        return Long.valueOf(this.f9207c.longValue() + TimeUnit.NANOSECONDS.toMillis(this.f9209e.longValue() - this.f9208d));
    }

    /* renamed from: j */
    public final long m61871j() {
        Long l = this.f9209e;
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    /* renamed from: k */
    public final Long m61870k() {
        return this.f9209e;
    }

    @Deprecated
    /* renamed from: l */
    public final double m61869l() {
        Double m = m61868m();
        if (m == null) {
            return -1.0d;
        }
        return m.doubleValue();
    }

    /* renamed from: m */
    public final Double m61868m() {
        if (m61866o()) {
            return Double.valueOf(m61879b(this.f9208d, this.f9209e.longValue()));
        }
        return null;
    }

    /* renamed from: b */
    public static double m61879b(long j, long j2) {
        double micros = TimeUnit.NANOSECONDS.toMicros(j2 - j);
        Double.isNaN(micros);
        return micros / f9206b;
    }

    @Deprecated
    /* renamed from: n */
    public final long m61867n() {
        Double m = m61868m();
        if (m == null) {
            return -1L;
        }
        return m.longValue();
    }

    /* renamed from: o */
    public final boolean m61866o() {
        return this.f9209e != null;
    }

    /* renamed from: p */
    public final boolean m61865p() {
        return this.f9207c != null;
    }

    public final String toString() {
        return String.valueOf(m61869l());
    }

    @Deprecated
    /* renamed from: b */
    public void mo61854b(long j) {
        this.f9209e = Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j));
    }

    /* renamed from: c */
    public void mo61853c(long j) {
        this.f9209e = Long.valueOf(j);
    }

    /* renamed from: q */
    public TimingInfo mo61852q() {
        this.f9209e = Long.valueOf(System.nanoTime());
        return this;
    }

    /* renamed from: r */
    public Map<String, List<TimingInfo>> mo61856r() {
        return Collections.emptyMap();
    }

    /* renamed from: s */
    public Map<String, Number> mo61855s() {
        return Collections.emptyMap();
    }
}
