package p067e.p068a.p097w;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: e.a.w.n */
/* loaded from: classes.dex */
public class TimingInfo {

    /* renamed from: a */
    public final long f12096a;

    /* renamed from: b */
    public Long f12097b;

    public TimingInfo(Long l, long j, Long l2) {
        this.f12096a = j;
        this.f12097b = l2;
    }

    /* renamed from: a */
    public static TimingInfo m10464a(long j) {
        return new TimingInfoFullSupport(null, j, null);
    }

    /* renamed from: i */
    public static TimingInfo m10456i() {
        return new TimingInfo(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    /* renamed from: j */
    public static TimingInfo m10455j() {
        return new TimingInfoFullSupport(Long.valueOf(System.currentTimeMillis()), System.nanoTime(), null);
    }

    /* renamed from: a */
    public void mo10454a(String str) {
    }

    /* renamed from: a */
    public void mo10453a(String str, long j) {
    }

    /* renamed from: a */
    public void mo10452a(String str, TimingInfo nVar) {
    }

    /* renamed from: b */
    public Map<String, Number> mo10451b() {
        return Collections.emptyMap();
    }

    /* renamed from: c */
    public final long m10461c() {
        Long l = this.f12097b;
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    /* renamed from: d */
    public final long m10460d() {
        return this.f12096a;
    }

    /* renamed from: e */
    public Map<String, List<TimingInfo>> mo10449e() {
        return Collections.emptyMap();
    }

    @Deprecated
    /* renamed from: f */
    public final double m10459f() {
        Double g = m10458g();
        if (g == null) {
            return -1.0d;
        }
        return g.doubleValue();
    }

    /* renamed from: g */
    public final Double m10458g() {
        if (m10457h()) {
            return Double.valueOf(m10463a(this.f12096a, this.f12097b.longValue()));
        }
        return null;
    }

    /* renamed from: h */
    public final boolean m10457h() {
        return this.f12097b != null;
    }

    public final String toString() {
        return String.valueOf(m10459f());
    }

    /* renamed from: a */
    public static TimingInfo m10462a(long j, Long l) {
        return new TimingInfoUnmodifiable(null, j, l);
    }

    /* renamed from: a */
    public static double m10463a(long j, long j2) {
        double micros = TimeUnit.NANOSECONDS.toMicros(j2 - j);
        Double.isNaN(micros);
        return micros / 1000.0d;
    }

    /* renamed from: a */
    public TimingInfo mo10448a() {
        this.f12097b = Long.valueOf(System.nanoTime());
        return this;
    }
}
