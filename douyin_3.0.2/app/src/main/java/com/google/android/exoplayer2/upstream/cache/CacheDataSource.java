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
    public static final long f18089a = 2097152;

    /* renamed from: b */
    public static final int f18090b = 1;

    /* renamed from: c */
    public static final int f18091c = 2;

    /* renamed from: d */
    public static final int f18092d = 4;

    /* renamed from: e */
    public static final int f18093e = 0;

    /* renamed from: f */
    public static final int f18094f = 1;

    /* renamed from: g */
    private static final int f18095g = -1;

    /* renamed from: h */
    private static final long f18096h = 102400;

    /* renamed from: A */
    private boolean f18097A;

    /* renamed from: B */
    private long f18098B;

    /* renamed from: C */
    private long f18099C;

    /* renamed from: i */
    private final Cache f18100i;

    /* renamed from: j */
    private final DataSource f18101j;

    /* renamed from: k */
    private final DataSource f18102k;

    /* renamed from: l */
    private final DataSource f18103l;
    @Nullable

    /* renamed from: m */
    private final AbstractC2481a f18104m;

    /* renamed from: n */
    private final boolean f18105n;

    /* renamed from: o */
    private final boolean f18106o;

    /* renamed from: p */
    private final boolean f18107p;

    /* renamed from: q */
    private DataSource f18108q;

    /* renamed from: r */
    private boolean f18109r;

    /* renamed from: s */
    private Uri f18110s;

    /* renamed from: t */
    private Uri f18111t;

    /* renamed from: u */
    private int f18112u;

    /* renamed from: v */
    private String f18113v;

    /* renamed from: w */
    private long f18114w;

    /* renamed from: x */
    private long f18115x;

    /* renamed from: y */
    private CacheSpan f18116y;

    /* renamed from: z */
    private boolean f18117z;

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
    public interface AbstractC2481a {
        /* renamed from: a */
        void m20606a(int i);

        /* renamed from: a */
        void m20605a(long j, long j2);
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

    public CacheDataSource(Cache cache, DataSource hVar, DataSource hVar2, DataSink gVar, int i, @Nullable AbstractC2481a aVar) {
        this.f18100i = cache;
        this.f18101j = hVar2;
        boolean z = false;
        this.f18105n = (i & 1) != 0;
        this.f18106o = (i & 2) != 0;
        this.f18107p = (i & 4) != 0 ? true : z;
        this.f18103l = hVar;
        if (gVar != null) {
            this.f18102k = new TeeDataSource(hVar, gVar);
        } else {
            this.f18102k = null;
        }
        this.f18104m = aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        try {
            this.f18113v = CacheUtil.m20599a(dataSpec);
            this.f18110s = dataSpec.f18002c;
            this.f18111t = m20618a(this.f18100i, this.f18113v, this.f18110s);
            this.f18112u = dataSpec.f18008i;
            this.f18114w = dataSpec.f18005f;
            int b = m20615b(dataSpec);
            this.f18097A = b != -1;
            if (this.f18097A) {
                m20619a(b);
            }
            if (dataSpec.f18006g == -1 && !this.f18097A) {
                this.f18115x = this.f18100i.mo20506b(this.f18113v);
                if (this.f18115x != -1) {
                    this.f18115x -= dataSpec.f18005f;
                    if (this.f18115x <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                m20616a(false);
                return this.f18115x;
            }
            this.f18115x = dataSpec.f18006g;
            m20616a(false);
            return this.f18115x;
        } catch (IOException e) {
            m20614b(e);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f18115x == 0) {
            return -1;
        }
        try {
            if (this.f18114w >= this.f18099C) {
                m20616a(true);
            }
            int a = this.f18108q.mo9034a(bArr, i, i2);
            if (a != -1) {
                if (m20610f()) {
                    this.f18098B += a;
                }
                long j = a;
                this.f18114w += j;
                if (this.f18115x != -1) {
                    this.f18115x -= j;
                }
            } else if (this.f18109r) {
                m20613c();
            } else {
                if (this.f18115x <= 0) {
                    if (this.f18115x == -1) {
                    }
                }
                m20608h();
                m20616a(false);
                return mo9034a(bArr, i, i2);
            }
            return a;
        } catch (IOException e) {
            if (!this.f18109r || !m20617a(e)) {
                m20614b(e);
                throw e;
            }
            m20613c();
            return -1;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18111t;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        this.f18110s = null;
        this.f18111t = null;
        m20607i();
        try {
            m20608h();
        } catch (IOException e) {
            m20614b(e);
            throw e;
        }
    }

    /* renamed from: a */
    private void m20616a(boolean z) throws IOException {
        CacheSpan dVar;
        DataSource hVar;
        DataSpec dataSpec;
        long j;
        if (this.f18097A) {
            dVar = null;
        } else if (this.f18105n) {
            try {
                dVar = this.f18100i.mo20515a(this.f18113v, this.f18114w);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            dVar = this.f18100i.mo20505b(this.f18113v, this.f18114w);
        }
        if (dVar == null) {
            DataSource hVar2 = this.f18103l;
            dataSpec = new DataSpec(this.f18110s, this.f18114w, this.f18115x, this.f18113v, this.f18112u);
            hVar = hVar2;
        } else if (dVar.f18130d) {
            Uri fromFile = Uri.fromFile(dVar.f18131e);
            long j2 = this.f18114w - dVar.f18128b;
            long j3 = dVar.f18129c - j2;
            long j4 = this.f18115x;
            DataSpec dataSpec2 = new DataSpec(fromFile, this.f18114w, j2, j4 != -1 ? Math.min(j3, j4) : j3, this.f18113v, this.f18112u);
            hVar = this.f18101j;
            dataSpec = dataSpec2;
        } else {
            if (dVar.m20603a()) {
                j = this.f18115x;
            } else {
                long j5 = dVar.f18129c;
                long j6 = this.f18115x;
                j = j6 != -1 ? Math.min(j5, j6) : j5;
            }
            dataSpec = new DataSpec(this.f18110s, this.f18114w, j, this.f18113v, this.f18112u);
            hVar = this.f18102k;
            if (hVar == null) {
                hVar = this.f18103l;
                this.f18100i.mo20522a(dVar);
                dVar = null;
            }
        }
        this.f18099C = (this.f18097A || hVar != this.f18103l) ? Long.MAX_VALUE : this.f18114w + f18096h;
        if (z) {
            Assertions.m20400b(m20611e());
            if (hVar != this.f18103l) {
                try {
                    m20608h();
                } catch (Throwable th) {
                    if (dVar.m20601b()) {
                        this.f18100i.mo20522a(dVar);
                    }
                    throw th;
                }
            } else {
                return;
            }
        }
        if (dVar != null && dVar.m20601b()) {
            this.f18116y = dVar;
        }
        this.f18108q = hVar;
        this.f18109r = dataSpec.f18006g == -1;
        long a = hVar.mo9037a(dataSpec);
        ContentMetadataMutations kVar = new ContentMetadataMutations();
        if (this.f18109r && a != -1) {
            this.f18115x = a;
            ContentMetadataInternal.m20553a(kVar, this.f18114w + this.f18115x);
        }
        if (m20612d()) {
            this.f18111t = this.f18108q.mo9033b();
            if (true ^ this.f18110s.equals(this.f18111t)) {
                ContentMetadataInternal.m20552a(kVar, this.f18111t);
            } else {
                ContentMetadataInternal.m20550b(kVar);
            }
        }
        if (m20609g()) {
            this.f18100i.mo20512a(this.f18113v, kVar);
        }
    }

    /* renamed from: c */
    private void m20613c() throws IOException {
        this.f18115x = 0L;
        if (m20609g()) {
            this.f18100i.mo20498c(this.f18113v, this.f18114w);
        }
    }

    /* renamed from: a */
    private static Uri m20618a(Cache cache, String str, Uri uri) {
        Uri b = ContentMetadataInternal.m20551b(cache.mo20499c(str));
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
    private static boolean m20617a(java.io.IOException r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.m20617a(java.io.IOException):boolean");
    }

    /* renamed from: d */
    private boolean m20612d() {
        return !m20610f();
    }

    /* renamed from: e */
    private boolean m20611e() {
        return this.f18108q == this.f18103l;
    }

    /* renamed from: f */
    private boolean m20610f() {
        return this.f18108q == this.f18101j;
    }

    /* renamed from: g */
    private boolean m20609g() {
        return this.f18108q == this.f18102k;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.h, com.google.android.exoplayer2.upstream.cache.d] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m20608h() throws java.io.IOException {
        /*
            r4 = this;
            com.google.android.exoplayer2.upstream.h r0 = r4.f18108q
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 0
            r2 = 0
            r0.mo9038a()     // Catch: all -> 0x001a
            r4.f18108q = r2
            r4.f18109r = r1
            com.google.android.exoplayer2.upstream.cache.d r0 = r4.f18116y
            if (r0 == 0) goto L_0x0019
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.f18100i
            r1.mo20522a(r0)
            r4.f18116y = r2
        L_0x0019:
            return
        L_0x001a:
            r0 = move-exception
            r4.f18108q = r2
            r4.f18109r = r1
            com.google.android.exoplayer2.upstream.cache.d r1 = r4.f18116y
            if (r1 == 0) goto L_0x002a
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r4.f18100i
            r3.mo20522a(r1)
            r4.f18116y = r2
        L_0x002a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.m20608h():void");
    }

    /* renamed from: b */
    private void m20614b(IOException iOException) {
        if (m20610f() || (iOException instanceof Cache.CacheException)) {
            this.f18117z = true;
        }
    }

    /* renamed from: b */
    private int m20615b(DataSpec dataSpec) {
        if (!this.f18106o || !this.f18117z) {
            return (!this.f18107p || dataSpec.f18006g != -1) ? -1 : 1;
        }
        return 0;
    }

    /* renamed from: a */
    private void m20619a(int i) {
        AbstractC2481a aVar = this.f18104m;
        if (aVar != null) {
            aVar.m20606a(i);
        }
    }

    /* renamed from: i */
    private void m20607i() {
        AbstractC2481a aVar = this.f18104m;
        if (aVar != null && this.f18098B > 0) {
            aVar.m20605a(this.f18100i.mo20502c(), this.f18098B);
            this.f18098B = 0L;
        }
    }
}
