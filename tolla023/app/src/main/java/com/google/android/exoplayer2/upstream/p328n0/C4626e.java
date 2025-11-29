package com.google.android.exoplayer2.upstream.p328n0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4613m;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4605i0;
import com.google.android.exoplayer2.upstream.C4610k0;
import com.google.android.exoplayer2.upstream.C4651p;
import com.google.android.exoplayer2.upstream.C4653r;
import com.google.android.exoplayer2.upstream.C4668z;
import com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2465d0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.n0.e */
/* loaded from: classes.dex */
public final class C4626e implements AbstractC4649o {

    /* renamed from: b */
    private final AbstractC4620c f17618b;

    /* renamed from: c */
    private final AbstractC4649o f17619c;

    /* renamed from: d */
    private final AbstractC4649o f17620d;

    /* renamed from: e */
    private final AbstractC4649o f17621e;

    /* renamed from: f */
    private final AbstractC4633k f17622f;

    /* renamed from: g */
    private final AbstractC4627a f17623g;

    /* renamed from: h */
    private final boolean f17624h;

    /* renamed from: i */
    private final boolean f17625i;

    /* renamed from: j */
    private final boolean f17626j;

    /* renamed from: k */
    private Uri f17627k;

    /* renamed from: l */
    private C4653r f17628l;

    /* renamed from: m */
    private AbstractC4649o f17629m;

    /* renamed from: n */
    private boolean f17630n;

    /* renamed from: o */
    private long f17631o;

    /* renamed from: p */
    private long f17632p;

    /* renamed from: q */
    private C4634l f17633q;

    /* renamed from: r */
    private boolean f17634r;

    /* renamed from: s */
    private boolean f17635s;

    /* renamed from: t */
    private long f17636t;

    /* renamed from: u */
    private long f17637u;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC4627a {
        /* renamed from: a */
        void m12076a(int i);

        /* renamed from: b */
        void m12075b(long j, long j2);
    }

    public C4626e(AbstractC4620c abstractC4620c, AbstractC4649o abstractC4649o, AbstractC4649o abstractC4649o2, AbstractC4613m abstractC4613m, int i, AbstractC4627a abstractC4627a, AbstractC4633k abstractC4633k) {
        this(abstractC4620c, abstractC4649o, abstractC4649o2, abstractC4613m, abstractC4633k, i, null, 0, abstractC4627a);
    }

    private C4626e(AbstractC4620c abstractC4620c, AbstractC4649o abstractC4649o, AbstractC4649o abstractC4649o2, AbstractC4613m abstractC4613m, AbstractC4633k abstractC4633k, int i, C2465d0 c2465d0, int i2, AbstractC4627a abstractC4627a) {
        this.f17618b = abstractC4620c;
        this.f17619c = abstractC4649o2;
        this.f17622f = abstractC4633k == null ? AbstractC4633k.f17650a : abstractC4633k;
        boolean z = false;
        this.f17624h = (i & 1) != 0;
        this.f17625i = (i & 2) != 0;
        this.f17626j = (i & 4) != 0 ? true : z;
        C4610k0 c4610k0 = null;
        if (abstractC4649o != null) {
            abstractC4649o = c2465d0 != null ? new C4605i0(abstractC4649o, c2465d0, i2) : abstractC4649o;
            this.f17621e = abstractC4649o;
            if (abstractC4613m != null) {
                c4610k0 = new C4610k0(abstractC4649o, abstractC4613m);
            }
        } else {
            this.f17621e = C4668z.f17818b;
        }
        this.f17620d = c4610k0;
        this.f17623g = abstractC4627a;
    }

    /* renamed from: A */
    private int m12088A(C4653r c4653r) {
        if (!this.f17625i || !this.f17634r) {
            return (!this.f17626j || c4653r.f17721h != -1) ? -1 : 1;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.n0.l, com.google.android.exoplayer2.upstream.o] */
    /* renamed from: p */
    private void m12087p() {
        AbstractC4649o abstractC4649o = this.f17629m;
        if (abstractC4649o == null) {
            return;
        }
        try {
            abstractC4649o.close();
        } finally {
            this.f17629m = null;
            this.f17630n = false;
            C4634l c4634l = this.f17633q;
            if (c4634l != null) {
                this.f17618b.mo11960k(c4634l);
                this.f17633q = null;
            }
        }
    }

    /* renamed from: q */
    private static Uri m12086q(AbstractC4620c abstractC4620c, String str, Uri uri) {
        Uri m12003b = C4641o.m12003b(abstractC4620c.mo11969b(str));
        return m12003b != null ? m12003b : uri;
    }

    /* renamed from: r */
    private void m12085r(Throwable th) {
        if (m12083t() || (th instanceof AbstractC4620c.C4621a)) {
            this.f17634r = true;
        }
    }

    /* renamed from: s */
    private boolean m12084s() {
        return this.f17629m == this.f17621e;
    }

    /* renamed from: t */
    private boolean m12083t() {
        return this.f17629m == this.f17619c;
    }

    /* renamed from: u */
    private boolean m12082u() {
        return !m12083t();
    }

    /* renamed from: v */
    private boolean m12081v() {
        return this.f17629m == this.f17620d;
    }

    /* renamed from: w */
    private void m12080w() {
        AbstractC4627a abstractC4627a = this.f17623g;
        if (abstractC4627a == null || this.f17636t <= 0) {
            return;
        }
        abstractC4627a.m12075b(this.f17618b.mo11961j(), this.f17636t);
        this.f17636t = 0L;
    }

    /* renamed from: x */
    private void m12079x(int i) {
        AbstractC4627a abstractC4627a = this.f17623g;
        if (abstractC4627a != null) {
            abstractC4627a.m12076a(i);
        }
    }

    /* renamed from: y */
    private void m12078y(C4653r c4653r, boolean z) {
        C4634l mo11964g;
        long j;
        C4653r m11928a;
        AbstractC4649o abstractC4649o;
        Uri mo7984n;
        String str = (String) C2500p0.m18394i(c4653r.f17722i);
        Uri uri = null;
        if (this.f17635s) {
            mo11964g = null;
        } else if (this.f17624h) {
            try {
                mo11964g = this.f17618b.mo11964g(str, this.f17631o, this.f17632p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            mo11964g = this.f17618b.mo11966e(str, this.f17631o, this.f17632p);
        }
        if (mo11964g == null) {
            abstractC4649o = this.f17621e;
            m11928a = c4653r.m11934a().m11921h(this.f17631o).m11922g(this.f17632p).m11928a();
        } else if (mo11964g.f17654d) {
            Uri fromFile = Uri.fromFile((File) C2500p0.m18394i(mo11964g.f17655e));
            long j2 = mo11964g.f17652b;
            long j3 = this.f17631o - j2;
            long j4 = mo11964g.f17653c - j3;
            long j5 = this.f17632p;
            if (j5 != -1) {
                j4 = Math.min(j4, j5);
            }
            m11928a = c4653r.m11934a().m11920i(fromFile).m11918k(j2).m11921h(j3).m11922g(j4).m11928a();
            abstractC4649o = this.f17619c;
        } else {
            if (mo11964g.m12061c()) {
                j = this.f17632p;
            } else {
                j = mo11964g.f17653c;
                long j6 = this.f17632p;
                if (j6 != -1) {
                    j = Math.min(j, j6);
                }
            }
            m11928a = c4653r.m11934a().m11921h(this.f17631o).m11922g(j).m11928a();
            abstractC4649o = this.f17620d;
            if (abstractC4649o == null) {
                abstractC4649o = this.f17621e;
                this.f17618b.mo11960k(mo11964g);
                mo11964g = null;
            }
        }
        this.f17637u = (this.f17635s || abstractC4649o != this.f17621e) ? Long.MAX_VALUE : this.f17631o + 102400;
        if (z) {
            C2469f.m18566f(m12084s());
            if (abstractC4649o == this.f17621e) {
                return;
            }
            try {
                m12087p();
            } catch (Throwable th) {
                if (((C4634l) C2500p0.m18394i(mo11964g)).m12062b()) {
                    this.f17618b.mo11960k(mo11964g);
                }
                throw th;
            }
        }
        if (mo11964g != null && mo11964g.m12062b()) {
            this.f17633q = mo11964g;
        }
        this.f17629m = abstractC4649o;
        this.f17630n = m11928a.f17721h == -1;
        long mo7986a = abstractC4649o.mo7986a(m11928a);
        C4643q c4643q = new C4643q();
        if (this.f17630n && mo7986a != -1) {
            this.f17632p = mo7986a;
            C4643q.m11996g(c4643q, this.f17631o + mo7986a);
        }
        if (m12082u()) {
            this.f17627k = abstractC4649o.mo7984n();
            if (!c4653r.f17714a.equals(mo7984n)) {
                uri = this.f17627k;
            }
            C4643q.m11995h(c4643q, uri);
        }
        if (m12081v()) {
            this.f17618b.mo11968c(str, c4643q);
        }
    }

    /* renamed from: z */
    private void m12077z(String str) {
        this.f17632p = 0L;
        if (m12081v()) {
            C4643q c4643q = new C4643q();
            C4643q.m11996g(c4643q, this.f17631o);
            this.f17618b.mo11968c(str, c4643q);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        try {
            String mo12064a = this.f17622f.mo12064a(c4653r);
            C4653r m11928a = c4653r.m11934a().m11923f(mo12064a).m11928a();
            this.f17628l = m11928a;
            this.f17627k = m12086q(this.f17618b, mo12064a, m11928a.f17714a);
            this.f17631o = c4653r.f17720g;
            int m12088A = m12088A(c4653r);
            boolean z = m12088A != -1;
            this.f17635s = z;
            if (z) {
                m12079x(m12088A);
            }
            long j = c4653r.f17721h;
            if (j == -1 && !this.f17635s) {
                long m12004a = C4641o.m12004a(this.f17618b.mo11969b(mo12064a));
                this.f17632p = m12004a;
                if (m12004a != -1) {
                    long j2 = m12004a - c4653r.f17720g;
                    this.f17632p = j2;
                    if (j2 <= 0) {
                        throw new C4651p(0);
                    }
                }
                m12078y(m11928a, false);
                return this.f17632p;
            }
            this.f17632p = j;
            m12078y(m11928a, false);
            return this.f17632p;
        } catch (Throwable th) {
            m12085r(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17628l = null;
        this.f17627k = null;
        this.f17631o = 0L;
        m12080w();
        try {
            m12087p();
        } catch (Throwable th) {
            m12085r(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f17619c.mo11857d(abstractC4612l0);
        this.f17621e.mo11857d(abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        return m12082u() ? this.f17621e.mo7985j() : Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17627k;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        C4653r c4653r = (C4653r) C2469f.m18567e(this.f17628l);
        if (i2 == 0) {
            return 0;
        }
        if (this.f17632p == 0) {
            return -1;
        }
        try {
            if (this.f17631o >= this.f17637u) {
                m12078y(c4653r, true);
            }
            int read = ((AbstractC4649o) C2469f.m18567e(this.f17629m)).read(bArr, i, i2);
            if (read != -1) {
                if (m12083t()) {
                    this.f17636t += read;
                }
                long j = read;
                this.f17631o += j;
                long j2 = this.f17632p;
                if (j2 != -1) {
                    this.f17632p = j2 - j;
                }
            } else if (!this.f17630n) {
                long j3 = this.f17632p;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                m12087p();
                m12078y(c4653r, false);
                return read(bArr, i, i2);
            } else {
                m12077z((String) C2500p0.m18394i(c4653r.f17722i));
            }
            return read;
        } catch (IOException e) {
            if (!this.f17630n || !C4651p.m11937a(e)) {
                m12085r(e);
                throw e;
            }
            m12077z((String) C2500p0.m18394i(c4653r.f17722i));
            return -1;
        } catch (Throwable th) {
            m12085r(th);
            throw th;
        }
    }
}
