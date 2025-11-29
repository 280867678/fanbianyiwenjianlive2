package p063c.p118i.p195d.p207x;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.e */
/* loaded from: classes.dex */
public final class C2981e extends AbstractC2992p {

    /* renamed from: i */
    static final int[] f12619i = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: j */
    private final int[] f12620j = new int[4];

    /* renamed from: r */
    private static void m14218r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f12619i[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw C2922j.m13963a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: k */
    public int mo10280k(C2939a c2939a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f12620j;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int mo10177k = c2939a.mo10177k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < mo10177k; i3++) {
            int m14259i = AbstractC2992p.m14259i(c2939a, iArr2, i, AbstractC2992p.f12644e);
            sb.append((char) ((m14259i % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (m14259i >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        m14218r(sb, i2);
        int i5 = AbstractC2992p.m14260m(c2939a, i, true, AbstractC2992p.f12641b)[1];
        for (int i6 = 0; i6 < 6 && i5 < mo10177k; i6++) {
            sb.append((char) (AbstractC2992p.m14259i(c2939a, iArr2, i5, AbstractC2992p.f12643d) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2992p
    /* renamed from: p */
    EnumC2913a mo10281p() {
        return EnumC2913a.EAN_13;
    }
}
