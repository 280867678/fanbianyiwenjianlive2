package com.google.android.exoplayer2.upstream;

import java.io.InputStream;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.q */
/* loaded from: classes.dex */
public final class C4652q extends InputStream {

    /* renamed from: a */
    private final AbstractC4649o f17708a;

    /* renamed from: b */
    private final C4653r f17709b;

    /* renamed from: f */
    private long f17713f;

    /* renamed from: d */
    private boolean f17711d = false;

    /* renamed from: e */
    private boolean f17712e = false;

    /* renamed from: c */
    private final byte[] f17710c = new byte[1];

    public C4652q(AbstractC4649o abstractC4649o, C4653r c4653r) {
        this.f17708a = abstractC4649o;
        this.f17709b = c4653r;
    }

    /* renamed from: b */
    private void m11936b() {
        if (!this.f17711d) {
            this.f17708a.mo7986a(this.f17709b);
            this.f17711d = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f17712e) {
            this.f17708a.close();
            this.f17712e = true;
        }
    }

    /* renamed from: d */
    public void m11935d() {
        m11936b();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f17710c) == -1) {
            return -1;
        }
        return this.f17710c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        C2469f.m18566f(!this.f17712e);
        m11936b();
        int read = this.f17708a.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.f17713f += read;
        return read;
    }
}
