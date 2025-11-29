package com.google.android.exoplayer2.upstream;

import java.io.InputStream;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.q */
/* loaded from: classes.dex */
public final class C4579q extends InputStream {

    /* renamed from: a */
    private final AbstractC4576o f17535a;

    /* renamed from: b */
    private final C4580r f17536b;

    /* renamed from: f */
    private long f17540f;

    /* renamed from: d */
    private boolean f17538d = false;

    /* renamed from: e */
    private boolean f17539e = false;

    /* renamed from: c */
    private final byte[] f17537c = new byte[1];

    public C4579q(AbstractC4576o abstractC4576o, C4580r c4580r) {
        this.f17535a = abstractC4576o;
        this.f17536b = c4580r;
    }

    /* renamed from: b */
    private void m11026b() {
        if (!this.f17538d) {
            this.f17535a.mo7225a(this.f17536b);
            this.f17538d = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f17539e) {
            this.f17535a.close();
            this.f17539e = true;
        }
    }

    /* renamed from: d */
    public void m11025d() {
        m11026b();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f17537c) == -1) {
            return -1;
        }
        return this.f17537c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        C2445f.m17559f(!this.f17539e);
        m11026b();
        int read = this.f17535a.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.f17540f += read;
        return read;
    }
}
