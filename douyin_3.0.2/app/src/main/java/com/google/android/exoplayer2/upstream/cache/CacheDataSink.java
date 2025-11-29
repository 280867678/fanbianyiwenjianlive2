package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ReusableBufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class CacheDataSink implements DataSink {

    /* renamed from: a */
    public static final int f18077a = 20480;

    /* renamed from: b */
    private final Cache f18078b;

    /* renamed from: c */
    private final long f18079c;

    /* renamed from: d */
    private final int f18080d;

    /* renamed from: e */
    private final boolean f18081e;

    /* renamed from: f */
    private DataSpec f18082f;

    /* renamed from: g */
    private File f18083g;

    /* renamed from: h */
    private OutputStream f18084h;

    /* renamed from: i */
    private FileOutputStream f18085i;

    /* renamed from: j */
    private long f18086j;

    /* renamed from: k */
    private long f18087k;

    /* renamed from: l */
    private ReusableBufferedOutputStream f18088l;

    /* loaded from: classes.dex */
    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j) {
        this(cache, j, f18077a, true);
    }

    public CacheDataSink(Cache cache, long j, boolean z) {
        this(cache, j, f18077a, z);
    }

    public CacheDataSink(Cache cache, long j, int i) {
        this(cache, j, i, true);
    }

    public CacheDataSink(Cache cache, long j, int i, boolean z) {
        this.f18078b = (Cache) Assertions.m20406a(cache);
        this.f18079c = j;
        this.f18080d = i;
        this.f18081e = z;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20480a(DataSpec dataSpec) throws CacheDataSinkException {
        if (dataSpec.f18006g != -1 || dataSpec.m20663a(2)) {
            this.f18082f = dataSpec;
            this.f18087k = 0L;
            try {
                m20621b();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        } else {
            this.f18082f = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20479a(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        if (this.f18082f != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.f18086j == this.f18079c) {
                        m20620c();
                        m20621b();
                    }
                    int min = (int) Math.min(i2 - i3, this.f18079c - this.f18086j);
                    this.f18084h.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.f18086j += j;
                    this.f18087k += j;
                } catch (IOException e) {
                    throw new CacheDataSinkException(e);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20481a() throws CacheDataSinkException {
        if (this.f18082f != null) {
            try {
                m20620c();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    /* renamed from: b */
    private void m20621b() throws IOException {
        this.f18083g = this.f18078b.mo20514a(this.f18082f.f18007h, this.f18087k + this.f18082f.f18004e, this.f18082f.f18006g == -1 ? this.f18079c : Math.min(this.f18082f.f18006g - this.f18087k, this.f18079c));
        this.f18085i = new FileOutputStream(this.f18083g);
        int i = this.f18080d;
        if (i > 0) {
            ReusableBufferedOutputStream tVar = this.f18088l;
            if (tVar == null) {
                this.f18088l = new ReusableBufferedOutputStream(this.f18085i, i);
            } else {
                tVar.m20150a(this.f18085i);
            }
            this.f18084h = this.f18088l;
        } else {
            this.f18084h = this.f18085i;
        }
        this.f18086j = 0L;
    }

    /* renamed from: c */
    private void m20620c() throws IOException {
        OutputStream outputStream = this.f18084h;
        if (outputStream != null) {
            try {
                outputStream.flush();
                if (this.f18081e) {
                    this.f18085i.getFD().sync();
                }
                C2493ab.m20373a(this.f18084h);
                this.f18084h = null;
                File file = this.f18083g;
                this.f18083g = null;
                this.f18078b.mo20517a(file);
            } catch (Throwable th) {
                C2493ab.m20373a(this.f18084h);
                this.f18084h = null;
                File file2 = this.f18083g;
                this.f18083g = null;
                file2.delete();
                throw th;
            }
        }
    }
}
