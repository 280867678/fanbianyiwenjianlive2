package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.h */
/* loaded from: classes.dex */
public abstract class AI01decoder extends AbstractExpandedDecoder {
    public AI01decoder(BitArray aVar) {
        super(aVar);
    }

    /* renamed from: b */
    public static void m5553b(StringBuilder sb, int i) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 13; i4++) {
            int charAt = sb.charAt(i4 + i) - '0';
            if ((i4 & 1) == 0) {
                charAt *= 3;
            }
            i3 += charAt;
        }
        int i5 = 10 - (i3 % 10);
        if (i5 != 10) {
            i2 = i5;
        }
        sb.append(i2);
    }

    /* renamed from: a */
    public final void m5555a(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        m5554a(sb, i, length);
    }

    /* renamed from: a */
    public final void m5554a(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            int a = m5549a().m5528a((i3 * 10) + i, 10);
            if (a / 100 == 0) {
                sb.append('0');
            }
            if (a / 10 == 0) {
                sb.append('0');
            }
            sb.append(a);
        }
        m5553b(sb, i2);
    }
}
