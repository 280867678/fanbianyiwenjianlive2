package p063c.p120j.p197d.p213y.p214d.p215k;

import p063c.p120j.p197d.C2958d;

/* renamed from: c.j.d.y.d.k.a */
/* loaded from: classes.dex */
public final class C3081a {

    /* renamed from: a */
    private final C3082b f12794a = C3082b.f12795a;

    /* renamed from: b */
    private int[] m16257b(C3083c c3083c) {
        int m16241d = c3083c.m16241d();
        int[] iArr = new int[m16241d];
        int i = 0;
        for (int i2 = 1; i2 < this.f12794a.m16250e() && i < m16241d; i2++) {
            if (c3083c.m16243b(i2) == 0) {
                iArr[i] = this.f12794a.m16248g(i2);
                i++;
            }
        }
        if (i == m16241d) {
            return iArr;
        }
        throw C2958d.m16766a();
    }

    /* renamed from: c */
    private int[] m16256c(C3083c c3083c, C3083c c3083c2, int[] iArr) {
        int m16241d = c3083c2.m16241d();
        int[] iArr2 = new int[m16241d];
        for (int i = 1; i <= m16241d; i++) {
            iArr2[m16241d - i] = this.f12794a.m16246i(i, c3083c2.m16242c(i));
        }
        C3083c c3083c3 = new C3083c(this.f12794a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int m16248g = this.f12794a.m16248g(iArr[i2]);
            iArr3[i2] = this.f12794a.m16246i(this.f12794a.m16245j(0, c3083c.m16243b(m16248g)), this.f12794a.m16248g(c3083c3.m16243b(m16248g)));
        }
        return iArr3;
    }

    /* renamed from: d */
    private C3083c[] m16255d(C3083c c3083c, C3083c c3083c2, int i) {
        if (c3083c.m16241d() < c3083c2.m16241d()) {
            c3083c2 = c3083c;
            c3083c = c3083c2;
        }
        C3083c m16249f = this.f12794a.m16249f();
        C3083c m16251d = this.f12794a.m16251d();
        while (true) {
            C3083c c3083c3 = c3083c2;
            c3083c2 = c3083c;
            c3083c = c3083c3;
            C3083c c3083c4 = m16251d;
            C3083c c3083c5 = m16249f;
            m16249f = c3083c4;
            if (c3083c.m16241d() < i / 2) {
                int m16242c = m16249f.m16242c(0);
                if (m16242c == 0) {
                    throw C2958d.m16766a();
                }
                int m16248g = this.f12794a.m16248g(m16242c);
                return new C3083c[]{m16249f.m16239f(m16248g), c3083c.m16239f(m16248g)};
            } else if (c3083c.m16240e()) {
                throw C2958d.m16766a();
            } else {
                C3083c m16249f2 = this.f12794a.m16249f();
                int m16248g2 = this.f12794a.m16248g(c3083c.m16242c(c3083c.m16241d()));
                while (c3083c2.m16241d() >= c3083c.m16241d() && !c3083c2.m16240e()) {
                    int m16241d = c3083c2.m16241d() - c3083c.m16241d();
                    int m16246i = this.f12794a.m16246i(c3083c2.m16242c(c3083c2.m16241d()), m16248g2);
                    m16249f2 = m16249f2.m16244a(this.f12794a.m16253b(m16241d, m16246i));
                    c3083c2 = c3083c2.m16235j(c3083c.m16237h(m16241d, m16246i));
                }
                m16251d = m16249f2.m16238g(m16249f).m16235j(c3083c5).m16236i();
            }
        }
    }

    /* renamed from: a */
    public int m16258a(int[] iArr, int i, int[] iArr2) {
        C3083c c3083c = new C3083c(this.f12794a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int m16243b = c3083c.m16243b(this.f12794a.m16252c(i2));
            iArr3[i - i2] = m16243b;
            if (m16243b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        C3083c m16251d = this.f12794a.m16251d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int m16252c = this.f12794a.m16252c((iArr.length - 1) - i3);
                C3082b c3082b = this.f12794a;
                m16251d = m16251d.m16238g(new C3083c(c3082b, new int[]{c3082b.m16245j(0, m16252c), 1}));
            }
        }
        C3083c[] m16255d = m16255d(this.f12794a.m16253b(i, 1), new C3083c(this.f12794a, iArr3), i);
        C3083c c3083c2 = m16255d[0];
        C3083c c3083c3 = m16255d[1];
        int[] m16257b = m16257b(c3083c2);
        int[] m16256c = m16256c(c3083c3, c3083c2, m16257b);
        for (int i4 = 0; i4 < m16257b.length; i4++) {
            int length = (iArr.length - 1) - this.f12794a.m16247h(m16257b[i4]);
            if (length < 0) {
                throw C2958d.m16766a();
            }
            iArr[length] = this.f12794a.m16245j(iArr[length], m16256c[i4]);
        }
        return m16257b.length;
    }
}
