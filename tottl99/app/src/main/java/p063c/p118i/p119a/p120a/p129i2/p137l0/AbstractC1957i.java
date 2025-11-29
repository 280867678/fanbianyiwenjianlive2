package p063c.p118i.p119a.p120a.p129i2.p137l0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.l0.i */
/* loaded from: classes.dex */
public abstract class AbstractC1957i {

    /* renamed from: b */
    private AbstractC1849b0 f8551b;

    /* renamed from: c */
    private AbstractC1944l f8552c;

    /* renamed from: d */
    private AbstractC1955g f8553d;

    /* renamed from: e */
    private long f8554e;

    /* renamed from: f */
    private long f8555f;

    /* renamed from: g */
    private long f8556g;

    /* renamed from: h */
    private int f8557h;

    /* renamed from: i */
    private int f8558i;

    /* renamed from: k */
    private long f8560k;

    /* renamed from: l */
    private boolean f8561l;

    /* renamed from: m */
    private boolean f8562m;

    /* renamed from: a */
    private final C1953e f8550a = new C1953e();

    /* renamed from: j */
    private C1959b f8559j = new C1959b();

    /* renamed from: c.i.a.a.i2.l0.i$b */
    /* loaded from: classes.dex */
    public static class C1959b {

        /* renamed from: a */
        C2503v0 f8563a;

        /* renamed from: b */
        AbstractC1955g f8564b;

        C1959b() {
        }
    }

    /* renamed from: c.i.a.a.i2.l0.i$c */
    /* loaded from: classes.dex */
    public static final class C1960c implements AbstractC1955g {
        private C1960c() {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
        /* renamed from: a */
        public long mo7740a(AbstractC1910k abstractC1910k) {
            return -1L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
        /* renamed from: b */
        public AbstractC2042y mo7741b() {
            return new AbstractC2042y.C2044b(-9223372036854775807L);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
        /* renamed from: c */
        public void mo7742c(long j) {
        }
    }

    @EnsuresNonNull({"trackOutput", "extractorOutput"})
    /* renamed from: a */
    private void m9446a() {
        C2427f.m11769h(this.f8551b);
        C2458p0.m11962i(this.f8552c);
    }

    @EnsuresNonNullIf(expression = {"setupData.format"}, result = true)
    /* renamed from: h */
    private boolean m9447h(AbstractC1910k abstractC1910k) {
        while (this.f8550a.mo7751d(abstractC1910k)) {
            this.f8560k = abstractC1910k.getPosition() - this.f8555f;
            if (!mo7746i(this.f8550a.mo7750c(), this.f8555f, this.f8559j)) {
                return true;
            }
            this.f8555f = abstractC1910k.getPosition();
        }
        this.f8557h = 3;
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: j */
    private int m9448j(AbstractC1910k abstractC1910k) {
        if (!m9447h(abstractC1910k)) {
            return -1;
        }
        C2503v0 c2503v0 = this.f8559j.f8563a;
        this.f8558i = c2503v0.f10676z;
        if (!this.f8562m) {
            this.f8551b.mo7626e(c2503v0);
            this.f8562m = true;
        }
        AbstractC1955g abstractC1955g = this.f8559j.f8564b;
        if (abstractC1955g == null) {
            if (abstractC1910k.mo7642b() != -1) {
                C1954f mo7749b = this.f8550a.mo7749b();
                this.f8553d = new C1947b(this, this.f8555f, abstractC1910k.mo7642b(), mo7749b.f8544h + mo7749b.f8545i, mo7749b.f8539c, (mo7749b.f8538b & 4) != 0);
                this.f8557h = 2;
                this.f8550a.mo7753f();
                return 0;
            }
            abstractC1955g = new C1960c();
        }
        this.f8553d = abstractC1955g;
        this.f8557h = 2;
        this.f8550a.mo7753f();
        return 0;
    }

    @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
    /* renamed from: k */
    private int m9449k(AbstractC1910k abstractC1910k, C2041x c2041x) {
        long mo7740a = this.f8553d.mo7740a(abstractC1910k);
        if (mo7740a >= 0) {
            c2041x.f9021a = mo7740a;
            return 1;
        }
        if (mo7740a < -1) {
            mo7761e(-(mo7740a + 2));
        }
        if (!this.f8561l) {
            this.f8552c.mo7664i((AbstractC2042y) C2427f.m11769h(this.f8553d.mo7741b()));
            this.f8561l = true;
        }
        if (this.f8560k <= 0 && !this.f8550a.mo7751d(abstractC1910k)) {
            this.f8557h = 3;
            return -1;
        }
        this.f8560k = 0L;
        C2419b0 mo7750c = this.f8550a.mo7750c();
        long mo7745f = mo7745f(mo7750c);
        if (mo7745f >= 0) {
            long j = this.f8556g;
            if (j + mo7745f >= this.f8554e) {
                long mo7758b = mo7758b(j);
                this.f8551b.mo7624c(mo7750c, mo7750c.mo8872f());
                this.f8551b.mo7625d(mo7758b, 1, mo7750c.mo8872f(), 0, null);
                this.f8554e = -1L;
            }
        }
        this.f8556g += mo7745f;
        return 0;
    }

    /* renamed from: b */
    public long mo7758b(long j) {
        return (j * 1000000) / this.f8558i;
    }

    /* renamed from: c */
    public long mo7759c(long j) {
        return (this.f8558i * j) / 1000000;
    }

    /* renamed from: d */
    public void mo7760d(AbstractC1944l abstractC1944l, AbstractC1849b0 abstractC1849b0) {
        this.f8552c = abstractC1944l;
        this.f8551b = abstractC1849b0;
        mo7747l(true);
    }

    /* renamed from: e */
    public void mo7761e(long j) {
        this.f8556g = j;
    }

    /* renamed from: f */
    protected abstract long mo7745f(C2419b0 c2419b0);

    /* renamed from: g */
    public final int mo7762g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        m9446a();
        int i = this.f8557h;
        if (i != 0) {
            if (i == 1) {
                abstractC1910k.mo7651l((int) this.f8555f);
                this.f8557h = 2;
                return 0;
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                C2458p0.m11962i(this.f8553d);
                return m9449k(abstractC1910k, c2041x);
            }
        }
        return m9448j(abstractC1910k);
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected abstract boolean mo7746i(C2419b0 c2419b0, long j, C1959b c1959b);

    /* renamed from: l */
    public void mo7747l(boolean z) {
        int i;
        if (z) {
            this.f8559j = new C1959b();
            this.f8555f = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.f8557h = i;
        this.f8554e = -1L;
        this.f8556g = 0L;
    }

    /* renamed from: m */
    public final void mo7763m(long j, long j2) {
        this.f8550a.mo7752e();
        if (j == 0) {
            mo7747l(!this.f8561l);
        } else if (this.f8557h == 0) {
        } else {
            this.f8554e = mo7759c(j2);
            ((AbstractC1955g) C2458p0.m11962i(this.f8553d)).mo7742c(this.f8554e);
            this.f8557h = 2;
        }
    }
}
