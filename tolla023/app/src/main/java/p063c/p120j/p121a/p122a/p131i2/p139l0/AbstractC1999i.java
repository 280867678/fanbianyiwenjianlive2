package p063c.p120j.p121a.p122a.p131i2.p139l0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.l0.i */
/* loaded from: classes.dex */
public abstract class AbstractC1999i {

    /* renamed from: b */
    private AbstractC1891b0 f8585b;

    /* renamed from: c */
    private AbstractC1986l f8586c;

    /* renamed from: d */
    private AbstractC1997g f8587d;

    /* renamed from: e */
    private long f8588e;

    /* renamed from: f */
    private long f8589f;

    /* renamed from: g */
    private long f8590g;

    /* renamed from: h */
    private int f8591h;

    /* renamed from: i */
    private int f8592i;

    /* renamed from: k */
    private long f8594k;

    /* renamed from: l */
    private boolean f8595l;

    /* renamed from: m */
    private boolean f8596m;

    /* renamed from: a */
    private final C1995e f8584a = new C1995e();

    /* renamed from: j */
    private C2001b f8593j = new C2001b();

    /* renamed from: c.j.a.a.i2.l0.i$b */
    /* loaded from: classes.dex */
    public static class C2001b {

        /* renamed from: a */
        C2545v0 f8597a;

        /* renamed from: b */
        AbstractC1997g f8598b;

        C2001b() {
        }
    }

    /* renamed from: c.j.a.a.i2.l0.i$c */
    /* loaded from: classes.dex */
    public static final class C2002c implements AbstractC1997g {
        private C2002c() {
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
        /* renamed from: a */
        public long mo20159a(AbstractC1952k abstractC1952k) {
            return -1L;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
        /* renamed from: b */
        public AbstractC2084y mo20158b() {
            return new AbstractC2084y.C2086b(-9223372036854775807L);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
        /* renamed from: c */
        public void mo20157c(long j) {
        }
    }

    @EnsuresNonNull({"trackOutput", "extractorOutput"})
    /* renamed from: a */
    private void m20168a() {
        C2469f.m18564h(this.f8585b);
        C2500p0.m18394i(this.f8586c);
    }

    @EnsuresNonNullIf(expression = {"setupData.format"}, result = true)
    /* renamed from: h */
    private boolean m20163h(AbstractC1952k abstractC1952k) {
        while (this.f8584a.m20178d(abstractC1952k)) {
            this.f8594k = abstractC1952k.getPosition() - this.f8589f;
            if (!mo20154i(this.f8584a.m20179c(), this.f8589f, this.f8593j)) {
                return true;
            }
            this.f8589f = abstractC1952k.getPosition();
        }
        this.f8591h = 3;
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: j */
    private int m20162j(AbstractC1952k abstractC1952k) {
        if (!m20163h(abstractC1952k)) {
            return -1;
        }
        C2545v0 c2545v0 = this.f8593j.f8597a;
        this.f8592i = c2545v0.f10710z;
        if (!this.f8596m) {
            this.f8585b.mo12790e(c2545v0);
            this.f8596m = true;
        }
        AbstractC1997g abstractC1997g = this.f8593j.f8598b;
        if (abstractC1997g == null) {
            if (abstractC1952k.mo19906b() != -1) {
                C1996f m20180b = this.f8584a.m20180b();
                this.f8587d = new C1989b(this, this.f8589f, abstractC1952k.mo19906b(), m20180b.f8578h + m20180b.f8579i, m20180b.f8573c, (m20180b.f8572b & 4) != 0);
                this.f8591h = 2;
                this.f8584a.m20176f();
                return 0;
            }
            abstractC1997g = new C2002c();
        }
        this.f8587d = abstractC1997g;
        this.f8591h = 2;
        this.f8584a.m20176f();
        return 0;
    }

    @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
    /* renamed from: k */
    private int m20161k(AbstractC1952k abstractC1952k, C2083x c2083x) {
        long mo20159a = this.f8587d.mo20159a(abstractC1952k);
        if (mo20159a >= 0) {
            c2083x.f9055a = mo20159a;
            return 1;
        }
        if (mo20159a < -1) {
            mo20156e(-(mo20159a + 2));
        }
        if (!this.f8595l) {
            this.f8586c.mo12812i((AbstractC2084y) C2469f.m18564h(this.f8587d.mo20158b()));
            this.f8595l = true;
        }
        if (this.f8594k <= 0 && !this.f8584a.m20178d(abstractC1952k)) {
            this.f8591h = 3;
            return -1;
        }
        this.f8594k = 0L;
        C2461b0 m20179c = this.f8584a.m20179c();
        long mo20155f = mo20155f(m20179c);
        if (mo20155f >= 0) {
            long j = this.f8590g;
            if (j + mo20155f >= this.f8588e) {
                long m20167b = m20167b(j);
                this.f8585b.mo12791c(m20179c, m20179c.m18609f());
                this.f8585b.mo12785d(m20167b, 1, m20179c.m18609f(), 0, null);
                this.f8588e = -1L;
            }
        }
        this.f8590g += mo20155f;
        return 0;
    }

    /* renamed from: b */
    public long m20167b(long j) {
        return (j * 1000000) / this.f8592i;
    }

    /* renamed from: c */
    public long m20166c(long j) {
        return (this.f8592i * j) / 1000000;
    }

    /* renamed from: d */
    public void m20165d(AbstractC1986l abstractC1986l, AbstractC1891b0 abstractC1891b0) {
        this.f8586c = abstractC1986l;
        this.f8585b = abstractC1891b0;
        mo20153l(true);
    }

    /* renamed from: e */
    public void mo20156e(long j) {
        this.f8590g = j;
    }

    /* renamed from: f */
    protected abstract long mo20155f(C2461b0 c2461b0);

    /* renamed from: g */
    public final int m20164g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        m20168a();
        int i = this.f8591h;
        if (i != 0) {
            if (i == 1) {
                abstractC1952k.mo19898l((int) this.f8589f);
                this.f8591h = 2;
                return 0;
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                C2500p0.m18394i(this.f8587d);
                return m20161k(abstractC1952k, c2083x);
            }
        }
        return m20162j(abstractC1952k);
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected abstract boolean mo20154i(C2461b0 c2461b0, long j, C2001b c2001b);

    /* renamed from: l */
    public void mo20153l(boolean z) {
        int i;
        if (z) {
            this.f8593j = new C2001b();
            this.f8589f = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.f8591h = i;
        this.f8588e = -1L;
        this.f8590g = 0L;
    }

    /* renamed from: m */
    public final void m20160m(long j, long j2) {
        this.f8584a.m20177e();
        if (j == 0) {
            mo20153l(!this.f8595l);
        } else if (this.f8591h == 0) {
        } else {
            this.f8588e = m20166c(j2);
            ((AbstractC1997g) C2500p0.m18394i(this.f8587d)).mo20157c(this.f8588e);
            this.f8591h = 2;
        }
    }
}
