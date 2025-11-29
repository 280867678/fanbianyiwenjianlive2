package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSink;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p217v0.TeeDataSource;

/* renamed from: e.j.a.a.v0.b0.c */
/* loaded from: classes.dex */
public final class CacheDataSource implements AbstractC4625j {

    /* renamed from: a */
    public final Cache f16209a;

    /* renamed from: b */
    public final AbstractC4625j f16210b;
    @Nullable

    /* renamed from: c */
    public final AbstractC4625j f16211c;

    /* renamed from: d */
    public final AbstractC4625j f16212d;

    /* renamed from: e */
    public final CacheKeyFactory f16213e;
    @Nullable

    /* renamed from: f */
    public final AbstractC4620a f16214f;

    /* renamed from: g */
    public final boolean f16215g;

    /* renamed from: h */
    public final boolean f16216h;

    /* renamed from: i */
    public final boolean f16217i;
    @Nullable

    /* renamed from: j */
    public AbstractC4625j f16218j;

    /* renamed from: k */
    public boolean f16219k;
    @Nullable

    /* renamed from: l */
    public Uri f16220l;
    @Nullable

    /* renamed from: m */
    public Uri f16221m;

    /* renamed from: n */
    public int f16222n;

    /* renamed from: o */
    public int f16223o;
    @Nullable

    /* renamed from: p */
    public String f16224p;

    /* renamed from: q */
    public long f16225q;

    /* renamed from: r */
    public long f16226r;
    @Nullable

    /* renamed from: s */
    public CacheSpan f16227s;

    /* renamed from: t */
    public boolean f16228t;

    /* renamed from: u */
    public boolean f16229u;

    /* renamed from: v */
    public long f16230v;

    /* renamed from: w */
    public long f16231w;

    /* compiled from: CacheDataSource.java */
    /* renamed from: e.j.a.a.v0.b0.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC4620a {
        /* renamed from: a */
        void m6574a(int i);

        /* renamed from: a */
        void m6573a(long j, long j2);
    }

    public CacheDataSource(Cache cache, AbstractC4625j jVar, AbstractC4625j jVar2, DataSink hVar, int i, @Nullable AbstractC4620a aVar) {
        this(cache, jVar, jVar2, hVar, i, aVar, null);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public void mo6399a(AbstractC4617a0 a0Var) {
        this.f16210b.mo6399a(a0Var);
        this.f16212d.mo6399a(a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f16221m;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [e.j.a.a.v0.j, e.j.a.a.v0.b0.g] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6581c() throws java.io.IOException {
        /*
            r4 = this;
            e.j.a.a.v0.j r0 = r4.f16218j
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 0
            r2 = 0
            r0.close()     // Catch: all -> 0x001a
            r4.f16218j = r2
            r4.f16219k = r1
            e.j.a.a.v0.b0.g r0 = r4.f16227s
            if (r0 == 0) goto L_0x0019
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.f16209a
            r1.mo6494b(r0)
            r4.f16227s = r2
        L_0x0019:
            return
        L_0x001a:
            r0 = move-exception
            r4.f16218j = r2
            r4.f16219k = r1
            e.j.a.a.v0.b0.g r1 = r4.f16227s
            if (r1 == 0) goto L_0x002a
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r4.f16209a
            r3.mo6494b(r1)
            r4.f16227s = r2
        L_0x002a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p217v0.p218b0.CacheDataSource.m6581c():void");
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws IOException {
        this.f16220l = null;
        this.f16221m = null;
        this.f16222n = 1;
        m6576h();
        try {
            m6581c();
        } catch (IOException e) {
            m6585a(e);
            throw e;
        }
    }

    /* renamed from: d */
    public final boolean m6580d() {
        return this.f16218j == this.f16212d;
    }

    /* renamed from: e */
    public final boolean m6579e() {
        return this.f16218j == this.f16210b;
    }

    /* renamed from: f */
    public final boolean m6578f() {
        return !m6579e();
    }

    /* renamed from: g */
    public final boolean m6577g() {
        return this.f16218j == this.f16211c;
    }

    /* renamed from: h */
    public final void m6576h() {
        AbstractC4620a aVar = this.f16214f;
        if (aVar != null && this.f16230v > 0) {
            aVar.m6573a(this.f16209a.mo6495b(), this.f16230v);
            this.f16230v = 0L;
        }
    }

    /* renamed from: i */
    public final void m6575i() throws IOException {
        this.f16226r = 0L;
        if (m6577g()) {
            this.f16209a.mo6498a(this.f16224p, this.f16225q);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f16226r == 0) {
            return -1;
        }
        try {
            if (this.f16225q >= this.f16231w) {
                m6584a(true);
            }
            int read = this.f16218j.read(bArr, i, i2);
            if (read != -1) {
                if (m6579e()) {
                    this.f16230v += read;
                }
                long j = read;
                this.f16225q += j;
                if (this.f16226r != -1) {
                    this.f16226r -= j;
                }
            } else if (this.f16219k) {
                m6575i();
            } else {
                if (this.f16226r <= 0) {
                    if (this.f16226r == -1) {
                    }
                }
                m6581c();
                m6584a(false);
                return read(bArr, i, i2);
            }
            return read;
        } catch (IOException e) {
            if (!this.f16219k || !m6582b(e)) {
                m6585a(e);
                throw e;
            }
            m6575i();
            return -1;
        }
    }

    public CacheDataSource(Cache cache, AbstractC4625j jVar, AbstractC4625j jVar2, DataSink hVar, int i, @Nullable AbstractC4620a aVar, @Nullable CacheKeyFactory fVar) {
        this.f16209a = cache;
        this.f16210b = jVar2;
        this.f16213e = fVar == null ? C4621h.f16244a : fVar;
        boolean z = false;
        this.f16215g = (i & 1) != 0;
        this.f16216h = (i & 2) != 0;
        this.f16217i = (i & 4) != 0 ? true : z;
        this.f16212d = jVar;
        if (hVar != null) {
            this.f16211c = new TeeDataSource(jVar, hVar);
        } else {
            this.f16211c = null;
        }
        this.f16214f = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m6582b(java.io.IOException r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p217v0.p218b0.CacheDataSource.m6582b(java.io.IOException):boolean");
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws IOException {
        try {
            this.f16224p = this.f16213e.mo6572a(lVar);
            this.f16220l = lVar.f16295a;
            this.f16221m = m6586a(this.f16209a, this.f16224p, this.f16220l);
            this.f16222n = lVar.f16296b;
            this.f16223o = lVar.f16302h;
            this.f16225q = lVar.f16299e;
            int b = m6583b(lVar);
            this.f16229u = b != -1;
            if (this.f16229u) {
                m6587a(b);
            }
            if (lVar.f16300f == -1 && !this.f16229u) {
                this.f16226r = this.f16209a.mo6490b(this.f16224p);
                if (this.f16226r != -1) {
                    this.f16226r -= lVar.f16299e;
                    if (this.f16226r <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                m6584a(false);
                return this.f16226r;
            }
            this.f16226r = lVar.f16300f;
            m6584a(false);
            return this.f16226r;
        } catch (IOException e) {
            m6585a(e);
            throw e;
        }
    }

    /* renamed from: b */
    public final int m6583b(DataSpec lVar) {
        if (!this.f16216h || !this.f16228t) {
            return (!this.f16217i || lVar.f16300f != -1) ? -1 : 1;
        }
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public Map<String, List<String>> mo6400a() {
        if (m6578f()) {
            return this.f16212d.mo6400a();
        }
        return Collections.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6584a(boolean r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p217v0.p218b0.CacheDataSource.m6584a(boolean):void");
    }

    /* renamed from: a */
    public static Uri m6586a(Cache cache, String str, Uri uri) {
        Uri b = ContentMetadataInternal.m6529b(cache.mo6499a(str));
        return b == null ? uri : b;
    }

    /* renamed from: a */
    public final void m6585a(IOException iOException) {
        if (m6579e() || (iOException instanceof Cache.CacheException)) {
            this.f16228t = true;
        }
    }

    /* renamed from: a */
    public final void m6587a(int i) {
        AbstractC4620a aVar = this.f16214f;
        if (aVar != null) {
            aVar.m6574a(i);
        }
    }
}
