package p063c.p118i.p195d.p211y.p212d.p213k;

import p063c.p118i.p195d.C2916d;

/* renamed from: c.i.d.y.d.k.a */
/* loaded from: classes.dex */
public final class C3039a {

    /* renamed from: a */
    private final C3040b f12760a = C3040b.f12761a;

    /* renamed from: b */
    private int[] m14508b(C3041c c3041c) {
        int mo10428d = c3041c.mo10428d();
        int[] iArr = new int[mo10428d];
        int i = 0;
        for (int i2 = 1; i2 < this.f12760a.mo10419e() && i < mo10428d; i2++) {
            if (c3041c.mo10426b(i2) == 0) {
                iArr[i] = this.f12760a.mo10421g(i2);
                i++;
            }
        }
        if (i == mo10428d) {
            return iArr;
        }
        throw C2916d.m13950a();
    }

    /* renamed from: c */
    private int[] m14509c(C3041c c3041c, C3041c c3041c2, int[] iArr) {
        int mo10428d = c3041c2.mo10428d();
        int[] iArr2 = new int[mo10428d];
        for (int i = 1; i <= mo10428d; i++) {
            iArr2[mo10428d - i] = this.f12760a.mo10423i(i, c3041c2.mo10427c(i));
        }
        C3041c c3041c3 = new C3041c(this.f12760a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int mo10421g = this.f12760a.mo10421g(iArr[i2]);
            iArr3[i2] = this.f12760a.mo10423i(this.f12760a.mo10424j(0, c3041c.mo10426b(mo10421g)), this.f12760a.mo10421g(c3041c3.mo10426b(mo10421g)));
        }
        return iArr3;
    }

    /* renamed from: d */
    private C3041c[] m14510d(C3041c c3041c, C3041c c3041c2, int i) {
        if (c3041c.mo10428d() < c3041c2.mo10428d()) {
            c3041c2 = c3041c;
            c3041c = c3041c2;
        }
        C3041c mo10420f = this.f12760a.mo10420f();
        C3041c mo10418d = this.f12760a.mo10418d();
        while (true) {
            C3041c c3041c3 = c3041c2;
            c3041c2 = c3041c;
            c3041c = c3041c3;
            C3041c c3041c4 = mo10418d;
            C3041c c3041c5 = mo10420f;
            mo10420f = c3041c4;
            if (c3041c.mo10428d() < i / 2) {
                int mo10427c = mo10420f.mo10427c(0);
                if (mo10427c == 0) {
                    throw C2916d.m13950a();
                }
                int mo10421g = this.f12760a.mo10421g(mo10427c);
                return new C3041c[]{mo10420f.mo10430f(mo10421g), c3041c.mo10430f(mo10421g)};
            } else if (c3041c.mo10429e()) {
                throw C2916d.m13950a();
            } else {
                C3041c mo10420f2 = this.f12760a.mo10420f();
                int mo10421g2 = this.f12760a.mo10421g(c3041c.mo10427c(c3041c.mo10428d()));
                while (c3041c2.mo10428d() >= c3041c.mo10428d() && !c3041c2.mo10429e()) {
                    int mo10428d = c3041c2.mo10428d() - c3041c.mo10428d();
                    int mo10423i = this.f12760a.mo10423i(c3041c2.mo10427c(c3041c2.mo10428d()), mo10421g2);
                    mo10420f2 = mo10420f2.mo10425a(this.f12760a.mo10416b(mo10428d, mo10423i));
                    c3041c2 = c3041c2.mo10434j(c3041c.mo10432h(mo10428d, mo10423i));
                }
                mo10418d = mo10420f2.mo10431g(mo10420f).mo10434j(c3041c5).mo10433i();
            }
        }
    }

    /* renamed from: a */
    public int mo10414a(int[] iArr, int i, int[] iArr2) {
        C3041c c3041c = new C3041c(this.f12760a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int mo10426b = c3041c.mo10426b(this.f12760a.mo10417c(i2));
            iArr3[i - i2] = mo10426b;
            if (mo10426b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        C3041c mo10418d = this.f12760a.mo10418d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int mo10417c = this.f12760a.mo10417c((iArr.length - 1) - i3);
                C3040b c3040b = this.f12760a;
                mo10418d = mo10418d.mo10431g(new C3041c(c3040b, new int[]{c3040b.mo10424j(0, mo10417c), 1}));
            }
        }
        C3041c[] m14510d = m14510d(this.f12760a.mo10416b(i, 1), new C3041c(this.f12760a, iArr3), i);
        C3041c c3041c2 = m14510d[0];
        C3041c c3041c3 = m14510d[1];
        int[] m14508b = m14508b(c3041c2);
        int[] m14509c = m14509c(c3041c3, c3041c2, m14508b);
        for (int i4 = 0; i4 < m14508b.length; i4++) {
            int length = (iArr.length - 1) - this.f12760a.mo10422h(m14508b[i4]);
            if (length < 0) {
                throw C2916d.m13950a();
            }
            iArr[length] = this.f12760a.mo10424j(iArr[length], m14509c[i4]);
        }
        return m14508b.length;
    }
}
