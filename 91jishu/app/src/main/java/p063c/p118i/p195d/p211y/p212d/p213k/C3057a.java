package p063c.p118i.p195d.p211y.p212d.p213k;

import p063c.p118i.p195d.C2934d;

/* renamed from: c.i.d.y.d.k.a */
/* loaded from: classes.dex */
public final class C3057a {

    /* renamed from: a */
    private final C3058b f12766a = C3058b.f12767a;

    /* renamed from: b */
    private int[] m15250b(C3059c c3059c) {
        int m15234d = c3059c.m15234d();
        int[] iArr = new int[m15234d];
        int i = 0;
        for (int i2 = 1; i2 < this.f12766a.m15243e() && i < m15234d; i2++) {
            if (c3059c.m15236b(i2) == 0) {
                iArr[i] = this.f12766a.m15241g(i2);
                i++;
            }
        }
        if (i == m15234d) {
            return iArr;
        }
        throw C2934d.m15759a();
    }

    /* renamed from: c */
    private int[] m15249c(C3059c c3059c, C3059c c3059c2, int[] iArr) {
        int m15234d = c3059c2.m15234d();
        int[] iArr2 = new int[m15234d];
        for (int i = 1; i <= m15234d; i++) {
            iArr2[m15234d - i] = this.f12766a.m15239i(i, c3059c2.m15235c(i));
        }
        C3059c c3059c3 = new C3059c(this.f12766a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int m15241g = this.f12766a.m15241g(iArr[i2]);
            iArr3[i2] = this.f12766a.m15239i(this.f12766a.m15238j(0, c3059c.m15236b(m15241g)), this.f12766a.m15241g(c3059c3.m15236b(m15241g)));
        }
        return iArr3;
    }

    /* renamed from: d */
    private C3059c[] m15248d(C3059c c3059c, C3059c c3059c2, int i) {
        if (c3059c.m15234d() < c3059c2.m15234d()) {
            c3059c2 = c3059c;
            c3059c = c3059c2;
        }
        C3059c m15242f = this.f12766a.m15242f();
        C3059c m15244d = this.f12766a.m15244d();
        while (true) {
            C3059c c3059c3 = c3059c2;
            c3059c2 = c3059c;
            c3059c = c3059c3;
            C3059c c3059c4 = m15244d;
            C3059c c3059c5 = m15242f;
            m15242f = c3059c4;
            if (c3059c.m15234d() < i / 2) {
                int m15235c = m15242f.m15235c(0);
                if (m15235c == 0) {
                    throw C2934d.m15759a();
                }
                int m15241g = this.f12766a.m15241g(m15235c);
                return new C3059c[]{m15242f.m15232f(m15241g), c3059c.m15232f(m15241g)};
            } else if (c3059c.m15233e()) {
                throw C2934d.m15759a();
            } else {
                C3059c m15242f2 = this.f12766a.m15242f();
                int m15241g2 = this.f12766a.m15241g(c3059c.m15235c(c3059c.m15234d()));
                while (c3059c2.m15234d() >= c3059c.m15234d() && !c3059c2.m15233e()) {
                    int m15234d = c3059c2.m15234d() - c3059c.m15234d();
                    int m15239i = this.f12766a.m15239i(c3059c2.m15235c(c3059c2.m15234d()), m15241g2);
                    m15242f2 = m15242f2.m15237a(this.f12766a.m15246b(m15234d, m15239i));
                    c3059c2 = c3059c2.m15228j(c3059c.m15230h(m15234d, m15239i));
                }
                m15244d = m15242f2.m15231g(m15242f).m15228j(c3059c5).m15229i();
            }
        }
    }

    /* renamed from: a */
    public int m15251a(int[] iArr, int i, int[] iArr2) {
        C3059c c3059c = new C3059c(this.f12766a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int m15236b = c3059c.m15236b(this.f12766a.m15245c(i2));
            iArr3[i - i2] = m15236b;
            if (m15236b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        C3059c m15244d = this.f12766a.m15244d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int m15245c = this.f12766a.m15245c((iArr.length - 1) - i3);
                C3058b c3058b = this.f12766a;
                m15244d = m15244d.m15231g(new C3059c(c3058b, new int[]{c3058b.m15238j(0, m15245c), 1}));
            }
        }
        C3059c[] m15248d = m15248d(this.f12766a.m15246b(i, 1), new C3059c(this.f12766a, iArr3), i);
        C3059c c3059c2 = m15248d[0];
        C3059c c3059c3 = m15248d[1];
        int[] m15250b = m15250b(c3059c2);
        int[] m15249c = m15249c(c3059c3, c3059c2, m15250b);
        for (int i4 = 0; i4 < m15250b.length; i4++) {
            int length = (iArr.length - 1) - this.f12766a.m15240h(m15250b[i4]);
            if (length < 0) {
                throw C2934d.m15759a();
            }
            iArr[length] = this.f12766a.m15238j(iArr[length], m15249c[i4]);
        }
        return m15250b.length;
    }
}
