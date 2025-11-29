package p063c.p118i.p195d.p199u.p201n;

/* renamed from: c.i.d.u.n.c */
/* loaded from: classes.dex */
public final class C2973c {

    /* renamed from: a */
    private final C2971a f12568a;

    public C2973c(C2971a c2971a) {
        this.f12568a = c2971a;
    }

    /* renamed from: b */
    private int[] m15595b(C2972b c2972b) {
        int m15601f = c2972b.m15601f();
        int i = 0;
        if (m15601f == 1) {
            return new int[]{c2972b.m15603d(1)};
        }
        int[] iArr = new int[m15601f];
        for (int i2 = 1; i2 < this.f12568a.m15611f() && i < m15601f; i2++) {
            if (c2972b.m15604c(i2) == 0) {
                iArr[i] = this.f12568a.m15609h(i2);
                i++;
            }
        }
        if (i != m15601f) {
            throw new C2975e("Error locator degree does not match number of roots");
        }
        return iArr;
    }

    /* renamed from: c */
    private int[] m15594c(C2972b c2972b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int m15609h = this.f12568a.m15609h(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int m15607j = this.f12568a.m15607j(iArr[i3], m15609h);
                    i2 = this.f12568a.m15607j(i2, (m15607j & 1) == 0 ? m15607j | 1 : m15607j & (-2));
                }
            }
            iArr2[i] = this.f12568a.m15607j(c2972b.m15604c(m15609h), this.f12568a.m15609h(i2));
            if (this.f12568a.m15613d() != 0) {
                iArr2[i] = this.f12568a.m15607j(iArr2[i], m15609h);
            }
        }
        return iArr2;
    }

    /* renamed from: d */
    private C2972b[] m15593d(C2972b c2972b, C2972b c2972b2, int i) {
        if (c2972b.m15601f() < c2972b2.m15601f()) {
            c2972b2 = c2972b;
            c2972b = c2972b2;
        }
        C2972b m15610g = this.f12568a.m15610g();
        C2972b m15612e = this.f12568a.m15612e();
        do {
            C2972b c2972b3 = c2972b2;
            c2972b2 = c2972b;
            c2972b = c2972b3;
            C2972b c2972b4 = m15612e;
            C2972b c2972b5 = m15610g;
            m15610g = c2972b4;
            if (c2972b.m15601f() < i / 2) {
                int m15603d = m15610g.m15603d(0);
                if (m15603d == 0) {
                    throw new C2975e("sigmaTilde(0) was zero");
                }
                int m15609h = this.f12568a.m15609h(m15603d);
                return new C2972b[]{m15610g.m15599h(m15609h), c2972b.m15599h(m15609h)};
            } else if (c2972b.m15600g()) {
                throw new C2975e("r_{i-1} was zero");
            } else {
                C2972b m15610g2 = this.f12568a.m15610g();
                int m15609h2 = this.f12568a.m15609h(c2972b.m15603d(c2972b.m15601f()));
                while (c2972b2.m15601f() >= c2972b.m15601f() && !c2972b2.m15600g()) {
                    int m15601f = c2972b2.m15601f() - c2972b.m15601f();
                    int m15607j = this.f12568a.m15607j(c2972b2.m15603d(c2972b2.m15601f()), m15609h2);
                    m15610g2 = m15610g2.m15606a(this.f12568a.m15615b(m15601f, m15607j));
                    c2972b2 = c2972b2.m15606a(c2972b.m15597j(m15601f, m15607j));
                }
                m15612e = m15610g2.m15598i(m15610g).m15606a(c2972b5);
            }
        } while (c2972b2.m15601f() < c2972b.m15601f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    /* renamed from: a */
    public void m15596a(int[] iArr, int i) {
        C2972b c2972b = new C2972b(this.f12568a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            C2971a c2971a = this.f12568a;
            int m15604c = c2972b.m15604c(c2971a.m15614c(c2971a.m15613d() + i2));
            iArr2[(i - 1) - i2] = m15604c;
            if (m15604c != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        C2972b[] m15593d = m15593d(this.f12568a.m15615b(i, 1), new C2972b(this.f12568a, iArr2), i);
        C2972b c2972b2 = m15593d[0];
        C2972b c2972b3 = m15593d[1];
        int[] m15595b = m15595b(c2972b2);
        int[] m15594c = m15594c(c2972b3, m15595b);
        for (int i3 = 0; i3 < m15595b.length; i3++) {
            int length = (iArr.length - 1) - this.f12568a.m15608i(m15595b[i3]);
            if (length < 0) {
                throw new C2975e("Bad error location");
            }
            iArr[length] = C2971a.m15616a(iArr[length], m15594c[i3]);
        }
    }
}
