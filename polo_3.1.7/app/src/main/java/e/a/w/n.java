package e.a.w;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: TimingInfo.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public final long f7854a;

    /* renamed from: b  reason: collision with root package name */
    public Long f7855b;

    public n(Long l, long j, Long l2) {
        this.f7854a = j;
        this.f7855b = l2;
    }

    public static n a(long j) {
        return new o(null, j, null);
    }

    public static n i() {
        return new n(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    public static n j() {
        return new o(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    public void a(String str) {
    }

    public void a(String str, long j) {
    }

    public void a(String str, n nVar) {
    }

    public Map<String, Number> b() {
        return Collections.emptyMap();
    }

    public final long c() {
        Long l = this.f7855b;
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    public final long d() {
        return this.f7854a;
    }

    public Map<String, List<n>> e() {
        return Collections.emptyMap();
    }

    @Deprecated
    public final double f() {
        Double g2 = g();
        if (g2 == null) {
            return -1.0d;
        }
        return g2.doubleValue();
    }

    public final Double g() {
        if (h()) {
            return Double.valueOf(a(this.f7854a, this.f7855b.longValue()));
        }
        return null;
    }

    public final boolean h() {
        return this.f7855b != null;
    }

    public final String toString() {
        return String.valueOf(f());
    }

    public static n a(long j, Long l) {
        return new p(null, j, l);
    }

    public static double a(long j, long j2) {
        double micros = TimeUnit.NANOSECONDS.toMicros(j2 - j);
        Double.isNaN(micros);
        return micros / 1000.0d;
    }

    public n a() {
        this.f7855b = Long.valueOf(System.nanoTime());
        return this;
    }
}
