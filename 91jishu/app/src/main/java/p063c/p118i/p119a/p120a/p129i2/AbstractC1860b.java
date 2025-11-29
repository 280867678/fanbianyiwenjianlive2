package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1860b {

    /* renamed from: a */
    protected final C1861a f7974a;

    /* renamed from: b */
    protected final AbstractC1866f f7975b;

    /* renamed from: c */
    protected C1863c f7976c;

    /* renamed from: d */
    private final int f7977d;

    /* renamed from: c.i.a.a.i2.b$a */
    /* loaded from: classes.dex */
    public static class C1861a implements AbstractC2060y {

        /* renamed from: a */
        private final AbstractC1864d f7978a;

        /* renamed from: b */
        private final long f7979b;

        /* renamed from: c */
        private final long f7980c;

        /* renamed from: d */
        private final long f7981d;

        /* renamed from: e */
        private final long f7982e;

        /* renamed from: f */
        private final long f7983f;

        /* renamed from: g */
        private final long f7984g;

        public C1861a(AbstractC1864d abstractC1864d, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f7978a = abstractC1864d;
            this.f7979b = j;
            this.f7980c = j2;
            this.f7981d = j3;
            this.f7982e = j4;
            this.f7983f = j5;
            this.f7984g = j6;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: f */
        public boolean mo18883f() {
            return true;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: h */
        public AbstractC2060y.C2061a mo18882h(long j) {
            return new AbstractC2060y.C2061a(new C2063z(j, C1863c.m19561h(this.f7978a.mo19507a(j), this.f7980c, this.f7981d, this.f7982e, this.f7983f, this.f7984g)));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: i */
        public long mo18881i() {
            return this.f7979b;
        }

        /* renamed from: k */
        public long m19569k(long j) {
            return this.f7978a.mo19507a(j);
        }
    }

    /* renamed from: c.i.a.a.i2.b$b */
    /* loaded from: classes.dex */
    public static final class C1862b implements AbstractC1864d {
        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1864d
        /* renamed from: a */
        public long mo19507a(long j) {
            return j;
        }
    }

    /* renamed from: c.i.a.a.i2.b$c */
    /* loaded from: classes.dex */
    public static class C1863c {

        /* renamed from: a */
        private final long f7985a;

        /* renamed from: b */
        private final long f7986b;

        /* renamed from: c */
        private final long f7987c;

        /* renamed from: d */
        private long f7988d;

        /* renamed from: e */
        private long f7989e;

        /* renamed from: f */
        private long f7990f;

        /* renamed from: g */
        private long f7991g;

        /* renamed from: h */
        private long f7992h;

        protected C1863c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f7985a = j;
            this.f7986b = j2;
            this.f7988d = j3;
            this.f7989e = j4;
            this.f7990f = j5;
            this.f7991g = j6;
            this.f7987c = j7;
            this.f7992h = m19561h(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: h */
        protected static long m19561h(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return C2476p0.m17369r(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* renamed from: i */
        public long m19560i() {
            return this.f7991g;
        }

        /* renamed from: j */
        public long m19559j() {
            return this.f7990f;
        }

        /* renamed from: k */
        public long m19558k() {
            return this.f7992h;
        }

        /* renamed from: l */
        public long m19557l() {
            return this.f7985a;
        }

        /* renamed from: m */
        public long m19556m() {
            return this.f7986b;
        }

        /* renamed from: n */
        private void m19555n() {
            this.f7992h = m19561h(this.f7986b, this.f7988d, this.f7989e, this.f7990f, this.f7991g, this.f7987c);
        }

        /* renamed from: o */
        public void m19554o(long j, long j2) {
            this.f7989e = j;
            this.f7991g = j2;
            m19555n();
        }

        /* renamed from: p */
        public void m19553p(long j, long j2) {
            this.f7988d = j;
            this.f7990f = j2;
            m19555n();
        }
    }

    /* renamed from: c.i.a.a.i2.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC1864d {
        /* renamed from: a */
        long mo19507a(long j);
    }

    /* renamed from: c.i.a.a.i2.b$e */
    /* loaded from: classes.dex */
    public static final class C1865e {

        /* renamed from: a */
        public static final C1865e f7993a = new C1865e(-3, -9223372036854775807L, -1);

        /* renamed from: b */
        private final int f7994b;

        /* renamed from: c */
        private final long f7995c;

        /* renamed from: d */
        private final long f7996d;

        private C1865e(int i, long j, long j2) {
            this.f7994b = i;
            this.f7995c = j;
            this.f7996d = j2;
        }

        /* renamed from: d */
        public static C1865e m19549d(long j, long j2) {
            return new C1865e(-1, j, j2);
        }

        /* renamed from: e */
        public static C1865e m19548e(long j) {
            return new C1865e(0, -9223372036854775807L, j);
        }

        /* renamed from: f */
        public static C1865e m19547f(long j, long j2) {
            return new C1865e(-2, j, j2);
        }
    }

    /* renamed from: c.i.a.a.i2.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC1866f {
        /* renamed from: a */
        void mo18953a();

        /* renamed from: b */
        C1865e mo18952b(AbstractC1928k abstractC1928k, long j);
    }

    public AbstractC1860b(AbstractC1864d abstractC1864d, AbstractC1866f abstractC1866f, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f7975b = abstractC1866f;
        this.f7977d = i;
        this.f7974a = new C1861a(abstractC1864d, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: a */
    protected C1863c m19583a(long j) {
        return new C1863c(j, this.f7974a.m19569k(j), this.f7974a.f7980c, this.f7974a.f7981d, this.f7974a.f7982e, this.f7974a.f7983f, this.f7974a.f7984g);
    }

    /* renamed from: b */
    public final AbstractC2060y m19582b() {
        return this.f7974a;
    }

    /* renamed from: c */
    public int m19581c(AbstractC1928k abstractC1928k, C2059x c2059x) {
        while (true) {
            C1863c c1863c = (C1863c) C2445f.m17557h(this.f7976c);
            long m19559j = c1863c.m19559j();
            long m19560i = c1863c.m19560i();
            long m19558k = c1863c.m19558k();
            if (m19560i - m19559j <= this.f7977d) {
                m19579e(false, m19559j);
                return m19577g(abstractC1928k, m19559j, c2059x);
            } else if (!m19575i(abstractC1928k, m19558k)) {
                return m19577g(abstractC1928k, m19558k, c2059x);
            } else {
                abstractC1928k.mo18892k();
                C1865e mo18952b = this.f7975b.mo18952b(abstractC1928k, c1863c.m19556m());
                int i = mo18952b.f7994b;
                if (i == -3) {
                    m19579e(false, m19558k);
                    return m19577g(abstractC1928k, m19558k, c2059x);
                } else if (i == -2) {
                    c1863c.m19553p(mo18952b.f7995c, mo18952b.f7996d);
                } else if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m19575i(abstractC1928k, mo18952b.f7996d);
                    m19579e(true, mo18952b.f7996d);
                    return m19577g(abstractC1928k, mo18952b.f7996d, c2059x);
                } else {
                    c1863c.m19554o(mo18952b.f7995c, mo18952b.f7996d);
                }
            }
        }
    }

    /* renamed from: d */
    public final boolean m19580d() {
        return this.f7976c != null;
    }

    /* renamed from: e */
    protected final void m19579e(boolean z, long j) {
        this.f7976c = null;
        this.f7975b.mo18953a();
        m19578f(z, j);
    }

    /* renamed from: f */
    protected void m19578f(boolean z, long j) {
    }

    /* renamed from: g */
    protected final int m19577g(AbstractC1928k abstractC1928k, long j, C2059x c2059x) {
        if (j == abstractC1928k.getPosition()) {
            return 0;
        }
        c2059x.f9027a = j;
        return 1;
    }

    /* renamed from: h */
    public final void m19576h(long j) {
        C1863c c1863c = this.f7976c;
        if (c1863c == null || c1863c.m19557l() != j) {
            this.f7976c = m19583a(j);
        }
    }

    /* renamed from: i */
    protected final boolean m19575i(AbstractC1928k abstractC1928k, long j) {
        long position = j - abstractC1928k.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        abstractC1928k.mo18891l((int) position);
        return true;
    }
}
