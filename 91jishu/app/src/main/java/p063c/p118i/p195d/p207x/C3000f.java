package p063c.p118i.p195d.p207x;

import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.f */
/* loaded from: classes.dex */
public final class C3000f extends AbstractC3010p {

    /* renamed from: i */
    private final int[] f12627i = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: k */
    public int mo15473k(C2957a c2957a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12627i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int m15687k = c2957a.m15687k();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < m15687k; i2++) {
            sb.append((char) (AbstractC3010p.m15481i(c2957a, iArr2, i, AbstractC3010p.f12649d) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = AbstractC3010p.m15479m(c2957a, i, true, AbstractC3010p.f12647b)[1];
        for (int i5 = 0; i5 < 4 && i4 < m15687k; i5++) {
            sb.append((char) (AbstractC3010p.m15481i(c2957a, iArr2, i4, AbstractC3010p.f12649d) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: p */
    EnumC2931a mo15472p() {
        return EnumC2931a.EAN_8;
    }
}
