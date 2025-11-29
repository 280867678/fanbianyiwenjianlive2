package p063c.p118i.p119a.p120a.p129i2.p132g0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2058w;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.g0.c */
/* loaded from: classes.dex */
public final class C1890c implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8093a = C1888a.f8088b;

    /* renamed from: g */
    private AbstractC1962l f8099g;

    /* renamed from: i */
    private boolean f8101i;

    /* renamed from: j */
    private long f8102j;

    /* renamed from: k */
    private int f8103k;

    /* renamed from: l */
    private int f8104l;

    /* renamed from: m */
    private int f8105m;

    /* renamed from: n */
    private long f8106n;

    /* renamed from: o */
    private boolean f8107o;

    /* renamed from: p */
    private C1889b f8108p;

    /* renamed from: q */
    private C1894f f8109q;

    /* renamed from: b */
    private final C2437b0 f8094b = new C2437b0(4);

    /* renamed from: c */
    private final C2437b0 f8095c = new C2437b0(9);

    /* renamed from: d */
    private final C2437b0 f8096d = new C2437b0(11);

    /* renamed from: e */
    private final C2437b0 f8097e = new C2437b0();

    /* renamed from: f */
    private final C1891d f8098f = new C1891d();

    /* renamed from: h */
    private int f8100h = 1;

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: a */
    private void m19488a() {
        if (!this.f8107o) {
            this.f8099g.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
            this.f8107o = true;
        }
    }

    /* renamed from: d */
    private long m19487d() {
        if (this.f8101i) {
            return this.f8102j + this.f8106n;
        }
        if (this.f8098f.m19480d() != -9223372036854775807L) {
            return this.f8106n;
        }
        return 0L;
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC1917j[] m19486f() {
        return new AbstractC1917j[]{new C1890c()};
    }

    /* renamed from: h */
    private C2437b0 m19485h(AbstractC1928k abstractC1928k) {
        if (this.f8105m > this.f8097e.m17606b()) {
            C2437b0 c2437b0 = this.f8097e;
            c2437b0.m17611N(new byte[Math.max(c2437b0.m17606b() * 2, this.f8105m)], 0);
        } else {
            this.f8097e.m17609P(0);
        }
        this.f8097e.m17610O(this.f8105m);
        abstractC1928k.readFully(this.f8097e.m17604d(), 0, this.f8105m);
        return this.f8097e;
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: i */
    private boolean m19484i(AbstractC1928k abstractC1928k) {
        boolean z = false;
        if (!abstractC1928k.mo18898c(this.f8095c.m17604d(), 0, 9, true)) {
            return false;
        }
        this.f8095c.m17609P(0);
        this.f8095c.m17608Q(4);
        int m17621D = this.f8095c.m17621D();
        boolean z2 = (m17621D & 4) != 0;
        if ((m17621D & 1) != 0) {
            z = true;
        }
        if (z2 && this.f8108p == null) {
            this.f8108p = new C1889b(this.f8099g.mo11906f(8, 1));
        }
        if (z && this.f8109q == null) {
            this.f8109q = new C1894f(this.f8099g.mo11906f(9, 2));
        }
        this.f8099g.mo11894o();
        this.f8103k = (this.f8095c.m17594n() - 9) + 4;
        this.f8100h = 2;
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
    private boolean m19483j(AbstractC1928k abstractC1928k) {
        boolean z;
        AbstractC1892e abstractC1892e;
        long m19487d = m19487d();
        int i = this.f8104l;
        boolean z2 = false;
        if (i == 8 && this.f8108p != null) {
            m19488a();
            abstractC1892e = this.f8108p;
        } else if (i != 9 || this.f8109q == null) {
            if (i != 18 || this.f8107o) {
                abstractC1928k.mo18891l(this.f8105m);
                z = false;
                if (!this.f8101i && z2) {
                    this.f8101i = true;
                    this.f8102j = this.f8098f.m19480d() != -9223372036854775807L ? -this.f8106n : 0L;
                }
                this.f8103k = 4;
                this.f8100h = 2;
                return z;
            }
            z2 = this.f8098f.m19468a(m19485h(abstractC1928k), m19487d);
            long m19480d = this.f8098f.m19480d();
            if (m19480d != -9223372036854775807L) {
                this.f8099g.mo11902i(new C2058w(this.f8098f.m19479e(), this.f8098f.m19478f(), m19480d));
                this.f8107o = true;
            }
            z = true;
            if (!this.f8101i) {
                this.f8101i = true;
                this.f8102j = this.f8098f.m19480d() != -9223372036854775807L ? -this.f8106n : 0L;
            }
            this.f8103k = 4;
            this.f8100h = 2;
            return z;
        } else {
            m19488a();
            abstractC1892e = this.f8109q;
        }
        z2 = abstractC1892e.m19468a(m19485h(abstractC1928k), m19487d);
        z = true;
        if (!this.f8101i) {
        }
        this.f8103k = 4;
        this.f8100h = 2;
        return z;
    }

    /* renamed from: k */
    private boolean m19482k(AbstractC1928k abstractC1928k) {
        if (!abstractC1928k.mo18898c(this.f8096d.m17604d(), 0, 11, true)) {
            return false;
        }
        this.f8096d.m17609P(0);
        this.f8104l = this.f8096d.m17621D();
        this.f8105m = this.f8096d.m17618G();
        this.f8106n = this.f8096d.m17618G();
        this.f8106n = ((this.f8096d.m17621D() << 24) | this.f8106n) * 1000;
        this.f8096d.m17608Q(3);
        this.f8100h = 4;
        return true;
    }

    /* renamed from: l */
    private void m19481l(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18891l(this.f8103k);
        this.f8103k = 0;
        this.f8100h = 3;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8099g = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        if (j == 0) {
            this.f8100h = 1;
            this.f8101i = false;
        } else {
            this.f8100h = 3;
        }
        this.f8103k = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18889o(this.f8094b.m17604d(), 0, 3);
        this.f8094b.m17609P(0);
        if (this.f8094b.m17618G() != 4607062) {
            return false;
        }
        abstractC1928k.mo18889o(this.f8094b.m17604d(), 0, 2);
        this.f8094b.m17609P(0);
        if ((this.f8094b.m17615J() & 250) != 0) {
            return false;
        }
        abstractC1928k.mo18889o(this.f8094b.m17604d(), 0, 4);
        this.f8094b.m17609P(0);
        int m17594n = this.f8094b.m17594n();
        abstractC1928k.mo18892k();
        abstractC1928k.mo18895g(m17594n);
        abstractC1928k.mo18889o(this.f8094b.m17604d(), 0, 4);
        this.f8094b.m17609P(0);
        return this.f8094b.m17594n() == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        C2445f.m17557h(this.f8099g);
        while (true) {
            int i = this.f8100h;
            if (i != 1) {
                if (i == 2) {
                    m19481l(abstractC1928k);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (m19483j(abstractC1928k)) {
                        return 0;
                    }
                } else if (!m19482k(abstractC1928k)) {
                    return -1;
                }
            } else if (!m19484i(abstractC1928k)) {
                return -1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
