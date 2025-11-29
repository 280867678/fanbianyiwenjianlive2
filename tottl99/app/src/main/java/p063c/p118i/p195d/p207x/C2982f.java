package p063c.p118i.p195d.p207x;

import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.f */
/* loaded from: classes.dex */
public final class C2982f extends AbstractC2992p {

    /* renamed from: i */
    private final int[] f12621i = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: k */
    public int mo10280k(C2939a c2939a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12621i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int mo10177k = c2939a.mo10177k();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < mo10177k; i2++) {
            sb.append((char) (AbstractC2992p.m14259i(c2939a, iArr2, i, AbstractC2992p.f12643d) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = AbstractC2992p.m14260m(c2939a, i, true, AbstractC2992p.f12641b)[1];
        for (int i5 = 0; i5 < 4 && i4 < mo10177k; i5++) {
            sb.append((char) (AbstractC2992p.m14259i(c2939a, iArr2, i4, AbstractC2992p.f12643d) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: p */
    EnumC2913a mo10281p() {
        return EnumC2913a.EAN_8;
    }
}
