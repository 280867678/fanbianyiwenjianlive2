package com.google.android.exoplayer2.decoder;

/* renamed from: com.google.android.exoplayer2.decoder.d */
/* loaded from: classes.dex */
public final class DecoderCounters {

    /* renamed from: a */
    public int f15711a;

    /* renamed from: b */
    public int f15712b;

    /* renamed from: c */
    public int f15713c;

    /* renamed from: d */
    public int f15714d;

    /* renamed from: e */
    public int f15715e;

    /* renamed from: f */
    public int f15716f;

    /* renamed from: g */
    public int f15717g;

    /* renamed from: h */
    public int f15718h;

    /* renamed from: i */
    public int f15719i;

    /* renamed from: a */
    public synchronized void m25983a() {
    }

    /* renamed from: a */
    public void m25982a(DecoderCounters dVar) {
        this.f15711a += dVar.f15711a;
        this.f15712b += dVar.f15712b;
        this.f15713c += dVar.f15713c;
        this.f15714d += dVar.f15714d;
        this.f15715e += dVar.f15715e;
        this.f15716f += dVar.f15716f;
        this.f15717g += dVar.f15717g;
        this.f15718h = Math.max(this.f15718h, dVar.f15718h);
        this.f15719i += dVar.f15719i;
    }
}
