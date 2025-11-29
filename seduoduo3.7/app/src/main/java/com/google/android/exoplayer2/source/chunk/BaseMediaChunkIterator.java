package com.google.android.exoplayer2.source.chunk;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class BaseMediaChunkIterator implements MediaChunkIterator {

    /* renamed from: a */
    public final long f16925a;

    /* renamed from: b */
    public final long f16926b;

    /* renamed from: c */
    public long f16927c;

    public BaseMediaChunkIterator(long j, long j2) {
        this.f16925a = j;
        this.f16926b = j2;
        m27909f();
    }

    /* renamed from: c */
    public final void m27912c() {
        long j = this.f16927c;
        if (j < this.f16925a || j > this.f16926b) {
            throw new NoSuchElementException();
        }
    }

    /* renamed from: d */
    public final long m27911d() {
        return this.f16927c;
    }

    /* renamed from: e */
    public boolean m27910e() {
        return this.f16927c > this.f16926b;
    }

    /* renamed from: f */
    public void m27909f() {
        this.f16927c = this.f16925a - 1;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
    public boolean next() {
        this.f16927c++;
        return !m27910e();
    }
}
