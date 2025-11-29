package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ReusableBufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class CacheDataSink implements DataSink {

    /* renamed from: a */
    public static final int f20103a = 20480;

    /* renamed from: b */
    private final Cache f20104b;

    /* renamed from: c */
    private final long f20105c;

    /* renamed from: d */
    private final int f20106d;

    /* renamed from: e */
    private final boolean f20107e;

    /* renamed from: f */
    private DataSpec f20108f;

    /* renamed from: g */
    private File f20109g;

    /* renamed from: h */
    private OutputStream f20110h;

    /* renamed from: i */
    private FileOutputStream f20111i;

    /* renamed from: j */
    private long f20112j;

    /* renamed from: k */
    private long f20113k;

    /* renamed from: l */
    private ReusableBufferedOutputStream f20114l;

    /* loaded from: classes.dex */
    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j) {
        this(cache, j, f20103a, true);
    }

    public CacheDataSink(Cache cache, long j, boolean z) {
        this(cache, j, f20103a, z);
    }

    public CacheDataSink(Cache cache, long j, int i) {
        this(cache, j, i, true);
    }

    public CacheDataSink(Cache cache, long j, int i, boolean z) {
        this.f20104b = (Cache) Assertions.m22991a(cache);
        this.f20105c = j;
        this.f20106d = i;
        this.f20107e = z;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23065a(DataSpec dataSpec) throws CacheDataSinkException {
        if (dataSpec.f20032g != -1 || dataSpec.m23248a(2)) {
            this.f20108f = dataSpec;
            this.f20113k = 0L;
            try {
                m23206b();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        } else {
            this.f20108f = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23064a(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        if (this.f20108f != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.f20112j == this.f20105c) {
                        m23205c();
                        m23206b();
                    }
                    int min = (int) Math.min(i2 - i3, this.f20105c - this.f20112j);
                    this.f20110h.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.f20112j += j;
                    this.f20113k += j;
                } catch (IOException e) {
                    throw new CacheDataSinkException(e);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23066a() throws CacheDataSinkException {
        if (this.f20108f != null) {
            try {
                m23205c();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    /* renamed from: b */
    private void m23206b() throws IOException {
        this.f20109g = this.f20104b.mo23099a(this.f20108f.f20033h, this.f20113k + this.f20108f.f20030e, this.f20108f.f20032g == -1 ? this.f20105c : Math.min(this.f20108f.f20032g - this.f20113k, this.f20105c));
        this.f20111i = new FileOutputStream(this.f20109g);
        int i = this.f20106d;
        if (i > 0) {
            ReusableBufferedOutputStream tVar = this.f20114l;
            if (tVar == null) {
                this.f20114l = new ReusableBufferedOutputStream(this.f20111i, i);
            } else {
                tVar.m22735a(this.f20111i);
            }
            this.f20110h = this.f20114l;
        } else {
            this.f20110h = this.f20111i;
        }
        this.f20112j = 0L;
    }

    /* renamed from: c */
    private void m23205c() throws IOException {
        OutputStream outputStream = this.f20110h;
        if (outputStream != null) {
            try {
                outputStream.flush();
                if (this.f20107e) {
                    this.f20111i.getFD().sync();
                }
                C2855ab.m22958a(this.f20110h);
                this.f20110h = null;
                File file = this.f20109g;
                this.f20109g = null;
                this.f20104b.mo23102a(file);
            } catch (Throwable th) {
                C2855ab.m22958a(this.f20110h);
                this.f20110h = null;
                File file2 = this.f20109g;
                this.f20109g = null;
                file2.delete();
                throw th;
            }
        }
    }
}
