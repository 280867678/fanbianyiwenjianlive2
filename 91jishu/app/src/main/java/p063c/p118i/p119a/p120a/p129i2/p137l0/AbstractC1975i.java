package p063c.p118i.p119a.p120a.p129i2.p137l0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.l0.i */
/* loaded from: classes.dex */
public abstract class AbstractC1975i {

    /* renamed from: b */
    private AbstractC1867b0 f8557b;

    /* renamed from: c */
    private AbstractC1962l f8558c;

    /* renamed from: d */
    private AbstractC1973g f8559d;

    /* renamed from: e */
    private long f8560e;

    /* renamed from: f */
    private long f8561f;

    /* renamed from: g */
    private long f8562g;

    /* renamed from: h */
    private int f8563h;

    /* renamed from: i */
    private int f8564i;

    /* renamed from: k */
    private long f8566k;

    /* renamed from: l */
    private boolean f8567l;

    /* renamed from: m */
    private boolean f8568m;

    /* renamed from: a */
    private final C1971e f8556a = new C1971e();

    /* renamed from: j */
    private C1977b f8565j = new C1977b();

    /* renamed from: c.i.a.a.i2.l0.i$b */
    /* loaded from: classes.dex */
    public static class C1977b {

        /* renamed from: a */
        C2521v0 f8569a;

        /* renamed from: b */
        AbstractC1973g f8570b;

        C1977b() {
        }
    }

    /* renamed from: c.i.a.a.i2.l0.i$c */
    /* loaded from: classes.dex */
    public static final class C1978c implements AbstractC1973g {
        private C1978c() {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
        /* renamed from: a */
        public long mo19152a(AbstractC1928k abstractC1928k) {
            return -1L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
        /* renamed from: b */
        public AbstractC2060y mo19151b() {
            return new AbstractC2060y.C2062b(-9223372036854775807L);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
        /* renamed from: c */
        public void mo19150c(long j) {
        }
    }

    @EnsuresNonNull({"trackOutput", "extractorOutput"})
    /* renamed from: a */
    private void m19161a() {
        C2445f.m17557h(this.f8557b);
        C2476p0.m17387i(this.f8558c);
    }

    @EnsuresNonNullIf(expression = {"setupData.format"}, result = true)
    /* renamed from: h */
    private boolean m19156h(AbstractC1928k abstractC1928k) {
        while (this.f8556a.m19171d(abstractC1928k)) {
            this.f8566k = abstractC1928k.getPosition() - this.f8561f;
            if (!mo19147i(this.f8556a.m19172c(), this.f8561f, this.f8565j)) {
                return true;
            }
            this.f8561f = abstractC1928k.getPosition();
        }
        this.f8563h = 3;
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: j */
    private int m19155j(AbstractC1928k abstractC1928k) {
        if (!m19156h(abstractC1928k)) {
            return -1;
        }
        C2521v0 c2521v0 = this.f8565j.f8569a;
        this.f8564i = c2521v0.f10682z;
        if (!this.f8568m) {
            this.f8557b.mo11880e(c2521v0);
            this.f8568m = true;
        }
        AbstractC1973g abstractC1973g = this.f8565j.f8570b;
        if (abstractC1973g == null) {
            if (abstractC1928k.mo18899b() != -1) {
                C1972f m19173b = this.f8556a.m19173b();
                this.f8559d = new C1965b(this, this.f8561f, abstractC1928k.mo18899b(), m19173b.f8550h + m19173b.f8551i, m19173b.f8545c, (m19173b.f8544b & 4) != 0);
                this.f8563h = 2;
                this.f8556a.m19169f();
                return 0;
            }
            abstractC1973g = new C1978c();
        }
        this.f8559d = abstractC1973g;
        this.f8563h = 2;
        this.f8556a.m19169f();
        return 0;
    }

    @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
    /* renamed from: k */
    private int m19154k(AbstractC1928k abstractC1928k, C2059x c2059x) {
        long mo19152a = this.f8559d.mo19152a(abstractC1928k);
        if (mo19152a >= 0) {
            c2059x.f9027a = mo19152a;
            return 1;
        }
        if (mo19152a < -1) {
            mo19149e(-(mo19152a + 2));
        }
        if (!this.f8567l) {
            this.f8558c.mo11902i((AbstractC2060y) C2445f.m17557h(this.f8559d.mo19151b()));
            this.f8567l = true;
        }
        if (this.f8566k <= 0 && !this.f8556a.m19171d(abstractC1928k)) {
            this.f8563h = 3;
            return -1;
        }
        this.f8566k = 0L;
        C2437b0 m19172c = this.f8556a.m19172c();
        long mo19148f = mo19148f(m19172c);
        if (mo19148f >= 0) {
            long j = this.f8562g;
            if (j + mo19148f >= this.f8560e) {
                long m19160b = m19160b(j);
                this.f8557b.mo11881c(m19172c, m19172c.m17602f());
                this.f8557b.mo11875d(m19160b, 1, m19172c.m17602f(), 0, null);
                this.f8560e = -1L;
            }
        }
        this.f8562g += mo19148f;
        return 0;
    }

    /* renamed from: b */
    public long m19160b(long j) {
        return (j * 1000000) / this.f8564i;
    }

    /* renamed from: c */
    public long m19159c(long j) {
        return (this.f8564i * j) / 1000000;
    }

    /* renamed from: d */
    public void m19158d(AbstractC1962l abstractC1962l, AbstractC1867b0 abstractC1867b0) {
        this.f8558c = abstractC1962l;
        this.f8557b = abstractC1867b0;
        mo19146l(true);
    }

    /* renamed from: e */
    public void mo19149e(long j) {
        this.f8562g = j;
    }

    /* renamed from: f */
    protected abstract long mo19148f(C2437b0 c2437b0);

    /* renamed from: g */
    public final int m19157g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        m19161a();
        int i = this.f8563h;
        if (i != 0) {
            if (i == 1) {
                abstractC1928k.mo18891l((int) this.f8561f);
                this.f8563h = 2;
                return 0;
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                C2476p0.m17387i(this.f8559d);
                return m19154k(abstractC1928k, c2059x);
            }
        }
        return m19155j(abstractC1928k);
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected abstract boolean mo19147i(C2437b0 c2437b0, long j, C1977b c1977b);

    /* renamed from: l */
    public void mo19146l(boolean z) {
        int i;
        if (z) {
            this.f8565j = new C1977b();
            this.f8561f = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.f8563h = i;
        this.f8560e = -1L;
        this.f8562g = 0L;
    }

    /* renamed from: m */
    public final void m19153m(long j, long j2) {
        this.f8556a.m19170e();
        if (j == 0) {
            mo19146l(!this.f8567l);
        } else if (this.f8563h == 0) {
        } else {
            this.f8560e = m19159c(j2);
            ((AbstractC1973g) C2476p0.m17387i(this.f8559d)).mo19150c(this.f8560e);
            this.f8563h = 2;
        }
    }
}
