package p063c.p120j.p197d.p201u.p203n;

/* renamed from: c.j.d.u.n.c */
/* loaded from: classes.dex */
public final class C2997c {

    /* renamed from: a */
    private final C2995a f12596a;

    public C2997c(C2995a c2995a) {
        this.f12596a = c2995a;
    }

    /* renamed from: b */
    private int[] m16602b(C2996b c2996b) {
        int m16608f = c2996b.m16608f();
        int i = 0;
        if (m16608f == 1) {
            return new int[]{c2996b.m16610d(1)};
        }
        int[] iArr = new int[m16608f];
        for (int i2 = 1; i2 < this.f12596a.m16618f() && i < m16608f; i2++) {
            if (c2996b.m16611c(i2) == 0) {
                iArr[i] = this.f12596a.m16616h(i2);
                i++;
            }
        }
        if (i != m16608f) {
            throw new C2999e("Error locator degree does not match number of roots");
        }
        return iArr;
    }

    /* renamed from: c */
    private int[] m16601c(C2996b c2996b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int m16616h = this.f12596a.m16616h(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int m16614j = this.f12596a.m16614j(iArr[i3], m16616h);
                    i2 = this.f12596a.m16614j(i2, (m16614j & 1) == 0 ? m16614j | 1 : m16614j & (-2));
                }
            }
            iArr2[i] = this.f12596a.m16614j(c2996b.m16611c(m16616h), this.f12596a.m16616h(i2));
            if (this.f12596a.m16620d() != 0) {
                iArr2[i] = this.f12596a.m16614j(iArr2[i], m16616h);
            }
        }
        return iArr2;
    }

    /* renamed from: d */
    private C2996b[] m16600d(C2996b c2996b, C2996b c2996b2, int i) {
        if (c2996b.m16608f() < c2996b2.m16608f()) {
            c2996b2 = c2996b;
            c2996b = c2996b2;
        }
        C2996b m16617g = this.f12596a.m16617g();
        C2996b m16619e = this.f12596a.m16619e();
        do {
            C2996b c2996b3 = c2996b2;
            c2996b2 = c2996b;
            c2996b = c2996b3;
            C2996b c2996b4 = m16619e;
            C2996b c2996b5 = m16617g;
            m16617g = c2996b4;
            if (c2996b.m16608f() < i / 2) {
                int m16610d = m16617g.m16610d(0);
                if (m16610d == 0) {
                    throw new C2999e("sigmaTilde(0) was zero");
                }
                int m16616h = this.f12596a.m16616h(m16610d);
                return new C2996b[]{m16617g.m16606h(m16616h), c2996b.m16606h(m16616h)};
            } else if (c2996b.m16607g()) {
                throw new C2999e("r_{i-1} was zero");
            } else {
                C2996b m16617g2 = this.f12596a.m16617g();
                int m16616h2 = this.f12596a.m16616h(c2996b.m16610d(c2996b.m16608f()));
                while (c2996b2.m16608f() >= c2996b.m16608f() && !c2996b2.m16607g()) {
                    int m16608f = c2996b2.m16608f() - c2996b.m16608f();
                    int m16614j = this.f12596a.m16614j(c2996b2.m16610d(c2996b2.m16608f()), m16616h2);
                    m16617g2 = m16617g2.m16613a(this.f12596a.m16622b(m16608f, m16614j));
                    c2996b2 = c2996b2.m16613a(c2996b.m16604j(m16608f, m16614j));
                }
                m16619e = m16617g2.m16605i(m16617g).m16613a(c2996b5);
            }
        } while (c2996b2.m16608f() < c2996b.m16608f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    /* renamed from: a */
    public void m16603a(int[] iArr, int i) {
        C2996b c2996b = new C2996b(this.f12596a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            C2995a c2995a = this.f12596a;
            int m16611c = c2996b.m16611c(c2995a.m16621c(c2995a.m16620d() + i2));
            iArr2[(i - 1) - i2] = m16611c;
            if (m16611c != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        C2996b[] m16600d = m16600d(this.f12596a.m16622b(i, 1), new C2996b(this.f12596a, iArr2), i);
        C2996b c2996b2 = m16600d[0];
        C2996b c2996b3 = m16600d[1];
        int[] m16602b = m16602b(c2996b2);
        int[] m16601c = m16601c(c2996b3, m16602b);
        for (int i3 = 0; i3 < m16602b.length; i3++) {
            int length = (iArr.length - 1) - this.f12596a.m16615i(m16602b[i3]);
            if (length < 0) {
                throw new C2999e("Bad error location");
            }
            iArr[length] = C2995a.m16623a(iArr[length], m16601c[i3]);
        }
    }
}
