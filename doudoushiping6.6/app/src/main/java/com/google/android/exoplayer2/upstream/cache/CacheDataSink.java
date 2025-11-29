package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.AbstractC6780g;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6841v;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public final class CacheDataSink implements AbstractC6780g {

    /* renamed from: a */
    public static final int f22217a = 20480;

    /* renamed from: b */
    private final Cache f22218b;

    /* renamed from: c */
    private final long f22219c;

    /* renamed from: d */
    private final int f22220d;

    /* renamed from: e */
    private final boolean f22221e;

    /* renamed from: f */
    private C6785j f22222f;

    /* renamed from: g */
    private File f22223g;

    /* renamed from: h */
    private OutputStream f22224h;

    /* renamed from: i */
    private FileOutputStream f22225i;

    /* renamed from: j */
    private long f22226j;

    /* renamed from: k */
    private long f22227k;

    /* renamed from: l */
    private C6841v f22228l;

    /* loaded from: classes4.dex */
    public static class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j) {
        this(cache, j, f22217a, true);
    }

    public CacheDataSink(Cache cache, long j, boolean z) {
        this(cache, j, f22217a, z);
    }

    public CacheDataSink(Cache cache, long j, int i) {
        this(cache, j, i, true);
    }

    public CacheDataSink(Cache cache, long j, int i, boolean z) {
        this.f22218b = (Cache) C6808a.m47828a(cache);
        this.f22219c = j;
        this.f22220d = i;
        this.f22221e = z;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47911a(C6785j jVar) throws CacheDataSinkException {
        if (jVar.f22355g != -1 || jVar.m47905a(2)) {
            this.f22222f = jVar;
            this.f22227k = 0L;
            try {
                m48052b();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        } else {
            this.f22222f = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47910a(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        if (this.f22222f != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.f22226j == this.f22219c) {
                        m48051c();
                        m48052b();
                    }
                    int min = (int) Math.min(i2 - i3, this.f22219c - this.f22226j);
                    this.f22224h.write(bArr, i + i3, min);
                    i3 += min;
                    long j = min;
                    this.f22226j += j;
                    this.f22227k += j;
                } catch (IOException e) {
                    throw new CacheDataSinkException(e);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47912a() throws CacheDataSinkException {
        if (this.f22222f != null) {
            try {
                m48051c();
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    /* renamed from: b */
    private void m48052b() throws IOException {
        this.f22223g = this.f22218b.mo47945a(this.f22222f.f22356h, this.f22227k + this.f22222f.f22353e, this.f22222f.f22355g == -1 ? this.f22219c : Math.min(this.f22222f.f22355g - this.f22227k, this.f22219c));
        this.f22225i = new FileOutputStream(this.f22223g);
        int i = this.f22220d;
        if (i > 0) {
            C6841v vVar = this.f22228l;
            if (vVar == null) {
                this.f22228l = new C6841v(this.f22225i, i);
            } else {
                vVar.m47554a(this.f22225i);
            }
            this.f22224h = this.f22228l;
        } else {
            this.f22224h = this.f22225i;
        }
        this.f22226j = 0L;
    }

    /* renamed from: c */
    private void m48051c() throws IOException {
        OutputStream outputStream = this.f22224h;
        if (outputStream != null) {
            try {
                outputStream.flush();
                if (this.f22221e) {
                    this.f22225i.getFD().sync();
                }
                C6812ad.m47781a(this.f22224h);
                this.f22224h = null;
                File file = this.f22223g;
                this.f22223g = null;
                this.f22218b.mo47948a(file);
            } catch (Throwable th) {
                C6812ad.m47781a(this.f22224h);
                this.f22224h = null;
                File file2 = this.f22223g;
                this.f22223g = null;
                file2.delete();
                throw th;
            }
        }
    }
}
