package com.google.android.exoplayer2.upstream.p324n0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4518m;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4510i0;
import com.google.android.exoplayer2.upstream.C4515k0;
import com.google.android.exoplayer2.upstream.C4556p;
import com.google.android.exoplayer2.upstream.C4558r;
import com.google.android.exoplayer2.upstream.C4573z;
import com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2423d0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.n0.e */
/* loaded from: classes.dex */
public final class C4531e implements AbstractC4554o {

    /* renamed from: b */
    private final AbstractC4525c f17432b;

    /* renamed from: c */
    private final AbstractC4554o f17433c;

    /* renamed from: d */
    private final AbstractC4554o f17434d;

    /* renamed from: e */
    private final AbstractC4554o f17435e;

    /* renamed from: f */
    private final AbstractC4538k f17436f;

    /* renamed from: g */
    private final AbstractC4532a f17437g;

    /* renamed from: h */
    private final boolean f17438h;

    /* renamed from: i */
    private final boolean f17439i;

    /* renamed from: j */
    private final boolean f17440j;

    /* renamed from: k */
    private Uri f17441k;

    /* renamed from: l */
    private C4558r f17442l;

    /* renamed from: m */
    private AbstractC4554o f17443m;

    /* renamed from: n */
    private boolean f17444n;

    /* renamed from: o */
    private long f17445o;

    /* renamed from: p */
    private long f17446p;

    /* renamed from: q */
    private C4539l f17447q;

    /* renamed from: r */
    private boolean f17448r;

    /* renamed from: s */
    private boolean f17449s;

    /* renamed from: t */
    private long f17450t;

    /* renamed from: u */
    private long f17451u;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC4532a {
        /* renamed from: a */
        void mo15788a(int i);

        /* renamed from: b */
        void mo15789b(long j, long j2);
    }

    public C4531e(AbstractC4525c abstractC4525c, AbstractC4554o abstractC4554o, AbstractC4554o abstractC4554o2, AbstractC4518m abstractC4518m, int i, AbstractC4532a abstractC4532a, AbstractC4538k abstractC4538k) {
        this(abstractC4525c, abstractC4554o, abstractC4554o2, abstractC4518m, abstractC4538k, i, null, 0, abstractC4532a);
    }

    private C4531e(AbstractC4525c abstractC4525c, AbstractC4554o abstractC4554o, AbstractC4554o abstractC4554o2, AbstractC4518m abstractC4518m, AbstractC4538k abstractC4538k, int i, C2423d0 c2423d0, int i2, AbstractC4532a abstractC4532a) {
        this.f17432b = abstractC4525c;
        this.f17433c = abstractC4554o2;
        this.f17436f = abstractC4538k == null ? AbstractC4538k.f17464a : abstractC4538k;
        boolean z = false;
        this.f17438h = (i & 1) != 0;
        this.f17439i = (i & 2) != 0;
        this.f17440j = (i & 4) != 0 ? true : z;
        C4515k0 c4515k0 = null;
        if (abstractC4554o != null) {
            abstractC4554o = c2423d0 != null ? new C4510i0(abstractC4554o, c2423d0, i2) : abstractC4554o;
            this.f17435e = abstractC4554o;
            if (abstractC4518m != null) {
                c4515k0 = new C4515k0(abstractC4554o, abstractC4518m);
            }
        } else {
            this.f17435e = C4573z.f17632b;
        }
        this.f17434d = c4515k0;
        this.f17437g = abstractC4532a;
    }

    /* renamed from: A */
    private int m19562A(C4558r c4558r) {
        if (!this.f17439i || !this.f17448r) {
            return (!this.f17440j || c4558r.f17535h != -1) ? -1 : 1;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.n0.l, com.google.android.exoplayer2.upstream.o] */
    /* renamed from: p */
    private void m19563p() {
        AbstractC4554o abstractC4554o = this.f17443m;
        if (abstractC4554o == null) {
            return;
        }
        try {
            abstractC4554o.close();
        } finally {
            this.f17443m = null;
            this.f17444n = false;
            C4539l c4539l = this.f17447q;
            if (c4539l != null) {
                this.f17432b.mo15781k(c4539l);
                this.f17447q = null;
            }
        }
    }

    /* renamed from: q */
    private static Uri m19564q(AbstractC4525c abstractC4525c, String str, Uri uri) {
        Uri m19670b = C4546o.m19670b(abstractC4525c.mo15772b(str));
        return m19670b != null ? m19670b : uri;
    }

    /* renamed from: r */
    private void m19565r(Throwable th) {
        if (m19567t() || (th instanceof AbstractC4525c.C4526a)) {
            this.f17448r = true;
        }
    }

    /* renamed from: s */
    private boolean m19566s() {
        return this.f17443m == this.f17435e;
    }

    /* renamed from: t */
    private boolean m19567t() {
        return this.f17443m == this.f17433c;
    }

    /* renamed from: u */
    private boolean m19568u() {
        return !m19567t();
    }

    /* renamed from: v */
    private boolean m19569v() {
        return this.f17443m == this.f17434d;
    }

    /* renamed from: w */
    private void m19570w() {
        AbstractC4532a abstractC4532a = this.f17437g;
        if (abstractC4532a == null || this.f17450t <= 0) {
            return;
        }
        abstractC4532a.mo15789b(this.f17432b.mo15780j(), this.f17450t);
        this.f17450t = 0L;
    }

    /* renamed from: x */
    private void m19571x(int i) {
        AbstractC4532a abstractC4532a = this.f17437g;
        if (abstractC4532a != null) {
            abstractC4532a.mo15788a(i);
        }
    }

    /* renamed from: y */
    private void m19572y(C4558r c4558r, boolean z) {
        C4539l mo15777g;
        long j;
        C4558r mo15866a;
        AbstractC4554o abstractC4554o;
        Uri mo7590n;
        String str = (String) C2458p0.m11962i(c4558r.f17536i);
        Uri uri = null;
        if (this.f17449s) {
            mo15777g = null;
        } else if (this.f17438h) {
            try {
                mo15777g = this.f17432b.mo15777g(str, this.f17445o, this.f17446p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            mo15777g = this.f17432b.mo15775e(str, this.f17445o, this.f17446p);
        }
        if (mo15777g == null) {
            abstractC4554o = this.f17435e;
            mo15866a = c4558r.mo15860a().mo15873h(this.f17445o).mo15872g(this.f17446p).mo15866a();
        } else if (mo15777g.f17468d) {
            Uri fromFile = Uri.fromFile((File) C2458p0.m11962i(mo15777g.f17469e));
            long j2 = mo15777g.f17466b;
            long j3 = this.f17445o - j2;
            long j4 = mo15777g.f17467c - j3;
            long j5 = this.f17446p;
            if (j5 != -1) {
                j4 = Math.min(j4, j5);
            }
            mo15866a = c4558r.mo15860a().mo15874i(fromFile).mo15876k(j2).mo15873h(j3).mo15872g(j4).mo15866a();
            abstractC4554o = this.f17433c;
        } else {
            if (mo15777g.mo15801c()) {
                j = this.f17446p;
            } else {
                j = mo15777g.f17467c;
                long j6 = this.f17446p;
                if (j6 != -1) {
                    j = Math.min(j, j6);
                }
            }
            mo15866a = c4558r.mo15860a().mo15873h(this.f17445o).mo15872g(j).mo15866a();
            abstractC4554o = this.f17434d;
            if (abstractC4554o == null) {
                abstractC4554o = this.f17435e;
                this.f17432b.mo15781k(mo15777g);
                mo15777g = null;
            }
        }
        this.f17451u = (this.f17449s || abstractC4554o != this.f17435e) ? Long.MAX_VALUE : this.f17445o + 102400;
        if (z) {
            C2427f.m11767f(m19566s());
            if (abstractC4554o == this.f17435e) {
                return;
            }
            try {
                m19563p();
            } catch (Throwable th) {
                if (((C4539l) C2458p0.m11962i(mo15777g)).mo15800b()) {
                    this.f17432b.mo15781k(mo15777g);
                }
                throw th;
            }
        }
        if (mo15777g != null && mo15777g.mo15800b()) {
            this.f17447q = mo15777g;
        }
        this.f17443m = abstractC4554o;
        this.f17444n = mo15866a.f17535h == -1;
        long mo7588a = abstractC4554o.mo7588a(mo15866a);
        C4548q c4548q = new C4548q();
        if (this.f17444n && mo7588a != -1) {
            this.f17446p = mo7588a;
            C4548q.m19674g(c4548q, this.f17445o + mo7588a);
        }
        if (m19568u()) {
            this.f17441k = abstractC4554o.mo7590n();
            if (!c4558r.f17528a.equals(mo7590n)) {
                uri = this.f17441k;
            }
            C4548q.m19675h(c4548q, uri);
        }
        if (m19569v()) {
            this.f17432b.mo15773c(str, c4548q);
        }
    }

    /* renamed from: z */
    private void m19573z(String str) {
        this.f17446p = 0L;
        if (m19569v()) {
            C4548q c4548q = new C4548q();
            C4548q.m19674g(c4548q, this.f17445o);
            this.f17432b.mo15773c(str, c4548q);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        try {
            String mo15769a = this.f17436f.mo15769a(c4558r);
            C4558r mo15866a = c4558r.mo15860a().mo15871f(mo15769a).mo15866a();
            this.f17442l = mo15866a;
            this.f17441k = m19564q(this.f17432b, mo15769a, mo15866a.f17528a);
            this.f17445o = c4558r.f17534g;
            int m19562A = m19562A(c4558r);
            boolean z = m19562A != -1;
            this.f17449s = z;
            if (z) {
                m19571x(m19562A);
            }
            long j = c4558r.f17535h;
            if (j == -1 && !this.f17449s) {
                long m19669a = C4546o.m19669a(this.f17432b.mo15772b(mo15769a));
                this.f17446p = m19669a;
                if (m19669a != -1) {
                    long j2 = m19669a - c4558r.f17534g;
                    this.f17446p = j2;
                    if (j2 <= 0) {
                        throw new C4556p(0);
                    }
                }
                m19572y(mo15866a, false);
                return this.f17446p;
            }
            this.f17446p = j;
            m19572y(mo15866a, false);
            return this.f17446p;
        } catch (Throwable th) {
            m19565r(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17442l = null;
        this.f17441k = null;
        this.f17445o = 0L;
        m19570w();
        try {
            m19563p();
        } catch (Throwable th) {
            m19565r(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f17433c.mo8484d(abstractC4517l0);
        this.f17435e.mo8484d(abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        return m19568u() ? this.f17435e.mo8485j() : Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17441k;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        C4558r c4558r = (C4558r) C2427f.m11766e(this.f17442l);
        if (i2 == 0) {
            return 0;
        }
        if (this.f17446p == 0) {
            return -1;
        }
        try {
            if (this.f17445o >= this.f17451u) {
                m19572y(c4558r, true);
            }
            int read = ((AbstractC4554o) C2427f.m11766e(this.f17443m)).read(bArr, i, i2);
            if (read != -1) {
                if (m19567t()) {
                    this.f17450t += read;
                }
                long j = read;
                this.f17445o += j;
                long j2 = this.f17446p;
                if (j2 != -1) {
                    this.f17446p = j2 - j;
                }
            } else if (!this.f17444n) {
                long j3 = this.f17446p;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                m19563p();
                m19572y(c4558r, false);
                return read(bArr, i, i2);
            } else {
                m19573z((String) C2458p0.m11962i(c4558r.f17536i));
            }
            return read;
        } catch (IOException e) {
            if (!this.f17444n || !C4556p.m19742a(e)) {
                m19565r(e);
                throw e;
            }
            m19573z((String) C2458p0.m11962i(c4558r.f17536i));
            return -1;
        } catch (Throwable th) {
            m19565r(th);
            throw th;
        }
    }
}
