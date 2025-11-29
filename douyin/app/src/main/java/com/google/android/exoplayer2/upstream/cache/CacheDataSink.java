package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.t;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class CacheDataSink implements g {
    public static final int l = 20480;

    /* renamed from: a  reason: collision with root package name */
    private final Cache f5523a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5524b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5525c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f5526d;
    private DataSpec e;
    private File f;
    private OutputStream g;
    private FileOutputStream h;
    private long i;
    private long j;
    private t k;

    /* loaded from: classes.dex */
    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j) {
        this(cache, j, l, true);
    }

    private void b() throws IOException {
        long j = this.e.e;
        long min = j == -1 ? this.f5524b : Math.min(j - this.j, this.f5524b);
        Cache cache = this.f5523a;
        DataSpec dataSpec = this.e;
        this.f = cache.a(dataSpec.f, this.j + dataSpec.f5502c, min);
        this.h = new FileOutputStream(this.f);
        int i = this.f5525c;
        if (i > 0) {
            t tVar = this.k;
            if (tVar == null) {
                this.k = new t(this.h, i);
            } else {
                tVar.a(this.h);
            }
            this.g = this.k;
        } else {
            this.g = this.h;
        }
        this.i = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void a(DataSpec dataSpec) throws CacheDataSinkException {
        if (dataSpec.e != -1 || dataSpec.a(2)) {
            this.e = dataSpec;
            this.j = 0L;
            try {
                b();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        } else {
            this.e = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void close() throws CacheDataSinkException {
        if (this.e != null) {
            try {
                a();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void write(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        if (this.e != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.i == this.f5524b) {
                        a();
                        b();
                    }
                    int min = (int) Math.min(i2 - i3, this.f5524b - this.i);
                    this.g.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.i += j;
                    this.j += j;
                } catch (IOException e) {
                    throw new CacheDataSinkException(e);
                }
            }
        }
    }

    public CacheDataSink(Cache cache, long j, boolean z) {
        this(cache, j, l, z);
    }

    public CacheDataSink(Cache cache, long j, int i) {
        this(cache, j, i, true);
    }

    public CacheDataSink(Cache cache, long j, int i, boolean z) {
        this.f5523a = (Cache) a.a(cache);
        this.f5524b = j;
        this.f5525c = i;
        this.f5526d = z;
    }

    private void a() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream != null) {
            try {
                outputStream.flush();
                if (this.f5526d) {
                    this.h.getFD().sync();
                }
                b0.a(this.g);
                this.g = null;
                File file = this.f;
                this.f = null;
                this.f5523a.a(file);
            } catch (Throwable th) {
                b0.a(this.g);
                this.g = null;
                File file2 = this.f;
                this.f = null;
                file2.delete();
                throw th;
            }
        }
    }
}
