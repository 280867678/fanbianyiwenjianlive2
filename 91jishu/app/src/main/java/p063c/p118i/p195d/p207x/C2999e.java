package p063c.p118i.p195d.p207x;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.e */
/* loaded from: classes.dex */
public final class C2999e extends AbstractC3010p {

    /* renamed from: i */
    static final int[] f12625i = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: j */
    private final int[] f12626j = new int[4];

    /* renamed from: r */
    private static void m15508r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f12625i[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw C2940j.m15749a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: k */
    public int mo15473k(C2957a c2957a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12626j;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m15687k = c2957a.m15687k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < m15687k; i3++) {
            int m15481i = AbstractC3010p.m15481i(c2957a, iArr2, i, AbstractC3010p.f12650e);
            sb.append((char) ((m15481i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m15481i >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        m15508r(sb, i2);
        int i5 = AbstractC3010p.m15479m(c2957a, i, true, AbstractC3010p.f12647b)[1];
        for (int i6 = 0; i6 < 6 && i5 < m15687k; i6++) {
            sb.append((char) (AbstractC3010p.m15481i(c2957a, iArr2, i5, AbstractC3010p.f12649d) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: p */
    EnumC2931a mo15472p() {
        return EnumC2931a.EAN_13;
    }
}
