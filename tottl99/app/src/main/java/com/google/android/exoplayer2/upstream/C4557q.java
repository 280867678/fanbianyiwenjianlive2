package com.google.android.exoplayer2.upstream;

import java.io.InputStream;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.q */
/* loaded from: classes.dex */
public final class C4557q extends InputStream {

    /* renamed from: a */
    private final AbstractC4554o f17522a;

    /* renamed from: b */
    private final C4558r f17523b;

    /* renamed from: f */
    private long f17527f;

    /* renamed from: d */
    private boolean f17525d = false;

    /* renamed from: e */
    private boolean f17526e = false;

    /* renamed from: c */
    private final byte[] f17524c = new byte[1];

    public C4557q(AbstractC4554o abstractC4554o, C4558r c4558r) {
        this.f17522a = abstractC4554o;
        this.f17523b = c4558r;
    }

    /* renamed from: b */
    private void m19743b() {
        if (!this.f17525d) {
            this.f17522a.mo7588a(this.f17523b);
            this.f17525d = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f17526e) {
            this.f17522a.close();
            this.f17526e = true;
        }
    }

    /* renamed from: d */
    public void mo15856d() {
        m19743b();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f17524c) == -1) {
            return -1;
        }
        return this.f17524c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        C2427f.m11767f(!this.f17526e);
        m19743b();
        int read = this.f17522a.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.f17527f += read;
        return read;
    }
}
