package com.google.zxing.aztec.encoder;

/* loaded from: classes2.dex */
public final class State {

    /* renamed from: a */
    public static final State f28058a = new State(Token.f28063a, 0, 0, 0);

    /* renamed from: b */
    public final int f28059b;

    /* renamed from: c */
    public final Token f28060c;

    /* renamed from: d */
    public final int f28061d;

    /* renamed from: e */
    public final int f28062e;

    public State(Token token, int i, int i2, int i3) {
        this.f28060c = token;
        this.f28059b = i;
        this.f28061d = i2;
        this.f28062e = i3;
    }

    /* renamed from: a */
    public int m15144a() {
        return this.f28062e;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", HighLevelEncoder.f28052a[this.f28059b], Integer.valueOf(this.f28062e), Integer.valueOf(this.f28061d));
    }
}
