package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p067e.p170j.p171a.p172a.p217v0.DataSink;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ReusableBufferedOutputStream;

/* loaded from: classes.dex */
public final class CacheDataSink implements DataSink {

    /* renamed from: a */
    public final Cache f3795a;

    /* renamed from: b */
    public final long f3796b;

    /* renamed from: c */
    public final int f3797c;

    /* renamed from: d */
    public final boolean f3798d;

    /* renamed from: e */
    public DataSpec f3799e;

    /* renamed from: f */
    public File f3800f;

    /* renamed from: g */
    public OutputStream f3801g;

    /* renamed from: h */
    public FileOutputStream f3802h;

    /* renamed from: i */
    public long f3803i;

    /* renamed from: j */
    public long f3804j;

    /* renamed from: k */
    public ReusableBufferedOutputStream f3805k;

    /* loaded from: classes.dex */
    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j, int i) {
        this(cache, j, i, true);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DataSink
    /* renamed from: a */
    public void mo6467a(DataSpec lVar) throws CacheDataSinkException {
        if (lVar.f16300f != -1 || lVar.m6461a(2)) {
            this.f3799e = lVar;
            this.f3804j = 0L;
            try {
                m18876b();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        } else {
            this.f3799e = null;
        }
    }

    /* renamed from: b */
    public final void m18876b() throws IOException {
        long j = this.f3799e.f16300f;
        long min = j == -1 ? this.f3796b : Math.min(j - this.f3804j, this.f3796b);
        Cache cache = this.f3795a;
        DataSpec lVar = this.f3799e;
        this.f3800f = cache.mo6497a(lVar.f16301g, this.f3804j + lVar.f16298d, min);
        this.f3802h = new FileOutputStream(this.f3800f);
        int i = this.f3797c;
        if (i > 0) {
            ReusableBufferedOutputStream zVar = this.f3805k;
            if (zVar == null) {
                this.f3805k = new ReusableBufferedOutputStream(this.f3802h, i);
            } else {
                zVar.m6077a(this.f3802h);
            }
            this.f3801g = this.f3805k;
        } else {
            this.f3801g = this.f3802h;
        }
        this.f3803i = 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DataSink
    public void close() throws CacheDataSinkException {
        if (this.f3799e != null) {
            try {
                m18877a();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DataSink
    public void write(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        if (this.f3799e != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.f3803i == this.f3796b) {
                        m18877a();
                        m18876b();
                    }
                    int min = (int) Math.min(i2 - i3, this.f3796b - this.f3803i);
                    this.f3801g.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.f3803i += j;
                    this.f3804j += j;
                } catch (IOException e) {
                    throw new CacheDataSinkException(e);
                }
            }
        }
    }

    public CacheDataSink(Cache cache, long j, int i, boolean z) {
        Assertions.m6345a(cache);
        this.f3795a = cache;
        this.f3796b = j;
        this.f3797c = i;
        this.f3798d = z;
    }

    /* renamed from: a */
    public final void m18877a() throws IOException {
        OutputStream outputStream = this.f3801g;
        if (outputStream != null) {
            try {
                outputStream.flush();
                if (this.f3798d) {
                    this.f3802h.getFD().sync();
                }
                C4643i0.m6266a((Closeable) this.f3801g);
                this.f3801g = null;
                File file = this.f3800f;
                this.f3800f = null;
                this.f3795a.mo6500a(file);
            } catch (Throwable th) {
                C4643i0.m6266a((Closeable) this.f3801g);
                this.f3801g = null;
                File file2 = this.f3800f;
                this.f3800f = null;
                file2.delete();
                throw th;
            }
        }
    }
}
