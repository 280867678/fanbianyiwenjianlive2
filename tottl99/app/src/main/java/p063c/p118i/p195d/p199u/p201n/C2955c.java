package p063c.p118i.p195d.p199u.p201n;

/* renamed from: c.i.d.u.n.c */
/* loaded from: classes.dex */
public final class C2955c {

    /* renamed from: a */
    private final C2953a f12562a;

    public C2955c(C2953a c2953a) {
        this.f12562a = c2953a;
    }

    /* renamed from: b */
    private int[] m14124b(C2954b c2954b) {
        int mo10245f = c2954b.mo10245f();
        int i = 0;
        if (mo10245f == 1) {
            return new int[]{c2954b.mo10243d(1)};
        }
        int[] iArr = new int[mo10245f];
        for (int i2 = 1; i2 < this.f12562a.mo10234f() && i < mo10245f; i2++) {
            if (c2954b.mo10242c(i2) == 0) {
                iArr[i] = this.f12562a.mo10236h(i2);
                i++;
            }
        }
        if (i != mo10245f) {
            throw new C2957e("Error locator degree does not match number of roots");
        }
        return iArr;
    }

    /* renamed from: c */
    private int[] m14125c(C2954b c2954b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int mo10236h = this.f12562a.mo10236h(iArr[i]);
            int i2 = 1;
            for (int i3 = 0; i3 < length; i3++) {
                if (i != i3) {
                    int mo10238j = this.f12562a.mo10238j(iArr[i3], mo10236h);
                    i2 = this.f12562a.mo10238j(i2, (mo10238j & 1) == 0 ? mo10238j | 1 : mo10238j & (-2));
                }
            }
            iArr2[i] = this.f12562a.mo10238j(c2954b.mo10242c(mo10236h), this.f12562a.mo10236h(i2));
            if (this.f12562a.mo10232d() != 0) {
                iArr2[i] = this.f12562a.mo10238j(iArr2[i], mo10236h);
            }
        }
        return iArr2;
    }

    /* renamed from: d */
    private C2954b[] m14126d(C2954b c2954b, C2954b c2954b2, int i) {
        if (c2954b.mo10245f() < c2954b2.mo10245f()) {
            c2954b2 = c2954b;
            c2954b = c2954b2;
        }
        C2954b mo10235g = this.f12562a.mo10235g();
        C2954b mo10233e = this.f12562a.mo10233e();
        do {
            C2954b c2954b3 = c2954b2;
            c2954b2 = c2954b;
            c2954b = c2954b3;
            C2954b c2954b4 = mo10233e;
            C2954b c2954b5 = mo10235g;
            mo10235g = c2954b4;
            if (c2954b.mo10245f() < i / 2) {
                int mo10243d = mo10235g.mo10243d(0);
                if (mo10243d == 0) {
                    throw new C2957e("sigmaTilde(0) was zero");
                }
                int mo10236h = this.f12562a.mo10236h(mo10243d);
                return new C2954b[]{mo10235g.mo10247h(mo10236h), c2954b.mo10247h(mo10236h)};
            } else if (c2954b.mo10246g()) {
                throw new C2957e("r_{i-1} was zero");
            } else {
                C2954b mo10235g2 = this.f12562a.mo10235g();
                int mo10236h2 = this.f12562a.mo10236h(c2954b.mo10243d(c2954b.mo10245f()));
                while (c2954b2.mo10245f() >= c2954b.mo10245f() && !c2954b2.mo10246g()) {
                    int mo10245f = c2954b2.mo10245f() - c2954b.mo10245f();
                    int mo10238j = this.f12562a.mo10238j(c2954b2.mo10243d(c2954b2.mo10245f()), mo10236h2);
                    mo10235g2 = mo10235g2.mo10240a(this.f12562a.mo10230b(mo10245f, mo10238j));
                    c2954b2 = c2954b2.mo10240a(c2954b.mo10249j(mo10245f, mo10238j));
                }
                mo10233e = mo10235g2.mo10248i(mo10235g).mo10240a(c2954b5);
            }
        } while (c2954b2.mo10245f() < c2954b.mo10245f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    /* renamed from: a */
    public void mo10251a(int[] iArr, int i) {
        C2954b c2954b = new C2954b(this.f12562a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            C2953a c2953a = this.f12562a;
            int mo10242c = c2954b.mo10242c(c2953a.mo10231c(c2953a.mo10232d() + i2));
            iArr2[(i - 1) - i2] = mo10242c;
            if (mo10242c != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        C2954b[] m14126d = m14126d(this.f12562a.mo10230b(i, 1), new C2954b(this.f12562a, iArr2), i);
        C2954b c2954b2 = m14126d[0];
        C2954b c2954b3 = m14126d[1];
        int[] m14124b = m14124b(c2954b2);
        int[] m14125c = m14125c(c2954b3, m14124b);
        for (int i3 = 0; i3 < m14124b.length; i3++) {
            int length = (iArr.length - 1) - this.f12562a.mo10237i(m14124b[i3]);
            if (length < 0) {
                throw new C2957e("Bad error location");
            }
            iArr[length] = C2953a.m14104a(iArr[length], m14125c[i3]);
        }
    }
}
