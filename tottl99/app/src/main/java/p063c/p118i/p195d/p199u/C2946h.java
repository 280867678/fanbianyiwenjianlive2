package p063c.p118i.p195d.p199u;

import p063c.p118i.p195d.AbstractC2914b;
import p063c.p118i.p195d.AbstractC2920h;
import p063c.p118i.p195d.C2922j;

/* renamed from: c.i.d.u.h */
/* loaded from: classes.dex */
public class C2946h extends AbstractC2914b {

    /* renamed from: b */
    private static final byte[] f12522b = new byte[0];

    /* renamed from: c */
    private byte[] f12523c = f12522b;

    /* renamed from: d */
    private final int[] f12524d = new int[32];

    public C2946h(AbstractC2920h abstractC2920h) {
        super(abstractC2920h);
    }

    /* renamed from: g */
    private static int m14074g(int[] iArr) {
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
        throw C2922j.m13963a();
    }

    /* renamed from: h */
    private void m14075h(int i) {
        if (this.f12523c.length < i) {
            this.f12523c = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f12524d[i2] = 0;
        }
    }

    @Override // p063c.p118i.p195d.AbstractC2914b
    /* renamed from: a */
    public AbstractC2914b mo10115a(AbstractC2920h abstractC2920h) {
        return new C2946h(abstractC2920h);
    }

    @Override // p063c.p118i.p195d.AbstractC2914b
    /* renamed from: b */
    public C2940b mo10116b() {
        AbstractC2920h mo10119e = mo10119e();
        int mo10132d = mo10119e.mo10132d();
        int mo10129a = mo10119e.mo10129a();
        C2940b c2940b = new C2940b(mo10132d, mo10129a);
        m14075h(mo10132d);
        int[] iArr = this.f12524d;
        for (int i = 1; i < 5; i++) {
            byte[] mo10131c = mo10119e.mo10131c((mo10129a * i) / 5, this.f12523c);
            int i2 = (mo10132d << 2) / 5;
            for (int i3 = mo10132d / 5; i3 < i2; i3++) {
                int i4 = (mo10131c[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int m14074g = m14074g(iArr);
        byte[] mo10130b = mo10119e.mo10130b();
        for (int i5 = 0; i5 < mo10129a; i5++) {
            int i6 = i5 * mo10132d;
            for (int i7 = 0; i7 < mo10132d; i7++) {
                if ((mo10130b[i6 + i7] & 255) < m14074g) {
                    c2940b.mo10199m(i7, i5);
                }
            }
        }
        return c2940b;
    }

    @Override // p063c.p118i.p195d.AbstractC2914b
    /* renamed from: c */
    public C2939a mo10117c(int i, C2939a c2939a) {
        AbstractC2920h mo10119e = mo10119e();
        int mo10132d = mo10119e.mo10132d();
        if (c2939a == null || c2939a.mo10177k() < mo10132d) {
            c2939a = new C2939a(mo10132d);
        } else {
            c2939a.mo10169d();
        }
        m14075h(mo10132d);
        byte[] mo10131c = mo10119e.mo10131c(i, this.f12523c);
        int[] iArr = this.f12524d;
        for (int i2 = 0; i2 < mo10132d; i2++) {
            int i3 = (mo10131c[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int m14074g = m14074g(iArr);
        if (mo10132d < 3) {
            for (int i4 = 0; i4 < mo10132d; i4++) {
                if ((mo10131c[i4] & 255) < m14074g) {
                    c2939a.mo10181q(i4);
                }
            }
        } else {
            int i5 = mo10131c[1] & 255;
            int i6 = 1;
            int i7 = mo10131c[0] & 255;
            int i8 = i5;
            while (i6 < mo10132d - 1) {
                int i9 = i6 + 1;
                int i10 = mo10131c[i9] & 255;
                if ((((i8 << 2) - i7) - i10) / 2 < m14074g) {
                    c2939a.mo10181q(i6);
                }
                i7 = i8;
                i6 = i9;
                i8 = i10;
            }
        }
        return c2939a;
    }
}
