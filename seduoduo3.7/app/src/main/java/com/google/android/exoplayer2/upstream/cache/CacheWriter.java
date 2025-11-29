package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.lody.virtual.remote.VParceledListSlice;
import java.io.IOException;
import java.io.InterruptedIOException;
import p013c.p017b.p018a.p019a.p054o.p055a.ContentMetadata;

/* loaded from: classes.dex */
public final class CacheWriter {

    /* renamed from: a */
    public final CacheDataSource f19356a;

    /* renamed from: b */
    public final Cache f19357b;

    /* renamed from: c */
    public final DataSpec f19358c;

    /* renamed from: d */
    public final String f19359d;

    /* renamed from: e */
    public final byte[] f19360e;
    @Nullable

    /* renamed from: f */
    public final ProgressListener f19361f;

    /* renamed from: g */
    public long f19362g;

    /* renamed from: h */
    public long f19363h;

    /* renamed from: i */
    public long f19364i;

    /* renamed from: j */
    public volatile boolean f19365j;

    /* loaded from: classes.dex */
    public interface ProgressListener {
        /* renamed from: a */
        void mo25851a(long j, long j2, long j3);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, @Nullable byte[] bArr, @Nullable ProgressListener progressListener) {
        this.f19356a = cacheDataSource;
        this.f19357b = cacheDataSource.m25889f();
        this.f19358c = dataSpec;
        this.f19360e = bArr == null ? new byte[VParceledListSlice.MAX_FIRST_IPC_SIZE] : bArr;
        this.f19361f = progressListener;
        this.f19359d = cacheDataSource.m25888g().mo25862a(dataSpec);
        this.f19362g = dataSpec.f19112g;
    }

    @WorkerThread
    /* renamed from: a */
    public void m25858a() throws IOException {
        m25852d();
        Cache cache = this.f19357b;
        String str = this.f19359d;
        DataSpec dataSpec = this.f19358c;
        this.f19364i = cache.mo25747b(str, dataSpec.f19112g, dataSpec.f19113h);
        DataSpec dataSpec2 = this.f19358c;
        long j = dataSpec2.f19113h;
        if (j != -1) {
            this.f19363h = dataSpec2.f19112g + j;
        } else {
            long a = ContentMetadata.m35932a(this.f19357b.mo25758a(this.f19359d));
            if (a == -1) {
                a = -1;
            }
            this.f19363h = a;
        }
        ProgressListener progressListener = this.f19361f;
        if (progressListener != null) {
            progressListener.mo25851a(m25853c(), this.f19364i, 0L);
        }
        while (true) {
            long j2 = this.f19363h;
            if (j2 == -1 || this.f19362g < j2) {
                m25852d();
                long j3 = this.f19363h;
                long d = this.f19357b.mo25737d(this.f19359d, this.f19362g, j3 == -1 ? Long.MAX_VALUE : j3 - this.f19362g);
                if (d > 0) {
                    this.f19362g += d;
                } else {
                    long j4 = -d;
                    if (j4 == Long.MAX_VALUE) {
                        j4 = -1;
                    }
                    long j5 = this.f19362g;
                    this.f19362g = j5 + m25856a(j5, j4);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m25855b() {
        this.f19365j = true;
    }

    /* renamed from: c */
    public final long m25853c() {
        long j = this.f19363h;
        if (j == -1) {
            return -1L;
        }
        return j - this.f19358c.f19112g;
    }

    /* renamed from: d */
    public final void m25852d() throws InterruptedIOException {
        if (this.f19365j) {
            throw new InterruptedIOException();
        }
    }

    /* renamed from: b */
    public final void m25854b(long j) {
        if (this.f19363h != j) {
            this.f19363h = j;
            ProgressListener progressListener = this.f19361f;
            if (progressListener != null) {
                progressListener.mo25851a(m25853c(), this.f19364i, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f A[Catch: IOException -> 0x0068, TryCatch #0 {IOException -> 0x0068, blocks: (B:24:0x0064, B:30:0x006f, B:32:0x007f, B:34:0x0087), top: B:39:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[Catch: IOException -> 0x0068, TRY_LEAVE, TryCatch #0 {IOException -> 0x0068, blocks: (B:24:0x0064, B:30:0x006f, B:32:0x007f, B:34:0x0087), top: B:39:0x0064 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m25856a(long r10, long r12) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r10 + r12
            long r2 = r9.f19363h
            r4 = 1
            r5 = 0
            r6 = -1
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 == 0) goto L13
            int r0 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r0 != 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            int r1 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r1 == 0) goto L36
            com.google.android.exoplayer2.upstream.DataSpec r1 = r9.f19358c
            com.google.android.exoplayer2.upstream.DataSpec$Builder r1 = r1.m26014a()
            com.google.android.exoplayer2.upstream.DataSpec$Builder r1 = r1.m26000b(r10)
            com.google.android.exoplayer2.upstream.DataSpec$Builder r12 = r1.m26006a(r12)
            com.google.android.exoplayer2.upstream.DataSpec r12 = r12.m26008a()
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r13 = r9.f19356a     // Catch: java.io.IOException -> L31
            long r12 = r13.mo12514a(r12)     // Catch: java.io.IOException -> L31
            goto L38
        L31:
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r12 = r9.f19356a
            com.google.android.exoplayer2.util.Util.m25341a(r12)
        L36:
            r12 = r6
            r4 = 0
        L38:
            if (r4 != 0) goto L5d
            r9.m25852d()
            com.google.android.exoplayer2.upstream.DataSpec r12 = r9.f19358c
            com.google.android.exoplayer2.upstream.DataSpec$Builder r12 = r12.m26014a()
            com.google.android.exoplayer2.upstream.DataSpec$Builder r12 = r12.m26000b(r10)
            com.google.android.exoplayer2.upstream.DataSpec$Builder r12 = r12.m26006a(r6)
            com.google.android.exoplayer2.upstream.DataSpec r12 = r12.m26008a()
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r13 = r9.f19356a     // Catch: java.io.IOException -> L56
            long r12 = r13.mo12514a(r12)     // Catch: java.io.IOException -> L56
            goto L5d
        L56:
            r10 = move-exception
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r11 = r9.f19356a
            com.google.android.exoplayer2.util.Util.m25341a(r11)
            throw r10
        L5d:
            if (r0 == 0) goto L6a
            int r1 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r1 == 0) goto L6a
            long r12 = r12 + r10
            r9.m25854b(r12)     // Catch: java.io.IOException -> L68
            goto L6a
        L68:
            r10 = move-exception
            goto L8d
        L6a:
            r12 = 0
            r13 = 0
        L6c:
            r1 = -1
            if (r12 == r1) goto L85
            r9.m25852d()     // Catch: java.io.IOException -> L68
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r12 = r9.f19356a     // Catch: java.io.IOException -> L68
            byte[] r2 = r9.f19360e     // Catch: java.io.IOException -> L68
            byte[] r3 = r9.f19360e     // Catch: java.io.IOException -> L68
            int r3 = r3.length     // Catch: java.io.IOException -> L68
            int r12 = r12.read(r2, r5, r3)     // Catch: java.io.IOException -> L68
            if (r12 == r1) goto L6c
            long r1 = (long) r12     // Catch: java.io.IOException -> L68
            r9.m25857a(r1)     // Catch: java.io.IOException -> L68
            int r13 = r13 + r12
            goto L6c
        L85:
            if (r0 == 0) goto L93
            long r0 = (long) r13     // Catch: java.io.IOException -> L68
            long r10 = r10 + r0
            r9.m25854b(r10)     // Catch: java.io.IOException -> L68
            goto L93
        L8d:
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r11 = r9.f19356a
            com.google.android.exoplayer2.util.Util.m25341a(r11)
            throw r10
        L93:
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r10 = r9.f19356a
            r10.close()
            long r10 = (long) r13
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheWriter.m25856a(long, long):long");
    }

    /* renamed from: a */
    public final void m25857a(long j) {
        this.f19364i += j;
        ProgressListener progressListener = this.f19361f;
        if (progressListener != null) {
            progressListener.mo25851a(m25853c(), this.f19364i, j);
        }
    }
}
