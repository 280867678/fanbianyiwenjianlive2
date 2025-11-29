package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1842b {

    /* renamed from: a */
    protected final C1843a f7968a;

    /* renamed from: b */
    protected final AbstractC1848f f7969b;

    /* renamed from: c */
    protected C1845c f7970c;

    /* renamed from: d */
    private final int f7971d;

    /* renamed from: c.i.a.a.i2.b$a */
    /* loaded from: classes.dex */
    public static class C1843a implements AbstractC2042y {

        /* renamed from: a */
        private final AbstractC1846d f7972a;

        /* renamed from: b */
        private final long f7973b;

        /* renamed from: c */
        private final long f7974c;

        /* renamed from: d */
        private final long f7975d;

        /* renamed from: e */
        private final long f7976e;

        /* renamed from: f */
        private final long f7977f;

        /* renamed from: g */
        private final long f7978g;

        public C1843a(AbstractC1846d abstractC1846d, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f7972a = abstractC1846d;
            this.f7973b = j;
            this.f7974c = j2;
            this.f7975d = j3;
            this.f7976e = j4;
            this.f7977f = j5;
            this.f7978g = j6;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: f */
        public boolean mo7615f() {
            return true;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: h */
        public AbstractC2042y.C2043a mo7616h(long j) {
            return new AbstractC2042y.C2043a(new C2045z(j, C1845c.m8861h(this.f7972a.mo7619a(j), this.f7974c, this.f7975d, this.f7976e, this.f7977f, this.f7978g)));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: i */
        public long mo7617i() {
            return this.f7973b;
        }

        /* renamed from: k */
        public long mo7618k(long j) {
            return this.f7972a.mo7619a(j);
        }
    }

    /* renamed from: c.i.a.a.i2.b$b */
    /* loaded from: classes.dex */
    public static final class C1844b implements AbstractC1846d {
        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1846d
        /* renamed from: a */
        public long mo7619a(long j) {
            return j;
        }
    }

    /* renamed from: c.i.a.a.i2.b$c */
    /* loaded from: classes.dex */
    public static class C1845c {

        /* renamed from: a */
        private final long f7979a;

        /* renamed from: b */
        private final long f7980b;

        /* renamed from: c */
        private final long f7981c;

        /* renamed from: d */
        private long f7982d;

        /* renamed from: e */
        private long f7983e;

        /* renamed from: f */
        private long f7984f;

        /* renamed from: g */
        private long f7985g;

        /* renamed from: h */
        private long f7986h;

        protected C1845c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f7979a = j;
            this.f7980b = j2;
            this.f7982d = j3;
            this.f7983e = j4;
            this.f7984f = j5;
            this.f7985g = j6;
            this.f7981c = j7;
            this.f7986h = m8861h(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: h */
        protected static long m8861h(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return C2458p0.m11980r(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* renamed from: i */
        public long m8862i() {
            return this.f7985g;
        }

        /* renamed from: j */
        public long m8863j() {
            return this.f7984f;
        }

        /* renamed from: k */
        public long m8864k() {
            return this.f7986h;
        }

        /* renamed from: l */
        public long m8865l() {
            return this.f7979a;
        }

        /* renamed from: m */
        public long m8866m() {
            return this.f7980b;
        }

        /* renamed from: n */
        private void m8867n() {
            this.f7986h = m8861h(this.f7980b, this.f7982d, this.f7983e, this.f7984f, this.f7985g, this.f7981c);
        }

        /* renamed from: o */
        public void m8868o(long j, long j2) {
            this.f7983e = j;
            this.f7985g = j2;
            m8867n();
        }

        /* renamed from: p */
        public void m8869p(long j, long j2) {
            this.f7982d = j;
            this.f7984f = j2;
            m8867n();
        }
    }

    /* renamed from: c.i.a.a.i2.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC1846d {
        /* renamed from: a */
        long mo7619a(long j);
    }

    /* renamed from: c.i.a.a.i2.b$e */
    /* loaded from: classes.dex */
    public static final class C1847e {

        /* renamed from: a */
        public static final C1847e f7987a = new C1847e(-3, -9223372036854775807L, -1);

        /* renamed from: b */
        private final int f7988b;

        /* renamed from: c */
        private final long f7989c;

        /* renamed from: d */
        private final long f7990d;

        private C1847e(int i, long j, long j2) {
            this.f7988b = i;
            this.f7989c = j;
            this.f7990d = j2;
        }

        /* renamed from: d */
        public static C1847e m8874d(long j, long j2) {
            return new C1847e(-1, j, j2);
        }

        /* renamed from: e */
        public static C1847e m8875e(long j) {
            return new C1847e(0, -9223372036854775807L, j);
        }

        /* renamed from: f */
        public static C1847e m8876f(long j, long j2) {
            return new C1847e(-2, j, j2);
        }
    }

    /* renamed from: c.i.a.a.i2.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC1848f {
        /* renamed from: a */
        void mo7620a();

        /* renamed from: b */
        C1847e mo7621b(AbstractC1910k abstractC1910k, long j);
    }

    public AbstractC1842b(AbstractC1846d abstractC1846d, AbstractC1848f abstractC1848f, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f7969b = abstractC1848f;
        this.f7971d = i;
        this.f7968a = new C1843a(abstractC1846d, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: a */
    protected C1845c mo7606a(long j) {
        return new C1845c(j, this.f7968a.mo7618k(j), this.f7968a.f7974c, this.f7968a.f7975d, this.f7968a.f7976e, this.f7968a.f7977f, this.f7968a.f7978g);
    }

    /* renamed from: b */
    public final AbstractC2042y mo7607b() {
        return this.f7968a;
    }

    /* renamed from: c */
    public int mo7608c(AbstractC1910k abstractC1910k, C2041x c2041x) {
        while (true) {
            C1845c c1845c = (C1845c) C2427f.m11769h(this.f7970c);
            long m8863j = c1845c.m8863j();
            long m8862i = c1845c.m8862i();
            long m8864k = c1845c.m8864k();
            if (m8862i - m8863j <= this.f7971d) {
                mo7610e(false, m8863j);
                return mo7612g(abstractC1910k, m8863j, c2041x);
            } else if (!mo7614i(abstractC1910k, m8864k)) {
                return mo7612g(abstractC1910k, m8864k, c2041x);
            } else {
                abstractC1910k.mo7650k();
                C1847e mo7621b = this.f7969b.mo7621b(abstractC1910k, c1845c.m8866m());
                int i = mo7621b.f7988b;
                if (i == -3) {
                    mo7610e(false, m8864k);
                    return mo7612g(abstractC1910k, m8864k, c2041x);
                } else if (i == -2) {
                    c1845c.m8869p(mo7621b.f7989c, mo7621b.f7990d);
                } else if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    mo7614i(abstractC1910k, mo7621b.f7990d);
                    mo7610e(true, mo7621b.f7990d);
                    return mo7612g(abstractC1910k, mo7621b.f7990d, c2041x);
                } else {
                    c1845c.m8868o(mo7621b.f7989c, mo7621b.f7990d);
                }
            }
        }
    }

    /* renamed from: d */
    public final boolean mo7609d() {
        return this.f7970c != null;
    }

    /* renamed from: e */
    protected final void mo7610e(boolean z, long j) {
        this.f7970c = null;
        this.f7969b.mo7620a();
        mo7611f(z, j);
    }

    /* renamed from: f */
    protected void mo7611f(boolean z, long j) {
    }

    /* renamed from: g */
    protected final int mo7612g(AbstractC1910k abstractC1910k, long j, C2041x c2041x) {
        if (j == abstractC1910k.getPosition()) {
            return 0;
        }
        c2041x.f9021a = j;
        return 1;
    }

    /* renamed from: h */
    public final void mo7613h(long j) {
        C1845c c1845c = this.f7970c;
        if (c1845c == null || c1845c.m8865l() != j) {
            this.f7970c = mo7606a(j);
        }
    }

    /* renamed from: i */
    protected final boolean mo7614i(AbstractC1910k abstractC1910k, long j) {
        long position = j - abstractC1910k.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        abstractC1910k.mo7651l((int) position);
        return true;
    }
}
