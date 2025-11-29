package com.google.android.exoplayer2.upstream.p323n0;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4540m;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4532i0;
import com.google.android.exoplayer2.upstream.C4537k0;
import com.google.android.exoplayer2.upstream.C4578p;
import com.google.android.exoplayer2.upstream.C4580r;
import com.google.android.exoplayer2.upstream.C4595z;
import com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2441d0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.n0.e */
/* loaded from: classes.dex */
public final class C4553e implements AbstractC4576o {

    /* renamed from: b */
    private final AbstractC4547c f17445b;

    /* renamed from: c */
    private final AbstractC4576o f17446c;

    /* renamed from: d */
    private final AbstractC4576o f17447d;

    /* renamed from: e */
    private final AbstractC4576o f17448e;

    /* renamed from: f */
    private final AbstractC4560k f17449f;

    /* renamed from: g */
    private final AbstractC4554a f17450g;

    /* renamed from: h */
    private final boolean f17451h;

    /* renamed from: i */
    private final boolean f17452i;

    /* renamed from: j */
    private final boolean f17453j;

    /* renamed from: k */
    private Uri f17454k;

    /* renamed from: l */
    private C4580r f17455l;

    /* renamed from: m */
    private AbstractC4576o f17456m;

    /* renamed from: n */
    private boolean f17457n;

    /* renamed from: o */
    private long f17458o;

    /* renamed from: p */
    private long f17459p;

    /* renamed from: q */
    private C4561l f17460q;

    /* renamed from: r */
    private boolean f17461r;

    /* renamed from: s */
    private boolean f17462s;

    /* renamed from: t */
    private long f17463t;

    /* renamed from: u */
    private long f17464u;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC4554a {
        /* renamed from: a */
        void m11166a(int i);

        /* renamed from: b */
        void m11165b(long j, long j2);
    }

    public C4553e(AbstractC4547c abstractC4547c, AbstractC4576o abstractC4576o, AbstractC4576o abstractC4576o2, AbstractC4540m abstractC4540m, int i, AbstractC4554a abstractC4554a, AbstractC4560k abstractC4560k) {
        this(abstractC4547c, abstractC4576o, abstractC4576o2, abstractC4540m, abstractC4560k, i, null, 0, abstractC4554a);
    }

    private C4553e(AbstractC4547c abstractC4547c, AbstractC4576o abstractC4576o, AbstractC4576o abstractC4576o2, AbstractC4540m abstractC4540m, AbstractC4560k abstractC4560k, int i, C2441d0 c2441d0, int i2, AbstractC4554a abstractC4554a) {
        this.f17445b = abstractC4547c;
        this.f17446c = abstractC4576o2;
        this.f17449f = abstractC4560k == null ? AbstractC4560k.f17477a : abstractC4560k;
        boolean z = false;
        this.f17451h = (i & 1) != 0;
        this.f17452i = (i & 2) != 0;
        this.f17453j = (i & 4) != 0 ? true : z;
        C4537k0 c4537k0 = null;
        if (abstractC4576o != null) {
            abstractC4576o = c2441d0 != null ? new C4532i0(abstractC4576o, c2441d0, i2) : abstractC4576o;
            this.f17448e = abstractC4576o;
            if (abstractC4540m != null) {
                c4537k0 = new C4537k0(abstractC4576o, abstractC4540m);
            }
        } else {
            this.f17448e = C4595z.f17645b;
        }
        this.f17447d = c4537k0;
        this.f17450g = abstractC4554a;
    }

    /* renamed from: A */
    private int m11178A(C4580r c4580r) {
        if (!this.f17452i || !this.f17461r) {
            return (!this.f17453j || c4580r.f17548h != -1) ? -1 : 1;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.n0.l, com.google.android.exoplayer2.upstream.o] */
    /* renamed from: p */
    private void m11177p() {
        AbstractC4576o abstractC4576o = this.f17456m;
        if (abstractC4576o == null) {
            return;
        }
        try {
            abstractC4576o.close();
        } finally {
            this.f17456m = null;
            this.f17457n = false;
            C4561l c4561l = this.f17460q;
            if (c4561l != null) {
                this.f17445b.mo11050k(c4561l);
                this.f17460q = null;
            }
        }
    }

    /* renamed from: q */
    private static Uri m11176q(AbstractC4547c abstractC4547c, String str, Uri uri) {
        Uri m11093b = C4568o.m11093b(abstractC4547c.mo11059b(str));
        return m11093b != null ? m11093b : uri;
    }

    /* renamed from: r */
    private void m11175r(Throwable th) {
        if (m11173t() || (th instanceof AbstractC4547c.C4548a)) {
            this.f17461r = true;
        }
    }

    /* renamed from: s */
    private boolean m11174s() {
        return this.f17456m == this.f17448e;
    }

    /* renamed from: t */
    private boolean m11173t() {
        return this.f17456m == this.f17446c;
    }

    /* renamed from: u */
    private boolean m11172u() {
        return !m11173t();
    }

    /* renamed from: v */
    private boolean m11171v() {
        return this.f17456m == this.f17447d;
    }

    /* renamed from: w */
    private void m11170w() {
        AbstractC4554a abstractC4554a = this.f17450g;
        if (abstractC4554a == null || this.f17463t <= 0) {
            return;
        }
        abstractC4554a.m11165b(this.f17445b.mo11051j(), this.f17463t);
        this.f17463t = 0L;
    }

    /* renamed from: x */
    private void m11169x(int i) {
        AbstractC4554a abstractC4554a = this.f17450g;
        if (abstractC4554a != null) {
            abstractC4554a.m11166a(i);
        }
    }

    /* renamed from: y */
    private void m11168y(C4580r c4580r, boolean z) {
        C4561l mo11054g;
        long j;
        C4580r m11018a;
        AbstractC4576o abstractC4576o;
        Uri mo7223n;
        String str = (String) C2476p0.m17387i(c4580r.f17549i);
        Uri uri = null;
        if (this.f17462s) {
            mo11054g = null;
        } else if (this.f17451h) {
            try {
                mo11054g = this.f17445b.mo11054g(str, this.f17458o, this.f17459p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            mo11054g = this.f17445b.mo11056e(str, this.f17458o, this.f17459p);
        }
        if (mo11054g == null) {
            abstractC4576o = this.f17448e;
            m11018a = c4580r.m11024a().m11011h(this.f17458o).m11012g(this.f17459p).m11018a();
        } else if (mo11054g.f17481d) {
            Uri fromFile = Uri.fromFile((File) C2476p0.m17387i(mo11054g.f17482e));
            long j2 = mo11054g.f17479b;
            long j3 = this.f17458o - j2;
            long j4 = mo11054g.f17480c - j3;
            long j5 = this.f17459p;
            if (j5 != -1) {
                j4 = Math.min(j4, j5);
            }
            m11018a = c4580r.m11024a().m11010i(fromFile).m11008k(j2).m11011h(j3).m11012g(j4).m11018a();
            abstractC4576o = this.f17446c;
        } else {
            if (mo11054g.m11151c()) {
                j = this.f17459p;
            } else {
                j = mo11054g.f17480c;
                long j6 = this.f17459p;
                if (j6 != -1) {
                    j = Math.min(j, j6);
                }
            }
            m11018a = c4580r.m11024a().m11011h(this.f17458o).m11012g(j).m11018a();
            abstractC4576o = this.f17447d;
            if (abstractC4576o == null) {
                abstractC4576o = this.f17448e;
                this.f17445b.mo11050k(mo11054g);
                mo11054g = null;
            }
        }
        this.f17464u = (this.f17462s || abstractC4576o != this.f17448e) ? Long.MAX_VALUE : this.f17458o + 102400;
        if (z) {
            C2445f.m17559f(m11174s());
            if (abstractC4576o == this.f17448e) {
                return;
            }
            try {
                m11177p();
            } catch (Throwable th) {
                if (((C4561l) C2476p0.m17387i(mo11054g)).m11152b()) {
                    this.f17445b.mo11050k(mo11054g);
                }
                throw th;
            }
        }
        if (mo11054g != null && mo11054g.m11152b()) {
            this.f17460q = mo11054g;
        }
        this.f17456m = abstractC4576o;
        this.f17457n = m11018a.f17548h == -1;
        long mo7225a = abstractC4576o.mo7225a(m11018a);
        C4570q c4570q = new C4570q();
        if (this.f17457n && mo7225a != -1) {
            this.f17459p = mo7225a;
            C4570q.m11086g(c4570q, this.f17458o + mo7225a);
        }
        if (m11172u()) {
            this.f17454k = abstractC4576o.mo7223n();
            if (!c4580r.f17541a.equals(mo7223n)) {
                uri = this.f17454k;
            }
            C4570q.m11085h(c4570q, uri);
        }
        if (m11171v()) {
            this.f17445b.mo11058c(str, c4570q);
        }
    }

    /* renamed from: z */
    private void m11167z(String str) {
        this.f17459p = 0L;
        if (m11171v()) {
            C4570q c4570q = new C4570q();
            C4570q.m11086g(c4570q, this.f17458o);
            this.f17445b.mo11058c(str, c4570q);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        try {
            String mo11154a = this.f17449f.mo11154a(c4580r);
            C4580r m11018a = c4580r.m11024a().m11013f(mo11154a).m11018a();
            this.f17455l = m11018a;
            this.f17454k = m11176q(this.f17445b, mo11154a, m11018a.f17541a);
            this.f17458o = c4580r.f17547g;
            int m11178A = m11178A(c4580r);
            boolean z = m11178A != -1;
            this.f17462s = z;
            if (z) {
                m11169x(m11178A);
            }
            long j = c4580r.f17548h;
            if (j == -1 && !this.f17462s) {
                long m11094a = C4568o.m11094a(this.f17445b.mo11059b(mo11154a));
                this.f17459p = m11094a;
                if (m11094a != -1) {
                    long j2 = m11094a - c4580r.f17547g;
                    this.f17459p = j2;
                    if (j2 <= 0) {
                        throw new C4578p(0);
                    }
                }
                m11168y(m11018a, false);
                return this.f17459p;
            }
            this.f17459p = j;
            m11168y(m11018a, false);
            return this.f17459p;
        } catch (Throwable th) {
            m11175r(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17455l = null;
        this.f17454k = null;
        this.f17458o = 0L;
        m11170w();
        try {
            m11177p();
        } catch (Throwable th) {
            m11175r(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f17446c.mo10947d(abstractC4539l0);
        this.f17448e.mo10947d(abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        return m11172u() ? this.f17448e.mo7224j() : Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17454k;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        C4580r c4580r = (C4580r) C2445f.m17560e(this.f17455l);
        if (i2 == 0) {
            return 0;
        }
        if (this.f17459p == 0) {
            return -1;
        }
        try {
            if (this.f17458o >= this.f17464u) {
                m11168y(c4580r, true);
            }
            int read = ((AbstractC4576o) C2445f.m17560e(this.f17456m)).read(bArr, i, i2);
            if (read != -1) {
                if (m11173t()) {
                    this.f17463t += read;
                }
                long j = read;
                this.f17458o += j;
                long j2 = this.f17459p;
                if (j2 != -1) {
                    this.f17459p = j2 - j;
                }
            } else if (!this.f17457n) {
                long j3 = this.f17459p;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                m11177p();
                m11168y(c4580r, false);
                return read(bArr, i, i2);
            } else {
                m11167z((String) C2476p0.m17387i(c4580r.f17549i));
            }
            return read;
        } catch (IOException e) {
            if (!this.f17457n || !C4578p.m11027a(e)) {
                m11175r(e);
                throw e;
            }
            m11167z((String) C2476p0.m17387i(c4580r.f17549i));
            return -1;
        } catch (Throwable th) {
            m11175r(th);
            throw th;
        }
    }
}
