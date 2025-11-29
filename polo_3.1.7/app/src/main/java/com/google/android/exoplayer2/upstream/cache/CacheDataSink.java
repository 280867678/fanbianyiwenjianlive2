package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.v0.h;
import e.j.a.a.v0.l;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.z;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class CacheDataSink implements h {

    /* renamed from: a  reason: collision with root package name */
    public final Cache f2681a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2682b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2683c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2684d;

    /* renamed from: e  reason: collision with root package name */
    public l f2685e;

    /* renamed from: f  reason: collision with root package name */
    public File f2686f;

    /* renamed from: g  reason: collision with root package name */
    public OutputStream f2687g;

    /* renamed from: h  reason: collision with root package name */
    public FileOutputStream f2688h;

    /* renamed from: i  reason: collision with root package name */
    public long f2689i;
    public long j;
    public z k;

    /* loaded from: classes.dex */
    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j, int i2) {
        this(cache, j, i2, true);
    }

    @Override // e.j.a.a.v0.h
    public void a(l lVar) throws CacheDataSinkException {
        if (lVar.f10755f != -1 || lVar.a(2)) {
            this.f2685e = lVar;
            this.j = 0L;
            try {
                b();
            } catch (IOException e2) {
                throw new CacheDataSinkException(e2);
            }
        } else {
            this.f2685e = null;
        }
    }

    public final void b() throws IOException {
        long j = this.f2685e.f10755f;
        long min = j == -1 ? this.f2682b : Math.min(j - this.j, this.f2682b);
        Cache cache = this.f2681a;
        l lVar = this.f2685e;
        this.f2686f = cache.a(lVar.f10756g, this.j + lVar.f10753d, min);
        this.f2688h = new FileOutputStream(this.f2686f);
        int i2 = this.f2683c;
        if (i2 > 0) {
            z zVar = this.k;
            if (zVar == null) {
                this.k = new z(this.f2688h, i2);
            } else {
                zVar.a(this.f2688h);
            }
            this.f2687g = this.k;
        } else {
            this.f2687g = this.f2688h;
        }
        this.f2689i = 0L;
    }

    @Override // e.j.a.a.v0.h
    public void close() throws CacheDataSinkException {
        if (this.f2685e != null) {
            try {
                a();
            } catch (IOException e2) {
                throw new CacheDataSinkException(e2);
            }
        }
    }

    @Override // e.j.a.a.v0.h
    public void write(byte[] bArr, int i2, int i3) throws CacheDataSinkException {
        if (this.f2685e != null) {
            int i4 = 0;
            while (i4 < i3) {
                try {
                    if (this.f2689i == this.f2682b) {
                        a();
                        b();
                    }
                    int min = (int) Math.min(i3 - i4, this.f2682b - this.f2689i);
                    this.f2687g.write(bArr, i2 + i4, min);
                    i4 += min;
                    long j = min;
                    this.f2689i += j;
                    this.j += j;
                } catch (IOException e2) {
                    throw new CacheDataSinkException(e2);
                }
            }
        }
    }

    public CacheDataSink(Cache cache, long j, int i2, boolean z) {
        e.a(cache);
        this.f2681a = cache;
        this.f2682b = j;
        this.f2683c = i2;
        this.f2684d = z;
    }

    public final void a() throws IOException {
        OutputStream outputStream = this.f2687g;
        if (outputStream != null) {
            try {
                outputStream.flush();
                if (this.f2684d) {
                    this.f2688h.getFD().sync();
                }
                i0.a((Closeable) this.f2687g);
                this.f2687g = null;
                File file = this.f2686f;
                this.f2686f = null;
                this.f2681a.a(file);
            } catch (Throwable th) {
                i0.a((Closeable) this.f2687g);
                this.f2687g = null;
                File file2 = this.f2686f;
                this.f2686f = null;
                file2.delete();
                throw th;
            }
        }
    }
}
