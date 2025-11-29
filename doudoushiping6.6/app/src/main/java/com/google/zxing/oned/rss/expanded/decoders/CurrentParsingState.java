package com.google.zxing.oned.rss.expanded.decoders;

/* loaded from: classes4.dex */
final class CurrentParsingState {

    /* renamed from: a */
    private int f23546a = 0;

    /* renamed from: b */
    private State f23547b = State.NUMERIC;

    /* loaded from: classes4.dex */
    private enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46435a() {
        return this.f23546a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46434a(int i) {
        this.f23546a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m46432b(int i) {
        this.f23546a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m46433b() {
        return this.f23547b == State.ALPHA;
    }

    /* renamed from: c */
    boolean m46431c() {
        return this.f23547b == State.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m46430d() {
        return this.f23547b == State.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m46429e() {
        this.f23547b = State.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m46428f() {
        this.f23547b = State.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m46427g() {
        this.f23547b = State.ISO_IEC_646;
    }
}
