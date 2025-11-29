package com.google.android.exoplayer2.decoder;

/* renamed from: com.google.android.exoplayer2.decoder.d */
/* loaded from: classes.dex */
public final class DecoderCounters {

    /* renamed from: a */
    public int f13685a;

    /* renamed from: b */
    public int f13686b;

    /* renamed from: c */
    public int f13687c;

    /* renamed from: d */
    public int f13688d;

    /* renamed from: e */
    public int f13689e;

    /* renamed from: f */
    public int f13690f;

    /* renamed from: g */
    public int f13691g;

    /* renamed from: h */
    public int f13692h;

    /* renamed from: i */
    public int f13693i;

    /* renamed from: a */
    public synchronized void m23398a() {
    }

    /* renamed from: a */
    public void m23397a(DecoderCounters dVar) {
        this.f13685a += dVar.f13685a;
        this.f13686b += dVar.f13686b;
        this.f13687c += dVar.f13687c;
        this.f13688d += dVar.f13688d;
        this.f13689e += dVar.f13689e;
        this.f13690f += dVar.f13690f;
        this.f13691g += dVar.f13691g;
        this.f13692h = Math.max(this.f13692h, dVar.f13692h);
        this.f13693i += dVar.f13693i;
    }
}
