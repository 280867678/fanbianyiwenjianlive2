package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1884b {

    /* renamed from: a */
    protected final C1885a f8002a;

    /* renamed from: b */
    protected final AbstractC1890f f8003b;

    /* renamed from: c */
    protected C1887c f8004c;

    /* renamed from: d */
    private final int f8005d;

    /* renamed from: c.j.a.a.i2.b$a */
    /* loaded from: classes.dex */
    public static class C1885a implements AbstractC2084y {

        /* renamed from: a */
        private final AbstractC1888d f8006a;

        /* renamed from: b */
        private final long f8007b;

        /* renamed from: c */
        private final long f8008c;

        /* renamed from: d */
        private final long f8009d;

        /* renamed from: e */
        private final long f8010e;

        /* renamed from: f */
        private final long f8011f;

        /* renamed from: g */
        private final long f8012g;

        public C1885a(AbstractC1888d abstractC1888d, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f8006a = abstractC1888d;
            this.f8007b = j;
            this.f8008c = j2;
            this.f8009d = j3;
            this.f8010e = j4;
            this.f8011f = j5;
            this.f8012g = j6;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: f */
        public boolean mo19890f() {
            return true;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: h */
        public AbstractC2084y.C2085a mo19889h(long j) {
            return new AbstractC2084y.C2085a(new C2087z(j, C1887c.m20568h(this.f8006a.mo20514a(j), this.f8008c, this.f8009d, this.f8010e, this.f8011f, this.f8012g)));
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: i */
        public long mo19888i() {
            return this.f8007b;
        }

        /* renamed from: k */
        public long m20576k(long j) {
            return this.f8006a.mo20514a(j);
        }
    }

    /* renamed from: c.j.a.a.i2.b$b */
    /* loaded from: classes.dex */
    public static final class C1886b implements AbstractC1888d {
        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1888d
        /* renamed from: a */
        public long mo20514a(long j) {
            return j;
        }
    }

    /* renamed from: c.j.a.a.i2.b$c */
    /* loaded from: classes.dex */
    public static class C1887c {

        /* renamed from: a */
        private final long f8013a;

        /* renamed from: b */
        private final long f8014b;

        /* renamed from: c */
        private final long f8015c;

        /* renamed from: d */
        private long f8016d;

        /* renamed from: e */
        private long f8017e;

        /* renamed from: f */
        private long f8018f;

        /* renamed from: g */
        private long f8019g;

        /* renamed from: h */
        private long f8020h;

        protected C1887c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f8013a = j;
            this.f8014b = j2;
            this.f8016d = j3;
            this.f8017e = j4;
            this.f8018f = j5;
            this.f8019g = j6;
            this.f8015c = j7;
            this.f8020h = m20568h(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: h */
        protected static long m20568h(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return C2500p0.m18376r(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* renamed from: i */
        public long m20567i() {
            return this.f8019g;
        }

        /* renamed from: j */
        public long m20566j() {
            return this.f8018f;
        }

        /* renamed from: k */
        public long m20565k() {
            return this.f8020h;
        }

        /* renamed from: l */
        public long m20564l() {
            return this.f8013a;
        }

        /* renamed from: m */
        public long m20563m() {
            return this.f8014b;
        }

        /* renamed from: n */
        private void m20562n() {
            this.f8020h = m20568h(this.f8014b, this.f8016d, this.f8017e, this.f8018f, this.f8019g, this.f8015c);
        }

        /* renamed from: o */
        public void m20561o(long j, long j2) {
            this.f8017e = j;
            this.f8019g = j2;
            m20562n();
        }

        /* renamed from: p */
        public void m20560p(long j, long j2) {
            this.f8016d = j;
            this.f8018f = j2;
            m20562n();
        }
    }

    /* renamed from: c.j.a.a.i2.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC1888d {
        /* renamed from: a */
        long mo20514a(long j);
    }

    /* renamed from: c.j.a.a.i2.b$e */
    /* loaded from: classes.dex */
    public static final class C1889e {

        /* renamed from: a */
        public static final C1889e f8021a = new C1889e(-3, -9223372036854775807L, -1);

        /* renamed from: b */
        private final int f8022b;

        /* renamed from: c */
        private final long f8023c;

        /* renamed from: d */
        private final long f8024d;

        private C1889e(int i, long j, long j2) {
            this.f8022b = i;
            this.f8023c = j;
            this.f8024d = j2;
        }

        /* renamed from: d */
        public static C1889e m20556d(long j, long j2) {
            return new C1889e(-1, j, j2);
        }

        /* renamed from: e */
        public static C1889e m20555e(long j) {
            return new C1889e(0, -9223372036854775807L, j);
        }

        /* renamed from: f */
        public static C1889e m20554f(long j, long j2) {
            return new C1889e(-2, j, j2);
        }
    }

    /* renamed from: c.j.a.a.i2.b$f */
    /* loaded from: classes.dex */
    public interface AbstractC1890f {
        /* renamed from: a */
        void mo19960a();

        /* renamed from: b */
        C1889e mo19959b(AbstractC1952k abstractC1952k, long j);
    }

    public AbstractC1884b(AbstractC1888d abstractC1888d, AbstractC1890f abstractC1890f, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f8003b = abstractC1890f;
        this.f8005d = i;
        this.f8002a = new C1885a(abstractC1888d, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: a */
    protected C1887c m20590a(long j) {
        return new C1887c(j, this.f8002a.m20576k(j), this.f8002a.f8008c, this.f8002a.f8009d, this.f8002a.f8010e, this.f8002a.f8011f, this.f8002a.f8012g);
    }

    /* renamed from: b */
    public final AbstractC2084y m20589b() {
        return this.f8002a;
    }

    /* renamed from: c */
    public int m20588c(AbstractC1952k abstractC1952k, C2083x c2083x) {
        while (true) {
            C1887c c1887c = (C1887c) C2469f.m18564h(this.f8004c);
            long m20566j = c1887c.m20566j();
            long m20567i = c1887c.m20567i();
            long m20565k = c1887c.m20565k();
            if (m20567i - m20566j <= this.f8005d) {
                m20586e(false, m20566j);
                return m20584g(abstractC1952k, m20566j, c2083x);
            } else if (!m20582i(abstractC1952k, m20565k)) {
                return m20584g(abstractC1952k, m20565k, c2083x);
            } else {
                abstractC1952k.mo19899k();
                C1889e mo19959b = this.f8003b.mo19959b(abstractC1952k, c1887c.m20563m());
                int i = mo19959b.f8022b;
                if (i == -3) {
                    m20586e(false, m20565k);
                    return m20584g(abstractC1952k, m20565k, c2083x);
                } else if (i == -2) {
                    c1887c.m20560p(mo19959b.f8023c, mo19959b.f8024d);
                } else if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m20582i(abstractC1952k, mo19959b.f8024d);
                    m20586e(true, mo19959b.f8024d);
                    return m20584g(abstractC1952k, mo19959b.f8024d, c2083x);
                } else {
                    c1887c.m20561o(mo19959b.f8023c, mo19959b.f8024d);
                }
            }
        }
    }

    /* renamed from: d */
    public final boolean m20587d() {
        return this.f8004c != null;
    }

    /* renamed from: e */
    protected final void m20586e(boolean z, long j) {
        this.f8004c = null;
        this.f8003b.mo19960a();
        m20585f(z, j);
    }

    /* renamed from: f */
    protected void m20585f(boolean z, long j) {
    }

    /* renamed from: g */
    protected final int m20584g(AbstractC1952k abstractC1952k, long j, C2083x c2083x) {
        if (j == abstractC1952k.getPosition()) {
            return 0;
        }
        c2083x.f9055a = j;
        return 1;
    }

    /* renamed from: h */
    public final void m20583h(long j) {
        C1887c c1887c = this.f8004c;
        if (c1887c == null || c1887c.m20564l() != j) {
            this.f8004c = m20590a(j);
        }
    }

    /* renamed from: i */
    protected final boolean m20582i(AbstractC1952k abstractC1952k, long j) {
        long position = j - abstractC1952k.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        abstractC1952k.mo19898l((int) position);
        return true;
    }
}
