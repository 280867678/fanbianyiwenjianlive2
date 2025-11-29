package p067e.p068a.p076p;

/* renamed from: e.a.p.b */
/* loaded from: classes.dex */
public abstract class ByteThroughputProvider {

    /* renamed from: a */
    public long f11867a;

    /* renamed from: b */
    public int f11868b;

    /* renamed from: c */
    public final ThroughputMetricType f11869c;

    public ByteThroughputProvider(ThroughputMetricType kVar) {
        this.f11869c = kVar;
    }

    /* renamed from: a */
    public int m10780a() {
        return this.f11868b;
    }

    /* renamed from: b */
    public long m10778b() {
        return this.f11867a;
    }

    /* renamed from: c */
    public String m10777c() {
        return super.toString();
    }

    /* renamed from: d */
    public void m10776d() {
        this.f11868b = 0;
        this.f11867a = 0L;
    }

    public String toString() {
        return String.format("providerId=%s, throughputType=%s, byteCount=%d, duration=%d", m10777c(), this.f11869c, Integer.valueOf(this.f11868b), Long.valueOf(this.f11867a));
    }

    /* renamed from: a */
    public void mo10779a(int i, long j) {
        this.f11868b += i;
        this.f11867a += System.nanoTime() - j;
    }
}
