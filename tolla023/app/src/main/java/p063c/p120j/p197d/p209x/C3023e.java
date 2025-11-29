package p063c.p120j.p197d.p209x;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.e */
/* loaded from: classes.dex */
public final class C3023e extends AbstractC3034p {

    /* renamed from: i */
    static final int[] f12653i = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: j */
    private final int[] f12654j = new int[4];

    /* renamed from: r */
    private static void m16515r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f12653i[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw C2964j.m16756a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: k */
    public int mo16480k(C2981a c2981a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12654j;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m16694k = c2981a.m16694k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < m16694k; i3++) {
            int m16488i = AbstractC3034p.m16488i(c2981a, iArr2, i, AbstractC3034p.f12678e);
            sb.append((char) ((m16488i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m16488i >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        m16515r(sb, i2);
        int i5 = AbstractC3034p.m16486m(c2981a, i, true, AbstractC3034p.f12675b)[1];
        for (int i6 = 0; i6 < 6 && i5 < m16694k; i6++) {
            sb.append((char) (AbstractC3034p.m16488i(c2981a, iArr2, i5, AbstractC3034p.f12677d) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3034p
    /* renamed from: p */
    EnumC2955a mo16479p() {
        return EnumC2955a.EAN_13;
    }
}
