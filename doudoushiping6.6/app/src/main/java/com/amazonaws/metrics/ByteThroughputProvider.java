package com.amazonaws.metrics;

/* loaded from: classes2.dex */
public abstract class ByteThroughputProvider {

    /* renamed from: a */
    private long f6450a;

    /* renamed from: b */
    private int f6451b;

    /* renamed from: c */
    private final ThroughputMetricType f6452c;

    /* JADX INFO: Access modifiers changed from: protected */
    public ByteThroughputProvider(ThroughputMetricType throughputMetricType) {
        this.f6452c = throughputMetricType;
    }

    /* renamed from: c */
    public ThroughputMetricType m65823c() {
        return this.f6452c;
    }

    /* renamed from: d */
    public int m65822d() {
        return this.f6451b;
    }

    /* renamed from: e */
    public long m65821e() {
        return this.f6450a;
    }

    /* renamed from: f */
    public String m65820f() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo65824a(int i, long j) {
        this.f6451b += i;
        this.f6450a += System.nanoTime() - j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m65819g() {
        this.f6451b = 0;
        this.f6450a = 0L;
    }

    public String toString() {
        return String.format("providerId=%s, throughputType=%s, byteCount=%d, duration=%d", m65820f(), this.f6452c, Integer.valueOf(this.f6451b), Long.valueOf(this.f6450a));
    }
}
