package p063c.p118i.p195d.p199u;

import p063c.p118i.p195d.AbstractC2932b;
import p063c.p118i.p195d.AbstractC2938h;
import p063c.p118i.p195d.C2940j;

/* renamed from: c.i.d.u.h */
/* loaded from: classes.dex */
public class C2964h extends AbstractC2932b {

    /* renamed from: b */
    private static final byte[] f12528b = new byte[0];

    /* renamed from: c */
    private byte[] f12529c = f12528b;

    /* renamed from: d */
    private final int[] f12530d = new int[32];

    public C2964h(AbstractC2938h abstractC2938h) {
        super(abstractC2938h);
    }

    /* renamed from: g */
    private static int m15643g(int[] iArr) {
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
        throw C2940j.m15749a();
    }

    /* renamed from: h */
    private void m15642h(int i) {
        if (this.f12529c.length < i) {
            this.f12529c = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f12530d[i2] = 0;
        }
    }

    @Override // p063c.p118i.p195d.AbstractC2932b
    /* renamed from: a */
    public AbstractC2932b mo15637a(AbstractC2938h abstractC2938h) {
        return new C2964h(abstractC2938h);
    }

    @Override // p063c.p118i.p195d.AbstractC2932b
    /* renamed from: b */
    public C2958b mo15636b() {
        AbstractC2938h m15767e = m15767e();
        int m15755d = m15767e.m15755d();
        int m15756a = m15767e.m15756a();
        C2958b c2958b = new C2958b(m15755d, m15756a);
        m15642h(m15755d);
        int[] iArr = this.f12530d;
        for (int i = 1; i < 5; i++) {
            byte[] mo15746c = m15767e.mo15746c((m15756a * i) / 5, this.f12529c);
            int i2 = (m15755d << 2) / 5;
            for (int i3 = m15755d / 5; i3 < i2; i3++) {
                int i4 = (mo15746c[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int m15643g = m15643g(iArr);
        byte[] mo15747b = m15767e.mo15747b();
        for (int i5 = 0; i5 < m15756a; i5++) {
            int i6 = i5 * m15755d;
            for (int i7 = 0; i7 < m15755d; i7++) {
                if ((mo15747b[i6 + i7] & 255) < m15643g) {
                    c2958b.m15667m(i7, i5);
                }
            }
        }
        return c2958b;
    }

    @Override // p063c.p118i.p195d.AbstractC2932b
    /* renamed from: c */
    public C2957a mo15644c(int i, C2957a c2957a) {
        AbstractC2938h m15767e = m15767e();
        int m15755d = m15767e.m15755d();
        if (c2957a == null || c2957a.m15687k() < m15755d) {
            c2957a = new C2957a(m15755d);
        } else {
            c2957a.m15694d();
        }
        m15642h(m15755d);
        byte[] mo15746c = m15767e.mo15746c(i, this.f12529c);
        int[] iArr = this.f12530d;
        for (int i2 = 0; i2 < m15755d; i2++) {
            int i3 = (mo15746c[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int m15643g = m15643g(iArr);
        if (m15755d < 3) {
            for (int i4 = 0; i4 < m15755d; i4++) {
                if ((mo15746c[i4] & 255) < m15643g) {
                    c2957a.m15682q(i4);
                }
            }
        } else {
            int i5 = mo15746c[1] & 255;
            int i6 = 1;
            int i7 = mo15746c[0] & 255;
            int i8 = i5;
            while (i6 < m15755d - 1) {
                int i9 = i6 + 1;
                int i10 = mo15746c[i9] & 255;
                if ((((i8 << 2) - i7) - i10) / 2 < m15643g) {
                    c2957a.m15682q(i6);
                }
                i7 = i8;
                i6 = i9;
                i8 = i10;
            }
        }
        return c2957a;
    }
}
