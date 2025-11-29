package com.google.android.exoplayer2.decoder;

/* compiled from: DecoderCounters.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public int f4561a;

    /* renamed from: b  reason: collision with root package name */
    public int f4562b;

    /* renamed from: c  reason: collision with root package name */
    public int f4563c;

    /* renamed from: d  reason: collision with root package name */
    public int f4564d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public synchronized void a() {
    }

    public void a(d dVar) {
        this.f4561a += dVar.f4561a;
        this.f4562b += dVar.f4562b;
        this.f4563c += dVar.f4563c;
        this.f4564d += dVar.f4564d;
        this.e += dVar.e;
        this.f += dVar.f;
        this.g += dVar.g;
        this.h = Math.max(this.h, dVar.h);
        this.i += dVar.i;
    }
}
