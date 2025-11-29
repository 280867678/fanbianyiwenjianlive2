package com.kwad.components.core.k;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.InputStream;

/* loaded from: classes6.dex */
public final class c extends InputStream {
    private InputStream d;
    private int e;
    private volatile float g;
    private volatile long h;

    /* renamed from: a  reason: collision with root package name */
    private int f2596a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f2597b = 10000;
    private long c = -1;
    private long f = -1;
    private int i = CacheDataSink.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(InputStream inputStream, int i) {
        i = i < 20480 ? CacheDataSink.DEFAULT_BUFFER_SIZE : i;
        this.d = inputStream;
        this.g = i / 1000.0f;
    }

    private static long a(long j, long j2) {
        if (j <= 0) {
            return 0L;
        }
        if (j2 > 0) {
            return j / j2;
        }
        return -1L;
    }

    private static void a(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void b() {
        this.f2596a = 0;
        this.c = System.currentTimeMillis();
    }

    private void c() {
        if (this.f2596a < this.f2597b) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.c;
        float f = this.f2596a / this.g;
        this.h = a(this.e, currentTimeMillis - this.f);
        float f2 = (float) j;
        if (f > f2) {
            a(f - f2);
        }
        b();
    }

    public final long a() {
        return this.h;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.d.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
        b.a(this);
        this.f = -1L;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.d.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.d.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f <= 0) {
            this.f = System.currentTimeMillis();
        }
        this.e++;
        if (!(b.f2595b && b.f2594a)) {
            return this.d.read();
        }
        if (this.f2596a < 0) {
            b();
        }
        int read = this.d.read();
        this.f2596a++;
        c();
        return read;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.d.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.d.skip(j);
    }
}
