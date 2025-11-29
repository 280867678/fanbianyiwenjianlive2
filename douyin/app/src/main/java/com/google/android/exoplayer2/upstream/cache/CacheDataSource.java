package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class CacheDataSource implements h {
    private static final int A = -1;
    public static final int B = 0;
    public static final int C = 1;
    private static final long D = 102400;
    public static final long w = 2097152;
    public static final int x = 1;
    public static final int y = 2;
    public static final int z = 4;

    /* renamed from: b  reason: collision with root package name */
    private final Cache f5527b;

    /* renamed from: c  reason: collision with root package name */
    private final h f5528c;

    /* renamed from: d  reason: collision with root package name */
    private final h f5529d;
    private final h e;
    @Nullable
    private final a f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private h j;
    private boolean k;
    private Uri l;
    private Uri m;
    private int n;
    private String o;
    private long p;
    private long q;
    private d r;
    private boolean s;
    private boolean t;
    private long u;
    private long v;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface CacheIgnoredReason {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(int i);

        void a(long j, long j2);
    }

    public CacheDataSource(Cache cache, h hVar) {
        this(cache, hVar, 0, 2097152L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean b(java.io.IOException r1) {
        /*
        L_0x0000:
            if (r1 == 0) goto L_0x0014
            boolean r0 = r1 instanceof com.google.android.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto L_0x000f
            r0 = r1
            com.google.android.exoplayer2.upstream.DataSourceException r0 = (com.google.android.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto L_0x000f
            r1 = 1
            return r1
        L_0x000f:
            java.lang.Throwable r1 = r1.getCause()
            goto L_0x0000
        L_0x0014:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.b(java.io.IOException):boolean");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.h, com.google.android.exoplayer2.upstream.cache.d] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d() throws java.io.IOException {
        /*
            r4 = this;
            com.google.android.exoplayer2.upstream.h r0 = r4.j
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 0
            r2 = 0
            r0.close()     // Catch: all -> 0x001a
            r4.j = r2
            r4.k = r1
            com.google.android.exoplayer2.upstream.cache.d r0 = r4.r
            if (r0 == 0) goto L_0x0019
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.f5527b
            r1.b(r0)
            r4.r = r2
        L_0x0019:
            return
        L_0x001a:
            r0 = move-exception
            r4.j = r2
            r4.k = r1
            com.google.android.exoplayer2.upstream.cache.d r1 = r4.r
            if (r1 == 0) goto L_0x002a
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r4.f5527b
            r3.b(r1)
            r4.r = r2
        L_0x002a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.d():void");
    }

    private boolean e() {
        return this.j == this.e;
    }

    private boolean f() {
        return this.j == this.f5528c;
    }

    private boolean g() {
        return !f();
    }

    private boolean h() {
        return this.j == this.f5529d;
    }

    private void i() {
        a aVar = this.f;
        if (aVar != null && this.u > 0) {
            aVar.a(this.f5527b.b(), this.u);
            this.u = 0L;
        }
    }

    private void j() throws IOException {
        this.q = 0L;
        if (h()) {
            this.f5527b.a(this.o, this.p);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        try {
            this.o = e.a(dataSpec);
            this.l = dataSpec.f5500a;
            this.m = a(this.f5527b, this.o, this.l);
            this.n = dataSpec.g;
            this.p = dataSpec.f5503d;
            int b2 = b(dataSpec);
            this.t = b2 != -1;
            if (this.t) {
                a(b2);
            }
            if (dataSpec.e == -1 && !this.t) {
                this.q = this.f5527b.b(this.o);
                if (this.q != -1) {
                    this.q -= dataSpec.f5503d;
                    if (this.q <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                a(false);
                return this.q;
            }
            this.q = dataSpec.e;
            a(false);
            return this.q;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.m;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        this.l = null;
        this.m = null;
        i();
        try {
            d();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.q == 0) {
            return -1;
        }
        try {
            if (this.p >= this.v) {
                a(true);
            }
            int read = this.j.read(bArr, i, i2);
            if (read != -1) {
                if (f()) {
                    this.u += read;
                }
                long j = read;
                this.p += j;
                if (this.q != -1) {
                    this.q -= j;
                }
            } else if (this.k) {
                j();
            } else {
                if (this.q <= 0) {
                    if (this.q == -1) {
                    }
                }
                d();
                a(false);
                return read(bArr, i, i2);
            }
            return read;
        } catch (IOException e) {
            if (!this.k || !b(e)) {
                a(e);
                throw e;
            }
            j();
            return -1;
        }
    }

    public CacheDataSource(Cache cache, h hVar, int i) {
        this(cache, hVar, i, 2097152L);
    }

    public CacheDataSource(Cache cache, h hVar, int i, long j) {
        this(cache, hVar, new FileDataSource(), new CacheDataSink(cache, j), i, null);
    }

    public CacheDataSource(Cache cache, h hVar, h hVar2, g gVar, int i, @Nullable a aVar) {
        this.f5527b = cache;
        this.f5528c = hVar2;
        boolean z2 = false;
        this.g = (i & 1) != 0;
        this.h = (i & 2) != 0;
        this.i = (i & 4) != 0 ? true : z2;
        this.e = hVar;
        if (gVar != null) {
            this.f5529d = new v(hVar, gVar);
        } else {
            this.f5529d = null;
        }
        this.f = aVar;
    }

    private int b(DataSpec dataSpec) {
        if (!this.h || !this.s) {
            return (!this.i || dataSpec.e != -1) ? -1 : 1;
        }
        return 0;
    }

    private void a(boolean z2) throws IOException {
        d dVar;
        h hVar;
        DataSpec dataSpec;
        long j;
        if (this.t) {
            dVar = null;
        } else if (this.g) {
            try {
                dVar = this.f5527b.b(this.o, this.p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            dVar = this.f5527b.c(this.o, this.p);
        }
        if (dVar == null) {
            h hVar2 = this.e;
            dataSpec = new DataSpec(this.l, this.p, this.q, this.o, this.n);
            hVar = hVar2;
        } else if (dVar.r0) {
            Uri fromFile = Uri.fromFile(dVar.s0);
            long j2 = this.p - dVar.p0;
            long j3 = dVar.q0 - j2;
            long j4 = this.q;
            if (j4 != -1) {
                j3 = Math.min(j3, j4);
            }
            DataSpec dataSpec2 = new DataSpec(fromFile, this.p, j2, j3, this.o, this.n);
            hVar = this.f5528c;
            dataSpec = dataSpec2;
        } else {
            if (dVar.b()) {
                j = this.q;
            } else {
                j = dVar.q0;
                long j5 = this.q;
                if (j5 != -1) {
                    j = Math.min(j, j5);
                }
            }
            dataSpec = new DataSpec(this.l, this.p, j, this.o, this.n);
            hVar = this.f5529d;
            if (hVar == null) {
                hVar = this.e;
                this.f5527b.b(dVar);
                dVar = null;
            }
        }
        this.v = (this.t || hVar != this.e) ? Long.MAX_VALUE : this.p + D;
        if (z2) {
            com.google.android.exoplayer2.util.a.b(e());
            if (hVar != this.e) {
                try {
                    d();
                } catch (Throwable th) {
                    if (dVar.a()) {
                        this.f5527b.b(dVar);
                    }
                    throw th;
                }
            } else {
                return;
            }
        }
        if (dVar != null && dVar.a()) {
            this.r = dVar;
        }
        this.j = hVar;
        this.k = dataSpec.e == -1;
        long a2 = hVar.a(dataSpec);
        k kVar = new k();
        if (this.k && a2 != -1) {
            this.q = a2;
            j.a(kVar, this.p + this.q);
        }
        if (g()) {
            this.m = this.j.c();
            if (true ^ this.l.equals(this.m)) {
                j.a(kVar, this.m);
            } else {
                j.b(kVar);
            }
        }
        if (h()) {
            this.f5527b.a(this.o, kVar);
        }
    }

    private static Uri a(Cache cache, String str, Uri uri) {
        Uri b2 = j.b(cache.a(str));
        return b2 == null ? uri : b2;
    }

    private void a(IOException iOException) {
        if (f() || (iOException instanceof Cache.CacheException)) {
            this.s = true;
        }
    }

    private void a(int i) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }
}
