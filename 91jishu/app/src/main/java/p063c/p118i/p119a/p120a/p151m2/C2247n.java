package p063c.p118i.p119a.p120a.p151m2;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* renamed from: c.i.a.a.m2.n */
/* loaded from: classes.dex */
public final class C2247n implements AbstractC2209b0, AbstractC2209b0.AbstractC2210a {

    /* renamed from: a */
    public final AbstractC2209b0 f9590a;

    /* renamed from: b */
    private AbstractC2209b0.AbstractC2210a f9591b;

    /* renamed from: c */
    private C2248a[] f9592c = new C2248a[0];

    /* renamed from: d */
    private long f9593d;

    /* renamed from: e */
    long f9594e;

    /* renamed from: f */
    long f9595f;

    /* renamed from: c.i.a.a.m2.n$a */
    /* loaded from: classes.dex */
    private final class C2248a implements AbstractC2249n0 {

        /* renamed from: a */
        public final AbstractC2249n0 f9596a;

        /* renamed from: b */
        private boolean f9597b;

        public C2248a(AbstractC2249n0 abstractC2249n0) {
            this.f9596a = abstractC2249n0;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: a */
        public void mo11944a() {
            this.f9596a.mo11944a();
        }

        /* renamed from: b */
        public void m18291b() {
            this.f9597b = false;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: f */
        public int mo11940f(C2526w0 c2526w0, C1766f c1766f, boolean z) {
            if (C2247n.this.m18294f()) {
                return -3;
            }
            if (this.f9597b) {
                c1766f.m19841m(4);
                return -4;
            }
            int mo11940f = this.f9596a.mo11940f(c2526w0, c1766f, z);
            if (mo11940f == -5) {
                C2521v0 c2521v0 = (C2521v0) C2445f.m17560e(c2526w0.f10722b);
                int i = c2521v0.f10652B;
                if (i != 0 || c2521v0.f10653C != 0) {
                    C2247n c2247n = C2247n.this;
                    int i2 = 0;
                    if (c2247n.f9594e != 0) {
                        i = 0;
                    }
                    if (c2247n.f9595f == Long.MIN_VALUE) {
                        i2 = c2521v0.f10653C;
                    }
                    c2526w0.f10722b = c2521v0.m17045l().m17030M(i).m17029N(i2).m17038E();
                }
                return -5;
            }
            C2247n c2247n2 = C2247n.this;
            long j = c2247n2.f9595f;
            if (j == Long.MIN_VALUE || ((mo11940f != -4 || c1766f.f7731e < j) && !(mo11940f == -3 && c2247n2.mo11719g() == Long.MIN_VALUE && !c1766f.f7730d))) {
                return mo11940f;
            }
            c1766f.mo18113f();
            c1766f.m19841m(4);
            this.f9597b = true;
            return -4;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: i */
        public int mo11939i(long j) {
            if (C2247n.this.m18294f()) {
                return -3;
            }
            return this.f9596a.mo11939i(j);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        public boolean isReady() {
            return !C2247n.this.m18294f() && this.f9596a.isReady();
        }
    }

    public C2247n(AbstractC2209b0 abstractC2209b0, boolean z, long j, long j2) {
        this.f9590a = abstractC2209b0;
        this.f9593d = z ? j : -9223372036854775807L;
        this.f9594e = j;
        this.f9595f = j2;
    }

    /* renamed from: a */
    private C2524v1 m18295a(long j, C2524v1 c2524v1) {
        long m17369r = C2476p0.m17369r(c2524v1.f10718f, 0L, j - this.f9594e);
        long j2 = c2524v1.f10719g;
        long j3 = this.f9595f;
        long m17369r2 = C2476p0.m17369r(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (m17369r == c2524v1.f10718f && m17369r2 == c2524v1.f10719g) ? c2524v1 : new C2524v1(m17369r, m17369r2);
    }

    /* renamed from: o */
    private static boolean m18292o(long j, AbstractC2417h[] abstractC2417hArr) {
        if (j != 0) {
            for (AbstractC2417h abstractC2417h : abstractC2417hArr) {
                if (abstractC2417h != null) {
                    C2521v0 mo17686n = abstractC2417h.mo17686n();
                    if (!C2488x.m17287a(mo17686n.f10668l, mo17686n.f10665i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        long mo11724b = this.f9590a.mo11724b();
        if (mo11724b != Long.MIN_VALUE) {
            long j = this.f9595f;
            if (j == Long.MIN_VALUE || mo11724b < j) {
                return mo11724b;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        return this.f9590a.mo11723c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f9590a.mo11722d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: e */
    public long mo11721e(long j, C2524v1 c2524v1) {
        long j2 = this.f9594e;
        if (j == j2) {
            return j2;
        }
        return this.f9590a.mo11721e(j, m18295a(j, c2524v1));
    }

    /* renamed from: f */
    boolean m18294f() {
        return this.f9593d != -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        long mo11719g = this.f9590a.mo11719g();
        if (mo11719g != Long.MIN_VALUE) {
            long j = this.f9595f;
            if (j == Long.MIN_VALUE || mo11719g < j) {
                return mo11719g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        this.f9590a.mo11718h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0.AbstractC2210a
    /* renamed from: k */
    public void mo17103k(AbstractC2209b0 abstractC2209b0) {
        ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9591b)).mo17103k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0.AbstractC2254a
    /* renamed from: l */
    public void mo11717i(AbstractC2209b0 abstractC2209b0) {
        ((AbstractC2209b0.AbstractC2210a) C2445f.m17560e(this.f9591b)).mo11717i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: m */
    public void mo11715m() {
        this.f9590a.mo11715m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        if (r0 > r7) goto L18;
     */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo11714n(long j) {
        C2248a[] c2248aArr;
        this.f9593d = -9223372036854775807L;
        boolean z = false;
        for (C2248a c2248a : this.f9592c) {
            if (c2248a != null) {
                c2248a.m18291b();
            }
        }
        long mo11714n = this.f9590a.mo11714n(j);
        if (mo11714n != j) {
            if (mo11714n >= this.f9594e) {
                long j2 = this.f9595f;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            C2445f.m17559f(z);
            return mo11714n;
        }
        z = true;
        C2445f.m17559f(z);
        return mo11714n;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: p */
    public long mo11712p() {
        if (m18294f()) {
            long j = this.f9593d;
            this.f9593d = -9223372036854775807L;
            long mo11712p = mo11712p();
            return mo11712p != -9223372036854775807L ? mo11712p : j;
        }
        long mo11712p2 = this.f9590a.mo11712p();
        if (mo11712p2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        C2445f.m17559f(mo11712p2 >= this.f9594e);
        long j2 = this.f9595f;
        if (j2 != Long.MIN_VALUE && mo11712p2 > j2) {
            z = false;
        }
        C2445f.m17559f(z);
        return mo11712p2;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: q */
    public void mo11711q(AbstractC2209b0.AbstractC2210a abstractC2210a, long j) {
        this.f9591b = abstractC2210a;
        this.f9590a.mo11711q(this, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
        if (r2 > r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo11710r(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.f9592c = new C2248a[abstractC2249n0Arr.length];
        AbstractC2249n0[] abstractC2249n0Arr2 = new AbstractC2249n0[abstractC2249n0Arr.length];
        int i = 0;
        while (true) {
            AbstractC2249n0 abstractC2249n0 = null;
            if (i >= abstractC2249n0Arr.length) {
                break;
            }
            C2248a[] c2248aArr = this.f9592c;
            c2248aArr[i] = (C2248a) abstractC2249n0Arr[i];
            if (c2248aArr[i] != null) {
                abstractC2249n0 = c2248aArr[i].f9596a;
            }
            abstractC2249n0Arr2[i] = abstractC2249n0;
            i++;
        }
        long mo11710r = this.f9590a.mo11710r(abstractC2417hArr, zArr, abstractC2249n0Arr2, zArr2, j);
        if (m18294f()) {
            long j3 = this.f9594e;
            if (j == j3 && m18292o(j3, abstractC2417hArr)) {
                j2 = mo11710r;
                this.f9593d = j2;
                if (mo11710r != j) {
                    if (mo11710r >= this.f9594e) {
                        long j4 = this.f9595f;
                        if (j4 != Long.MIN_VALUE) {
                        }
                    }
                    z = false;
                    C2445f.m17559f(z);
                    for (int i2 = 0; i2 < abstractC2249n0Arr.length; i2++) {
                        if (abstractC2249n0Arr2[i2] == null) {
                            this.f9592c[i2] = null;
                        } else {
                            C2248a[] c2248aArr2 = this.f9592c;
                            if (c2248aArr2[i2] == null || c2248aArr2[i2].f9596a != abstractC2249n0Arr2[i2]) {
                                c2248aArr2[i2] = new C2248a(abstractC2249n0Arr2[i2]);
                            }
                        }
                        abstractC2249n0Arr[i2] = this.f9592c[i2];
                    }
                    return mo11710r;
                }
                z = true;
                C2445f.m17559f(z);
                while (i2 < abstractC2249n0Arr.length) {
                }
                return mo11710r;
            }
        }
        j2 = -9223372036854775807L;
        this.f9593d = j2;
        if (mo11710r != j) {
        }
        z = true;
        C2445f.m17559f(z);
        while (i2 < abstractC2249n0Arr.length) {
        }
        return mo11710r;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: s */
    public C2265s0 mo11709s() {
        return this.f9590a.mo11709s();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: u */
    public void mo11707u(long j, boolean z) {
        this.f9590a.mo11707u(j, z);
    }
}
