package p063c.p120j.p121a.p122a.p131i2.p134g0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2082w;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.g0.c */
/* loaded from: classes.dex */
public final class C1914c implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8121a = C1912a.f8116b;

    /* renamed from: g */
    private AbstractC1986l f8127g;

    /* renamed from: i */
    private boolean f8129i;

    /* renamed from: j */
    private long f8130j;

    /* renamed from: k */
    private int f8131k;

    /* renamed from: l */
    private int f8132l;

    /* renamed from: m */
    private int f8133m;

    /* renamed from: n */
    private long f8134n;

    /* renamed from: o */
    private boolean f8135o;

    /* renamed from: p */
    private C1913b f8136p;

    /* renamed from: q */
    private C1918f f8137q;

    /* renamed from: b */
    private final C2461b0 f8122b = new C2461b0(4);

    /* renamed from: c */
    private final C2461b0 f8123c = new C2461b0(9);

    /* renamed from: d */
    private final C2461b0 f8124d = new C2461b0(11);

    /* renamed from: e */
    private final C2461b0 f8125e = new C2461b0();

    /* renamed from: f */
    private final C1915d f8126f = new C1915d();

    /* renamed from: h */
    private int f8128h = 1;

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: a */
    private void m20495a() {
        if (!this.f8135o) {
            this.f8127g.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
            this.f8135o = true;
        }
    }

    /* renamed from: d */
    private long m20494d() {
        if (this.f8129i) {
            return this.f8130j + this.f8134n;
        }
        if (this.f8126f.m20487d() != -9223372036854775807L) {
            return this.f8134n;
        }
        return 0L;
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC1941j[] m20493f() {
        return new AbstractC1941j[]{new C1914c()};
    }

    /* renamed from: h */
    private C2461b0 m20492h(AbstractC1952k abstractC1952k) {
        if (this.f8133m > this.f8125e.m18613b()) {
            C2461b0 c2461b0 = this.f8125e;
            c2461b0.m18618N(new byte[Math.max(c2461b0.m18613b() * 2, this.f8133m)], 0);
        } else {
            this.f8125e.m18616P(0);
        }
        this.f8125e.m18617O(this.f8133m);
        abstractC1952k.readFully(this.f8125e.m18611d(), 0, this.f8133m);
        return this.f8125e;
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: i */
    private boolean m20491i(AbstractC1952k abstractC1952k) {
        boolean z = false;
        if (!abstractC1952k.mo19905c(this.f8123c.m18611d(), 0, 9, true)) {
            return false;
        }
        this.f8123c.m18616P(0);
        this.f8123c.m18615Q(4);
        int m18628D = this.f8123c.m18628D();
        boolean z2 = (m18628D & 4) != 0;
        if ((m18628D & 1) != 0) {
            z = true;
        }
        if (z2 && this.f8136p == null) {
            this.f8136p = new C1913b(this.f8127g.mo12816f(8, 1));
        }
        if (z && this.f8137q == null) {
            this.f8137q = new C1918f(this.f8127g.mo12816f(9, 2));
        }
        this.f8127g.mo12804o();
        this.f8131k = (this.f8123c.m18601n() - 9) + 4;
        this.f8128h = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    @RequiresNonNull({"extractorOutput"})
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m20490j(AbstractC1952k abstractC1952k) {
        boolean z;
        AbstractC1916e abstractC1916e;
        long m20494d = m20494d();
        int i = this.f8132l;
        boolean z2 = false;
        if (i == 8 && this.f8136p != null) {
            m20495a();
            abstractC1916e = this.f8136p;
        } else if (i != 9 || this.f8137q == null) {
            if (i != 18 || this.f8135o) {
                abstractC1952k.mo19898l(this.f8133m);
                z = false;
                if (!this.f8129i && z2) {
                    this.f8129i = true;
                    this.f8130j = this.f8126f.m20487d() != -9223372036854775807L ? -this.f8134n : 0L;
                }
                this.f8131k = 4;
                this.f8128h = 2;
                return z;
            }
            z2 = this.f8126f.m20475a(m20492h(abstractC1952k), m20494d);
            long m20487d = this.f8126f.m20487d();
            if (m20487d != -9223372036854775807L) {
                this.f8127g.mo12812i(new C2082w(this.f8126f.m20486e(), this.f8126f.m20485f(), m20487d));
                this.f8135o = true;
            }
            z = true;
            if (!this.f8129i) {
                this.f8129i = true;
                this.f8130j = this.f8126f.m20487d() != -9223372036854775807L ? -this.f8134n : 0L;
            }
            this.f8131k = 4;
            this.f8128h = 2;
            return z;
        } else {
            m20495a();
            abstractC1916e = this.f8137q;
        }
        z2 = abstractC1916e.m20475a(m20492h(abstractC1952k), m20494d);
        z = true;
        if (!this.f8129i) {
        }
        this.f8131k = 4;
        this.f8128h = 2;
        return z;
    }

    /* renamed from: k */
    private boolean m20489k(AbstractC1952k abstractC1952k) {
        if (!abstractC1952k.mo19905c(this.f8124d.m18611d(), 0, 11, true)) {
            return false;
        }
        this.f8124d.m18616P(0);
        this.f8132l = this.f8124d.m18628D();
        this.f8133m = this.f8124d.m18625G();
        this.f8134n = this.f8124d.m18625G();
        this.f8134n = ((this.f8124d.m18628D() << 24) | this.f8134n) * 1000;
        this.f8124d.m18615Q(3);
        this.f8128h = 4;
        return true;
    }

    /* renamed from: l */
    private void m20488l(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19898l(this.f8131k);
        this.f8131k = 0;
        this.f8128h = 3;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8127g = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        if (j == 0) {
            this.f8128h = 1;
            this.f8129i = false;
        } else {
            this.f8128h = 3;
        }
        this.f8131k = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19896o(this.f8122b.m18611d(), 0, 3);
        this.f8122b.m18616P(0);
        if (this.f8122b.m18625G() != 4607062) {
            return false;
        }
        abstractC1952k.mo19896o(this.f8122b.m18611d(), 0, 2);
        this.f8122b.m18616P(0);
        if ((this.f8122b.m18622J() & 250) != 0) {
            return false;
        }
        abstractC1952k.mo19896o(this.f8122b.m18611d(), 0, 4);
        this.f8122b.m18616P(0);
        int m18601n = this.f8122b.m18601n();
        abstractC1952k.mo19899k();
        abstractC1952k.mo19902g(m18601n);
        abstractC1952k.mo19896o(this.f8122b.m18611d(), 0, 4);
        this.f8122b.m18616P(0);
        return this.f8122b.m18601n() == 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        C2469f.m18564h(this.f8127g);
        while (true) {
            int i = this.f8128h;
            if (i != 1) {
                if (i == 2) {
                    m20488l(abstractC1952k);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (m20490j(abstractC1952k)) {
                        return 0;
                    }
                } else if (!m20489k(abstractC1952k)) {
                    return -1;
                }
            } else if (!m20491i(abstractC1952k)) {
                return -1;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
