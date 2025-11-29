package com.google.zxing.oned.rss.expanded.decoders;

/* loaded from: classes.dex */
public final class CurrentParsingState {

    /* renamed from: a  reason: collision with root package name */
    public int f2730a = 0;

    /* renamed from: b  reason: collision with root package name */
    public State f2731b = State.NUMERIC;

    /* loaded from: classes.dex */
    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    public int a() {
        return this.f2730a;
    }

    public void b(int i2) {
        this.f2730a = i2;
    }

    public boolean c() {
        return this.f2731b == State.ISO_IEC_646;
    }

    public void d() {
        this.f2731b = State.ALPHA;
    }

    public void e() {
        this.f2731b = State.ISO_IEC_646;
    }

    public void f() {
        this.f2731b = State.NUMERIC;
    }

    public void a(int i2) {
        this.f2730a += i2;
    }

    public boolean b() {
        return this.f2731b == State.ALPHA;
    }
}
