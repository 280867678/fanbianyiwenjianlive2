package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a0;

/* compiled from: ForwardingTimeline.java */
/* loaded from: classes.dex */
public abstract class p extends a0 {

    /* renamed from: b  reason: collision with root package name */
    protected final a0 f5280b;

    public p(a0 a0Var) {
        this.f5280b = a0Var;
    }

    @Override // com.google.android.exoplayer2.a0
    public int a(int i, int i2, boolean z) {
        return this.f5280b.a(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.a0
    public int b() {
        return this.f5280b.b();
    }

    @Override // com.google.android.exoplayer2.a0
    public int a(boolean z) {
        return this.f5280b.a(z);
    }

    @Override // com.google.android.exoplayer2.a0
    public int b(int i, int i2, boolean z) {
        return this.f5280b.b(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.a0
    public a0.c a(int i, a0.c cVar, boolean z, long j) {
        return this.f5280b.a(i, cVar, z, j);
    }

    @Override // com.google.android.exoplayer2.a0
    public int b(boolean z) {
        return this.f5280b.b(z);
    }

    @Override // com.google.android.exoplayer2.a0
    public int a() {
        return this.f5280b.a();
    }

    @Override // com.google.android.exoplayer2.a0
    public a0.b a(int i, a0.b bVar, boolean z) {
        return this.f5280b.a(i, bVar, z);
    }

    @Override // com.google.android.exoplayer2.a0
    public int a(Object obj) {
        return this.f5280b.a(obj);
    }
}
