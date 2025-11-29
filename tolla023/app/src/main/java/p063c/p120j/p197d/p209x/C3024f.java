package p063c.p120j.p197d.p209x;

import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.f */
/* loaded from: classes.dex */
public final class C3024f extends AbstractC3034p {

    /* renamed from: i */
    private final int[] f12655i = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: k */
    public int mo16480k(C2981a c2981a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12655i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m16694k = c2981a.m16694k();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < m16694k; i2++) {
            sb.append((char) (AbstractC3034p.m16488i(c2981a, iArr2, i, AbstractC3034p.f12677d) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = AbstractC3034p.m16486m(c2981a, i, true, AbstractC3034p.f12675b)[1];
        for (int i5 = 0; i5 < 4 && i4 < m16694k; i5++) {
            sb.append((char) (AbstractC3034p.m16488i(c2981a, iArr2, i4, AbstractC3034p.f12677d) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: p */
    EnumC2955a mo16479p() {
        return EnumC2955a.EAN_8;
    }
}
