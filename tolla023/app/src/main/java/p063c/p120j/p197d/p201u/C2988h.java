package p063c.p120j.p197d.p201u;

import p063c.p120j.p197d.AbstractC2956b;
import p063c.p120j.p197d.AbstractC2962h;
import p063c.p120j.p197d.C2964j;

/* renamed from: c.j.d.u.h */
/* loaded from: classes.dex */
public class C2988h extends AbstractC2956b {

    /* renamed from: b */
    private static final byte[] f12556b = new byte[0];

    /* renamed from: c */
    private byte[] f12557c = f12556b;

    /* renamed from: d */
    private final int[] f12558d = new int[32];

    public C2988h(AbstractC2962h abstractC2962h) {
        super(abstractC2962h);
    }

    /* renamed from: g */
    private static int m16650g(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 <= i5) {
            int i10 = i3;
            i3 = i5;
            i5 = i10;
        }
        if (i3 - i5 > length / 16) {
            int i11 = i3 - 1;
            int i12 = i11;
            int i13 = -1;
            while (i11 > i5) {
                int i14 = i11 - i5;
                int i15 = i14 * i14 * (i3 - i11) * (i2 - iArr[i11]);
                if (i15 > i13) {
                    i12 = i11;
                    i13 = i15;
                }
                i11--;
            }
            return i12 << 3;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: h */
    private void m16649h(int i) {
        if (this.f12557c.length < i) {
            this.f12557c = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f12558d[i2] = 0;
        }
    }

    @Override // p063c.p120j.p197d.AbstractC2956b
    /* renamed from: a */
    public AbstractC2956b mo16644a(AbstractC2962h abstractC2962h) {
        return new C2988h(abstractC2962h);
    }

    @Override // p063c.p120j.p197d.AbstractC2956b
    /* renamed from: b */
    public C2982b mo16643b() {
        AbstractC2962h m16774e = m16774e();
        int m16762d = m16774e.m16762d();
        int m16763a = m16774e.m16763a();
        C2982b c2982b = new C2982b(m16762d, m16763a);
        m16649h(m16762d);
        int[] iArr = this.f12558d;
        for (int i = 1; i < 5; i++) {
            byte[] mo16753c = m16774e.mo16753c((m16763a * i) / 5, this.f12557c);
            int i2 = (m16762d << 2) / 5;
            for (int i3 = m16762d / 5; i3 < i2; i3++) {
                int i4 = (mo16753c[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int m16650g = m16650g(iArr);
        byte[] mo16754b = m16774e.mo16754b();
        for (int i5 = 0; i5 < m16763a; i5++) {
            int i6 = i5 * m16762d;
            for (int i7 = 0; i7 < m16762d; i7++) {
                if ((mo16754b[i6 + i7] & 255) < m16650g) {
                    c2982b.m16674l(i7, i5);
                }
            }
        }
        return c2982b;
    }

    @Override // p063c.p120j.p197d.AbstractC2956b
    /* renamed from: c */
    public C2981a mo16651c(int i, C2981a c2981a) {
        AbstractC2962h m16774e = m16774e();
        int m16762d = m16774e.m16762d();
        if (c2981a == null || c2981a.m16694k() < m16762d) {
            c2981a = new C2981a(m16762d);
        } else {
            c2981a.m16701d();
        }
        m16649h(m16762d);
        byte[] mo16753c = m16774e.mo16753c(i, this.f12557c);
        int[] iArr = this.f12558d;
        for (int i2 = 0; i2 < m16762d; i2++) {
            int i3 = (mo16753c[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int m16650g = m16650g(iArr);
        if (m16762d < 3) {
            for (int i4 = 0; i4 < m16762d; i4++) {
                if ((mo16753c[i4] & 255) < m16650g) {
                    c2981a.m16689q(i4);
                }
            }
        } else {
            int i5 = mo16753c[1] & 255;
            int i6 = 1;
            int i7 = mo16753c[0] & 255;
            int i8 = i5;
            while (i6 < m16762d - 1) {
                int i9 = i6 + 1;
                int i10 = mo16753c[i9] & 255;
                if ((((i8 << 2) - i7) - i10) / 2 < m16650g) {
                    c2981a.m16689q(i6);
                }
                i7 = i8;
                i6 = i9;
                i8 = i10;
            }
        }
        return c2981a;
    }
}
