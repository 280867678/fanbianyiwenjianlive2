package com.google.android.exoplayer2.upstream;

import android.support.annotation.AbstractC0208af;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.upstream.i */
/* loaded from: classes4.dex */
public final class C6784i extends InputStream {

    /* renamed from: a */
    private final AbstractC6782h f22343a;

    /* renamed from: b */
    private final C6785j f22344b;

    /* renamed from: f */
    private long f22348f;

    /* renamed from: d */
    private boolean f22346d = false;

    /* renamed from: e */
    private boolean f22347e = false;

    /* renamed from: c */
    private final byte[] f22345c = new byte[1];

    public C6784i(AbstractC6782h hVar, C6785j jVar) {
        this.f22343a = hVar;
        this.f22344b = jVar;
    }

    /* renamed from: a */
    public long m47908a() {
        return this.f22348f;
    }

    /* renamed from: b */
    public void m47907b() throws IOException {
        m47906c();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f22345c) == -1) {
            return -1;
        }
        return this.f22345c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(@AbstractC0208af byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@AbstractC0208af byte[] bArr, int i, int i2) throws IOException {
        C6808a.m47822b(!this.f22347e);
        m47906c();
        int a = this.f22343a.mo47848a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f22348f += a;
        return a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f22347e) {
            this.f22343a.mo47850a();
            this.f22347e = true;
        }
    }

    /* renamed from: c */
    private void m47906c() throws IOException {
        if (!this.f22346d) {
            this.f22343a.mo47849a(this.f22344b);
            this.f22346d = true;
        }
    }
}
