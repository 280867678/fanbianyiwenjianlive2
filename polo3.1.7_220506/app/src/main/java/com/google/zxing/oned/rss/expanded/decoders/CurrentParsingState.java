package com.google.zxing.oned.rss.expanded.decoders;

/* loaded from: classes.dex */
public final class CurrentParsingState {

    /* renamed from: a */
    public int f3847a = 0;

    /* renamed from: b */
    public State f3848b = State.NUMERIC;

    /* loaded from: classes.dex */
    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* renamed from: a */
    public int m18823a() {
        return this.f3847a;
    }

    /* renamed from: b */
    public void m18820b(int i) {
        this.f3847a = i;
    }

    /* renamed from: c */
    public boolean m18819c() {
        return this.f3848b == State.ISO_IEC_646;
    }

    /* renamed from: d */
    public void m18818d() {
        this.f3848b = State.ALPHA;
    }

    /* renamed from: e */
    public void m18817e() {
        this.f3848b = State.ISO_IEC_646;
    }

    /* renamed from: f */
    public void m18816f() {
        this.f3848b = State.NUMERIC;
    }

    /* renamed from: a */
    public void m18822a(int i) {
        this.f3847a += i;
    }

    /* renamed from: b */
    public boolean m18821b() {
        return this.f3848b == State.ALPHA;
    }
}
