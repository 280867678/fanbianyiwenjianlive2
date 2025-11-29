package tencent.p743x6;

import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p060b9.C1048c;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSink;
import tencent.p712w6.DataSourceException;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DummyDataSource;
import tencent.p712w6.FileDataSource;
import tencent.p712w6.TeeDataSource;
import tencent.p712w6.TransferListener;
import tencent.p743x6.AbstractC6734c;
import tencent.p774y6.C6958m0;
import tencent.p774y6.PriorityTaskManager;

/* renamed from: tencent.x6.e */
/* loaded from: classes.dex */
public final class CacheDataSource implements AbstractC6127k {

    /* renamed from: a */
    public final AbstractC6734c f25234a;

    /* renamed from: b */
    public final AbstractC6127k f25235b;

    /* renamed from: c */
    public final AbstractC6127k f25236c;

    /* renamed from: d */
    public final AbstractC6127k f25237d;

    /* renamed from: e */
    public final CacheKeyFactory f25238e;

    /* renamed from: f */
    public final AbstractC6739b f25239f;

    /* renamed from: g */
    public final boolean f25240g;

    /* renamed from: h */
    public final boolean f25241h;

    /* renamed from: i */
    public final boolean f25242i;

    /* renamed from: j */
    public Uri f25243j;

    /* renamed from: k */
    public DataSpec f25244k;

    /* renamed from: l */
    public DataSpec f25245l;

    /* renamed from: m */
    public AbstractC6127k f25246m;

    /* renamed from: n */
    public long f25247n;

    /* renamed from: o */
    public long f25248o;

    /* renamed from: p */
    public long f25249p;

    /* renamed from: q */
    public CacheSpan f25250q;

    /* renamed from: r */
    public boolean f25251r;

    /* renamed from: s */
    public boolean f25252s;

    /* renamed from: t */
    public long f25253t;

    /* renamed from: u */
    public long f25254u;

    /* compiled from: CacheDataSource.java */
    /* renamed from: tencent.x6.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC6739b {
        /* renamed from: a */
        void m1339a(int i);

        /* renamed from: b */
        void m1338b(long j, long j2);
    }

    /* compiled from: CacheDataSource.java */
    /* renamed from: tencent.x6.e$c */
    /* loaded from: classes.dex */
    public static final class C6740c implements AbstractC6127k.AbstractC6128a {

        /* renamed from: a */
        public AbstractC6734c f25255a;

        /* renamed from: b */
        public AbstractC6127k.AbstractC6128a f25256b = new FileDataSource.C6133a();

        /* renamed from: c */
        public CacheKeyFactory f25257c = C6732a.f25222b;

        /* renamed from: d */
        public AbstractC6127k.AbstractC6128a f25258d;

        /* renamed from: e */
        public int f25259e;

        public C6740c() {
            int i = CacheKeyFactory.f25265a;
        }

        @Override // tencent.p712w6.AbstractC6127k.AbstractC6128a
        public AbstractC6127k createDataSource() {
            AbstractC6127k.AbstractC6128a aVar = this.f25258d;
            CacheDataSink dVar = null;
            AbstractC6127k createDataSource = aVar != null ? aVar.createDataSource() : null;
            int i = this.f25259e;
            AbstractC6734c cVar = this.f25255a;
            Objects.requireNonNull(cVar);
            if (createDataSource != null) {
                dVar = new CacheDataSink(cVar, 5242880L, 20480);
            }
            return new CacheDataSource(cVar, createDataSource, this.f25256b.createDataSource(), dVar, this.f25257c, i, null, 0, null, null);
        }
    }

    public CacheDataSource(AbstractC6734c cVar, AbstractC6127k kVar, AbstractC6127k kVar2, DataSink jVar, CacheKeyFactory iVar, int i, PriorityTaskManager d0Var, int i2, AbstractC6739b bVar, C6738a aVar) {
        this.f25234a = cVar;
        this.f25235b = kVar2;
        if (iVar == null) {
            int i3 = CacheKeyFactory.f25265a;
            iVar = C6732a.f25222b;
        }
        this.f25238e = iVar;
        boolean z = false;
        this.f25240g = (i & 1) != 0;
        this.f25241h = (i & 2) != 0;
        this.f25242i = (i & 4) != 0 ? true : z;
        if (kVar != null) {
            this.f25237d = kVar;
            this.f25236c = jVar != null ? new TeeDataSource(kVar, jVar) : null;
        } else {
            this.f25237d = DummyDataSource.f23541a;
            this.f25236c = null;
        }
        this.f25239f = null;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        int i;
        AbstractC6739b bVar;
        try {
            Objects.requireNonNull((C6732a) this.f25238e);
            String str = mVar.f23481h;
            if (str == null) {
                str = mVar.f23474a.toString();
            }
            DataSpec.C6130b a = mVar.m1884a();
            a.f23491h = str;
            DataSpec a2 = a.m1879a();
            this.f25244k = a2;
            AbstractC6734c cVar = this.f25234a;
            Uri uri = a2.f23474a;
            byte[] bArr = ((DefaultContentMetadata) cVar.mo1297c(str)).f25301b.get("exo_redir");
            Uri uri2 = null;
            String str2 = bArr != null ? new String(bArr, C1048c.f5976c) : null;
            if (str2 != null) {
                uri2 = Uri.parse(str2);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.f25243j = uri;
            this.f25248o = mVar.f23479f;
            boolean z = true;
            if (!this.f25241h || !this.f25251r) {
                i = (!this.f25242i || mVar.f23480g != -1) ? -1 : 1;
            } else {
                i = 0;
            }
            if (i == -1) {
                z = false;
            }
            this.f25252s = z;
            if (z && (bVar = this.f25239f) != null) {
                bVar.m1339a(i);
            }
            if (this.f25252s) {
                this.f25249p = -1L;
            } else {
                long a3 = ContentMetadata.m1308a(this.f25234a.mo1297c(str));
                this.f25249p = a3;
                if (a3 != -1) {
                    long j = a3 - mVar.f23479f;
                    this.f25249p = j;
                    if (j < 0) {
                        throw new DataSourceException(0);
                    }
                }
            }
            long j2 = mVar.f23480g;
            if (j2 != -1) {
                long j3 = this.f25249p;
                if (j3 != -1) {
                    j2 = Math.min(j3, j2);
                }
                this.f25249p = j2;
            }
            long j4 = this.f25249p;
            if (j4 > 0 || j4 == -1) {
                m1340x(a2, false);
            }
            long j5 = mVar.f23480g;
            return j5 != -1 ? j5 : this.f25249p;
        } catch (Throwable th) {
            m1343u(th);
            throw th;
        }
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        DataSpec mVar = this.f25244k;
        Objects.requireNonNull(mVar);
        DataSpec mVar2 = this.f25245l;
        Objects.requireNonNull(mVar2);
        boolean z = false;
        if (i2 == 0) {
            return 0;
        }
        if (this.f25249p == 0) {
            return -1;
        }
        try {
            if (this.f25248o >= this.f25254u) {
                m1340x(mVar, true);
            }
            AbstractC6127k kVar = this.f25246m;
            Objects.requireNonNull(kVar);
            int c = kVar.mo225c(bArr, i, i2);
            if (c != -1) {
                if (m1342v()) {
                    this.f25253t += c;
                }
                long j = c;
                this.f25248o += j;
                this.f25247n += j;
                long j2 = this.f25249p;
                if (j2 != -1) {
                    this.f25249p = j2 - j;
                }
            } else {
                if (m1341w()) {
                    long j3 = mVar2.f23480g;
                    if (j3 == -1 || this.f25247n < j3) {
                        String str = mVar.f23481h;
                        int i3 = C6958m0.f26345a;
                        this.f25249p = 0L;
                        if (this.f25246m == this.f25236c) {
                            z = true;
                        }
                        if (z) {
                            ContentMetadataMutations nVar = new ContentMetadataMutations();
                            ContentMetadataMutations.m1307a(nVar, this.f25248o);
                            this.f25234a.mo1296d(str, nVar);
                        }
                    }
                }
                long j4 = this.f25249p;
                if (j4 <= 0) {
                    if (j4 == -1) {
                    }
                }
                m1344l();
                m1340x(mVar, false);
                return mo225c(bArr, i, i2);
            }
            return c;
        } catch (Throwable th) {
            m1343u(th);
            throw th;
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f25244k = null;
        this.f25243j = null;
        this.f25248o = 0L;
        AbstractC6739b bVar = this.f25239f;
        if (bVar != null && this.f25253t > 0) {
            bVar.m1338b(this.f25234a.mo1294f(), this.f25253t);
            this.f25253t = 0L;
        }
        try {
            m1344l();
        } catch (Throwable th) {
            m1343u(th);
            throw th;
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        if (m1341w()) {
            return this.f25237d.mo224i();
        }
        return Collections.emptyMap();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [tencent.w6.k, tencent.w6.m, tencent.x6.j] */
    /* renamed from: l */
    public final void m1344l() {
        AbstractC6127k kVar = this.f25246m;
        if (kVar != null) {
            try {
                kVar.close();
            } finally {
                this.f25245l = null;
                this.f25246m = null;
                CacheSpan jVar = this.f25250q;
                if (jVar != null) {
                    this.f25234a.mo1292h(jVar);
                    this.f25250q = null;
                }
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        this.f25235b.mo223m(d0Var);
        this.f25237d.mo223m(d0Var);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f25243j;
    }

    /* renamed from: u */
    public final void m1343u(Throwable th) {
        if (m1342v() || (th instanceof AbstractC6734c.C6735a)) {
            this.f25251r = true;
        }
    }

    /* renamed from: v */
    public final boolean m1342v() {
        return this.f25246m == this.f25235b;
    }

    /* renamed from: w */
    public final boolean m1341w() {
        return !m1342v();
    }

    /* renamed from: x */
    public final void m1340x(DataSpec mVar, boolean z) {
        CacheSpan jVar;
        DataSpec mVar2;
        AbstractC6127k kVar;
        String str = mVar.f23481h;
        int i = C6958m0.f26345a;
        if (this.f25252s) {
            jVar = null;
        } else if (this.f25240g) {
            try {
                jVar = this.f25234a.mo1289k(str, this.f25248o, this.f25249p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            jVar = this.f25234a.mo1293g(str, this.f25248o, this.f25249p);
        }
        boolean z2 = false;
        if (jVar == null) {
            kVar = this.f25237d;
            DataSpec.C6130b a = mVar.m1884a();
            a.f23489f = this.f25248o;
            a.f23490g = this.f25249p;
            mVar2 = a.m1879a();
        } else if (jVar.f25269d) {
            Uri fromFile = Uri.fromFile(jVar.f25270e);
            long j = jVar.f25267b;
            long j2 = this.f25248o - j;
            long j3 = jVar.f25268c - j2;
            long j4 = this.f25249p;
            if (j4 != -1) {
                j3 = Math.min(j3, j4);
            }
            DataSpec.C6130b a2 = mVar.m1884a();
            a2.f23484a = fromFile;
            a2.f23485b = j;
            a2.f23489f = j2;
            a2.f23490g = j3;
            mVar2 = a2.m1879a();
            kVar = this.f25235b;
        } else {
            long j5 = jVar.f25268c;
            if (j5 == -1) {
                j5 = this.f25249p;
            } else {
                long j6 = this.f25249p;
                if (j6 != -1) {
                    j5 = Math.min(j5, j6);
                }
            }
            DataSpec.C6130b a3 = mVar.m1884a();
            a3.f23489f = this.f25248o;
            a3.f23490g = j5;
            mVar2 = a3.m1879a();
            kVar = this.f25236c;
            if (kVar == null) {
                kVar = this.f25237d;
                this.f25234a.mo1292h(jVar);
                jVar = null;
            }
        }
        this.f25254u = (this.f25252s || kVar != this.f25237d) ? RecyclerView.FOREVER_NS : this.f25248o + 102400;
        if (z) {
            C5817h0.m2426r(this.f25246m == this.f25237d);
            if (kVar != this.f25237d) {
                try {
                    m1344l();
                } catch (Throwable th) {
                    if (!jVar.f25269d) {
                        this.f25234a.mo1292h(jVar);
                    }
                    throw th;
                }
            } else {
                return;
            }
        }
        if (jVar != null && (!jVar.f25269d)) {
            this.f25250q = jVar;
        }
        this.f25246m = kVar;
        this.f25245l = mVar2;
        this.f25247n = 0L;
        long a4 = kVar.mo226a(mVar2);
        ContentMetadataMutations nVar = new ContentMetadataMutations();
        if (mVar2.f23480g == -1 && a4 != -1) {
            this.f25249p = a4;
            ContentMetadataMutations.m1307a(nVar, this.f25248o + a4);
        }
        if (m1341w()) {
            Uri n = kVar.mo222n();
            this.f25243j = n;
            Uri uri = mVar.f23474a.equals(n) ^ true ? this.f25243j : null;
            if (uri == null) {
                nVar.f25298b.add("exo_redir");
                nVar.f25297a.remove("exo_redir");
            } else {
                String uri2 = uri.toString();
                Map<String, Object> map = nVar.f25297a;
                Objects.requireNonNull(uri2);
                map.put("exo_redir", uri2);
                nVar.f25298b.remove("exo_redir");
            }
        }
        if (this.f25246m == this.f25236c) {
            z2 = true;
        }
        if (z2) {
            this.f25234a.mo1296d(str, nVar);
        }
    }
}
