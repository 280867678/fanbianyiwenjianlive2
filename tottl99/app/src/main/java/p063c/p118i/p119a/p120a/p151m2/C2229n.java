package p063c.p118i.p119a.p120a.p151m2;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* renamed from: c.i.a.a.m2.n */
/* loaded from: classes.dex */
public final class C2229n implements AbstractC2191b0, AbstractC2191b0.AbstractC2192a {

    /* renamed from: a */
    public final AbstractC2191b0 f9584a;

    /* renamed from: b */
    private AbstractC2191b0.AbstractC2192a f9585b;

    /* renamed from: c */
    private C2230a[] f9586c = new C2230a[0];

    /* renamed from: d */
    private long f9587d;

    /* renamed from: e */
    long f9588e;

    /* renamed from: f */
    long f9589f;

    /* renamed from: c.i.a.a.m2.n$a */
    /* loaded from: classes.dex */
    private final class C2230a implements AbstractC2231n0 {

        /* renamed from: a */
        public final AbstractC2231n0 f9590a;

        /* renamed from: b */
        private boolean f9591b;

        public C2230a(AbstractC2231n0 abstractC2231n0) {
            this.f9590a = abstractC2231n0;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: a */
        public void mo8371a() {
            this.f9590a.mo8371a();
        }

        /* renamed from: b */
        public void mo8435b() {
            this.f9591b = false;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: f */
        public int mo8372f(C2508w0 c2508w0, C1748f c1748f, boolean z) {
            if (C2229n.this.mo8432f()) {
                return -3;
            }
            if (this.f9591b) {
                c1748f.mo7384m(4);
                return -4;
            }
            int mo8372f = this.f9590a.mo8372f(c2508w0, c1748f, z);
            if (mo8372f == -5) {
                C2503v0 c2503v0 = (C2503v0) C2427f.m11766e(c2508w0.f10716b);
                int i = c2503v0.f10646B;
                if (i != 0 || c2503v0.f10647C != 0) {
                    C2229n c2229n = C2229n.this;
                    int i2 = 0;
                    if (c2229n.f9588e != 0) {
                        i = 0;
                    }
                    if (c2229n.f9589f == Long.MIN_VALUE) {
                        i2 = c2503v0.f10647C;
                    }
                    c2508w0.f10716b = c2503v0.mo9043l().mo9058M(i).mo9059N(i2).mo9050E();
                }
                return -5;
            }
            C2229n c2229n2 = C2229n.this;
            long j = c2229n2.f9589f;
            if (j == Long.MIN_VALUE || ((mo8372f != -4 || c1748f.f7725e < j) && !(mo8372f == -3 && c2229n2.mo8283g() == Long.MIN_VALUE && !c1748f.f7724d))) {
                return mo8372f;
            }
            c1748f.mo7377f();
            c1748f.mo7384m(4);
            this.f9591b = true;
            return -4;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: i */
        public int mo8373i(long j) {
            if (C2229n.this.mo8432f()) {
                return -3;
            }
            return this.f9590a.mo8373i(j);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        public boolean isReady() {
            return !C2229n.this.mo8432f() && this.f9590a.isReady();
        }
    }

    public C2229n(AbstractC2191b0 abstractC2191b0, boolean z, long j, long j2) {
        this.f9584a = abstractC2191b0;
        this.f9587d = z ? j : -9223372036854775807L;
        this.f9588e = j;
        this.f9589f = j2;
    }

    /* renamed from: a */
    private C2506v1 m10730a(long j, C2506v1 c2506v1) {
        long m11980r = C2458p0.m11980r(c2506v1.f10712f, 0L, j - this.f9588e);
        long j2 = c2506v1.f10713g;
        long j3 = this.f9589f;
        long m11980r2 = C2458p0.m11980r(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (m11980r == c2506v1.f10712f && m11980r2 == c2506v1.f10713g) ? c2506v1 : new C2506v1(m11980r, m11980r2);
    }

    /* renamed from: o */
    private static boolean m10731o(long j, AbstractC2399h[] abstractC2399hArr) {
        if (j != 0) {
            for (AbstractC2399h abstractC2399h : abstractC2399hArr) {
                if (abstractC2399h != null) {
                    C2503v0 mo8753n = abstractC2399h.mo8753n();
                    if (!C2470x.m12063a(mo8753n.f10662l, mo8753n.f10659i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        long mo8279b = this.f9584a.mo8279b();
        if (mo8279b != Long.MIN_VALUE) {
            long j = this.f9589f;
            if (j == Long.MIN_VALUE || mo8279b < j) {
                return mo8279b;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        return this.f9584a.mo8280c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f9584a.mo8281d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: e */
    public long mo8282e(long j, C2506v1 c2506v1) {
        long j2 = this.f9588e;
        if (j == j2) {
            return j2;
        }
        return this.f9584a.mo8282e(j, m10730a(j, c2506v1));
    }

    /* renamed from: f */
    boolean mo8432f() {
        return this.f9587d != -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        long mo8283g = this.f9584a.mo8283g();
        if (mo8283g != Long.MIN_VALUE) {
            long j = this.f9589f;
            if (j == Long.MIN_VALUE || mo8283g < j) {
                return mo8283g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        this.f9584a.mo8284h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0.AbstractC2192a
    /* renamed from: k */
    public void mo8292k(AbstractC2191b0 abstractC2191b0) {
        ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9585b)).mo8292k(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0.AbstractC2236a
    /* renamed from: l */
    public void mo8433i(AbstractC2191b0 abstractC2191b0) {
        ((AbstractC2191b0.AbstractC2192a) C2427f.m11766e(this.f9585b)).mo8433i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: m */
    public void mo8285m() {
        this.f9584a.mo8285m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        if (r0 > r7) goto L18;
     */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo8286n(long j) {
        C2230a[] c2230aArr;
        this.f9587d = -9223372036854775807L;
        boolean z = false;
        for (C2230a c2230a : this.f9586c) {
            if (c2230a != null) {
                c2230a.mo8435b();
            }
        }
        long mo8286n = this.f9584a.mo8286n(j);
        if (mo8286n != j) {
            if (mo8286n >= this.f9588e) {
                long j2 = this.f9589f;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            C2427f.m11767f(z);
            return mo8286n;
        }
        z = true;
        C2427f.m11767f(z);
        return mo8286n;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: p */
    public long mo8287p() {
        if (mo8432f()) {
            long j = this.f9587d;
            this.f9587d = -9223372036854775807L;
            long mo8287p = mo8287p();
            return mo8287p != -9223372036854775807L ? mo8287p : j;
        }
        long mo8287p2 = this.f9584a.mo8287p();
        if (mo8287p2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        C2427f.m11767f(mo8287p2 >= this.f9588e);
        long j2 = this.f9589f;
        if (j2 != Long.MIN_VALUE && mo8287p2 > j2) {
            z = false;
        }
        C2427f.m11767f(z);
        return mo8287p2;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: q */
    public void mo8288q(AbstractC2191b0.AbstractC2192a abstractC2192a, long j) {
        this.f9585b = abstractC2192a;
        this.f9584a.mo8288q(this, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
        if (r2 > r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo8289r(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.f9586c = new C2230a[abstractC2231n0Arr.length];
        AbstractC2231n0[] abstractC2231n0Arr2 = new AbstractC2231n0[abstractC2231n0Arr.length];
        int i = 0;
        while (true) {
            AbstractC2231n0 abstractC2231n0 = null;
            if (i >= abstractC2231n0Arr.length) {
                break;
            }
            C2230a[] c2230aArr = this.f9586c;
            c2230aArr[i] = (C2230a) abstractC2231n0Arr[i];
            if (c2230aArr[i] != null) {
                abstractC2231n0 = c2230aArr[i].f9590a;
            }
            abstractC2231n0Arr2[i] = abstractC2231n0;
            i++;
        }
        long mo8289r = this.f9584a.mo8289r(abstractC2399hArr, zArr, abstractC2231n0Arr2, zArr2, j);
        if (mo8432f()) {
            long j3 = this.f9588e;
            if (j == j3 && m10731o(j3, abstractC2399hArr)) {
                j2 = mo8289r;
                this.f9587d = j2;
                if (mo8289r != j) {
                    if (mo8289r >= this.f9588e) {
                        long j4 = this.f9589f;
                        if (j4 != Long.MIN_VALUE) {
                        }
                    }
                    z = false;
                    C2427f.m11767f(z);
                    for (int i2 = 0; i2 < abstractC2231n0Arr.length; i2++) {
                        if (abstractC2231n0Arr2[i2] == null) {
                            this.f9586c[i2] = null;
                        } else {
                            C2230a[] c2230aArr2 = this.f9586c;
                            if (c2230aArr2[i2] == null || c2230aArr2[i2].f9590a != abstractC2231n0Arr2[i2]) {
                                c2230aArr2[i2] = new C2230a(abstractC2231n0Arr2[i2]);
                            }
                        }
                        abstractC2231n0Arr[i2] = this.f9586c[i2];
                    }
                    return mo8289r;
                }
                z = true;
                C2427f.m11767f(z);
                while (i2 < abstractC2231n0Arr.length) {
                }
                return mo8289r;
            }
        }
        j2 = -9223372036854775807L;
        this.f9587d = j2;
        if (mo8289r != j) {
        }
        z = true;
        C2427f.m11767f(z);
        while (i2 < abstractC2231n0Arr.length) {
        }
        return mo8289r;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: s */
    public C2247s0 mo8290s() {
        return this.f9584a.mo8290s();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: u */
    public void mo8291u(long j, boolean z) {
        this.f9584a.mo8291u(j, z);
    }
}
