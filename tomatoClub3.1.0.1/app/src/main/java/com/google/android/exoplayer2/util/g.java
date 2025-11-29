package com.google.android.exoplayer2.util;

/* compiled from: FlacStreamInfo.java */
/* loaded from: classes.dex */
public final class g {
    public final int a;
    public final int b;
    public final int c;
    public final long d;

    public g(byte[] bArr, int i) {
        n nVar = new n(bArr);
        nVar.b(i * 8);
        nVar.a(16);
        nVar.a(16);
        nVar.a(24);
        nVar.a(24);
        this.a = nVar.a(20);
        this.b = nVar.a(3) + 1;
        this.c = nVar.a(5) + 1;
        this.d = ((nVar.a(4) & 15) << 32) | (nVar.a(32) & 4294967295L);
    }

    public int a() {
        return this.c * this.a;
    }

    public long b() {
        return (this.d * 1000000) / this.a;
    }
}
