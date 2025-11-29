package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TeeDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class CacheDataSource implements DataSource {

    /* renamed from: a */
    public static final long f20115a = 2097152;

    /* renamed from: b */
    public static final int f20116b = 1;

    /* renamed from: c */
    public static final int f20117c = 2;

    /* renamed from: d */
    public static final int f20118d = 4;

    /* renamed from: e */
    public static final int f20119e = 0;

    /* renamed from: f */
    public static final int f20120f = 1;

    /* renamed from: g */
    private static final int f20121g = -1;

    /* renamed from: h */
    private static final long f20122h = 102400;

    /* renamed from: A */
    private boolean f20123A;

    /* renamed from: B */
    private long f20124B;

    /* renamed from: C */
    private long f20125C;

    /* renamed from: i */
    private final Cache f20126i;

    /* renamed from: j */
    private final DataSource f20127j;

    /* renamed from: k */
    private final DataSource f20128k;

    /* renamed from: l */
    private final DataSource f20129l;
    @Nullable

    /* renamed from: m */
    private final AbstractC2843a f20130m;

    /* renamed from: n */
    private final boolean f20131n;

    /* renamed from: o */
    private final boolean f20132o;

    /* renamed from: p */
    private final boolean f20133p;

    /* renamed from: q */
    private DataSource f20134q;

    /* renamed from: r */
    private boolean f20135r;

    /* renamed from: s */
    private Uri f20136s;

    /* renamed from: t */
    private Uri f20137t;

    /* renamed from: u */
    private int f20138u;

    /* renamed from: v */
    private String f20139v;

    /* renamed from: w */
    private long f20140w;

    /* renamed from: x */
    private long f20141x;

    /* renamed from: y */
    private CacheSpan f20142y;

    /* renamed from: z */
    private boolean f20143z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface CacheIgnoredReason {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* renamed from: com.google.android.exoplayer2.upstream.cache.CacheDataSource$a */
    /* loaded from: classes.dex */
    public interface AbstractC2843a {
        /* renamed from: a */
        void m23191a(int i);

        /* renamed from: a */
        void m23190a(long j, long j2);
    }

    public CacheDataSource(Cache cache, DataSource hVar) {
        this(cache, hVar, 0, 2097152L);
    }

    public CacheDataSource(Cache cache, DataSource hVar, int i) {
        this(cache, hVar, i, 2097152L);
    }

    public CacheDataSource(Cache cache, DataSource hVar, int i, long j) {
        this(cache, hVar, new FileDataSource(), new CacheDataSink(cache, j), i, null);
    }

    public CacheDataSource(Cache cache, DataSource hVar, DataSource hVar2, DataSink gVar, int i, @Nullable AbstractC2843a aVar) {
        this.f20126i = cache;
        this.f20127j = hVar2;
        boolean z = false;
        this.f20131n = (i & 1) != 0;
        this.f20132o = (i & 2) != 0;
        this.f20133p = (i & 4) != 0 ? true : z;
        this.f20129l = hVar;
        if (gVar != null) {
            this.f20128k = new TeeDataSource(hVar, gVar);
        } else {
            this.f20128k = null;
        }
        this.f20130m = aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        try {
            this.f20139v = CacheUtil.m23184a(dataSpec);
            this.f20136s = dataSpec.f20028c;
            this.f20137t = m23203a(this.f20126i, this.f20139v, this.f20136s);
            this.f20138u = dataSpec.f20034i;
            this.f20140w = dataSpec.f20031f;
            int b = m23200b(dataSpec);
            this.f20123A = b != -1;
            if (this.f20123A) {
                m23204a(b);
            }
            if (dataSpec.f20032g == -1 && !this.f20123A) {
                this.f20141x = this.f20126i.mo23091b(this.f20139v);
                if (this.f20141x != -1) {
                    this.f20141x -= dataSpec.f20031f;
                    if (this.f20141x <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                m23201a(false);
                return this.f20141x;
            }
            this.f20141x = dataSpec.f20032g;
            m23201a(false);
            return this.f20141x;
        } catch (IOException e) {
            m23199b(e);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f20141x == 0) {
            return -1;
        }
        try {
            if (this.f20140w >= this.f20125C) {
                m23201a(true);
            }
            int a = this.f20134q.mo11331a(bArr, i, i2);
            if (a != -1) {
                if (m23195f()) {
                    this.f20124B += a;
                }
                long j = a;
                this.f20140w += j;
                if (this.f20141x != -1) {
                    this.f20141x -= j;
                }
            } else if (this.f20135r) {
                m23198c();
            } else {
                if (this.f20141x <= 0) {
                    if (this.f20141x == -1) {
                    }
                }
                m23193h();
                m23201a(false);
                return mo11331a(bArr, i, i2);
            }
            return a;
        } catch (IOException e) {
            if (!this.f20135r || !m23202a(e)) {
                m23199b(e);
                throw e;
            }
            m23198c();
            return -1;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20137t;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        this.f20136s = null;
        this.f20137t = null;
        m23192i();
        try {
            m23193h();
        } catch (IOException e) {
            m23199b(e);
            throw e;
        }
    }

    /* renamed from: a */
    private void m23201a(boolean z) throws IOException {
        CacheSpan dVar;
        DataSource hVar;
        DataSpec dataSpec;
        long j;
        if (this.f20123A) {
            dVar = null;
        } else if (this.f20131n) {
            try {
                dVar = this.f20126i.mo23100a(this.f20139v, this.f20140w);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            dVar = this.f20126i.mo23090b(this.f20139v, this.f20140w);
        }
        if (dVar == null) {
            DataSource hVar2 = this.f20129l;
            dataSpec = new DataSpec(this.f20136s, this.f20140w, this.f20141x, this.f20139v, this.f20138u);
            hVar = hVar2;
        } else if (dVar.f20156d) {
            Uri fromFile = Uri.fromFile(dVar.f20157e);
            long j2 = this.f20140w - dVar.f20154b;
            long j3 = dVar.f20155c - j2;
            long j4 = this.f20141x;
            DataSpec dataSpec2 = new DataSpec(fromFile, this.f20140w, j2, j4 != -1 ? Math.min(j3, j4) : j3, this.f20139v, this.f20138u);
            hVar = this.f20127j;
            dataSpec = dataSpec2;
        } else {
            if (dVar.m23188a()) {
                j = this.f20141x;
            } else {
                long j5 = dVar.f20155c;
                long j6 = this.f20141x;
                j = j6 != -1 ? Math.min(j5, j6) : j5;
            }
            dataSpec = new DataSpec(this.f20136s, this.f20140w, j, this.f20139v, this.f20138u);
            hVar = this.f20128k;
            if (hVar == null) {
                hVar = this.f20129l;
                this.f20126i.mo23107a(dVar);
                dVar = null;
            }
        }
        this.f20125C = (this.f20123A || hVar != this.f20129l) ? Long.MAX_VALUE : this.f20140w + f20122h;
        if (z) {
            Assertions.m22985b(m23196e());
            if (hVar != this.f20129l) {
                try {
                    m23193h();
                } catch (Throwable th) {
                    if (dVar.m23186b()) {
                        this.f20126i.mo23107a(dVar);
                    }
                    throw th;
                }
            } else {
                return;
            }
        }
        if (dVar != null && dVar.m23186b()) {
            this.f20142y = dVar;
        }
        this.f20134q = hVar;
        this.f20135r = dataSpec.f20032g == -1;
        long a = hVar.mo11334a(dataSpec);
        ContentMetadataMutations kVar = new ContentMetadataMutations();
        if (this.f20135r && a != -1) {
            this.f20141x = a;
            ContentMetadataInternal.m23138a(kVar, this.f20140w + this.f20141x);
        }
        if (m23197d()) {
            this.f20137t = this.f20134q.mo11330b();
            if (true ^ this.f20136s.equals(this.f20137t)) {
                ContentMetadataInternal.m23137a(kVar, this.f20137t);
            } else {
                ContentMetadataInternal.m23135b(kVar);
            }
        }
        if (m23194g()) {
            this.f20126i.mo23097a(this.f20139v, kVar);
        }
    }

    /* renamed from: c */
    private void m23198c() throws IOException {
        this.f20141x = 0L;
        if (m23194g()) {
            this.f20126i.mo23083c(this.f20139v, this.f20140w);
        }
    }

    /* renamed from: a */
    private static Uri m23203a(Cache cache, String str, Uri uri) {
        Uri b = ContentMetadataInternal.m23136b(cache.mo23084c(str));
        return b == null ? uri : b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m23202a(java.io.IOException r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.m23202a(java.io.IOException):boolean");
    }

    /* renamed from: d */
    private boolean m23197d() {
        return !m23195f();
    }

    /* renamed from: e */
    private boolean m23196e() {
        return this.f20134q == this.f20129l;
    }

    /* renamed from: f */
    private boolean m23195f() {
        return this.f20134q == this.f20127j;
    }

    /* renamed from: g */
    private boolean m23194g() {
        return this.f20134q == this.f20128k;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.h, com.google.android.exoplayer2.upstream.cache.d] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m23193h() throws java.io.IOException {
        /*
            r4 = this;
            com.google.android.exoplayer2.upstream.h r0 = r4.f20134q
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 0
            r2 = 0
            r0.mo11335a()     // Catch: all -> 0x001a
            r4.f20134q = r2
            r4.f20135r = r1
            com.google.android.exoplayer2.upstream.cache.d r0 = r4.f20142y
            if (r0 == 0) goto L_0x0019
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.f20126i
            r1.mo23107a(r0)
            r4.f20142y = r2
        L_0x0019:
            return
        L_0x001a:
            r0 = move-exception
            r4.f20134q = r2
            r4.f20135r = r1
            com.google.android.exoplayer2.upstream.cache.d r1 = r4.f20142y
            if (r1 == 0) goto L_0x002a
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r4.f20126i
            r3.mo23107a(r1)
            r4.f20142y = r2
        L_0x002a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.m23193h():void");
    }

    /* renamed from: b */
    private void m23199b(IOException iOException) {
        if (m23195f() || (iOException instanceof Cache.CacheException)) {
            this.f20143z = true;
        }
    }

    /* renamed from: b */
    private int m23200b(DataSpec dataSpec) {
        if (!this.f20132o || !this.f20143z) {
            return (!this.f20133p || dataSpec.f20032g != -1) ? -1 : 1;
        }
        return 0;
    }

    /* renamed from: a */
    private void m23204a(int i) {
        AbstractC2843a aVar = this.f20130m;
        if (aVar != null) {
            aVar.m23191a(i);
        }
    }

    /* renamed from: i */
    private void m23192i() {
        AbstractC2843a aVar = this.f20130m;
        if (aVar != null && this.f20124B > 0) {
            aVar.m23190a(this.f20126i.mo23087c(), this.f20124B);
            this.f20124B = 0L;
        }
    }
}
