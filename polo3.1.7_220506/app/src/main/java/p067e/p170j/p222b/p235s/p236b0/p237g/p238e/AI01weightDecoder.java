package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.i */
/* loaded from: classes.dex */
public abstract class AI01weightDecoder extends AI01decoder {
    public AI01weightDecoder(BitArray aVar) {
        super(aVar);
    }

    /* renamed from: a */
    public abstract int mo5552a(int i);

    /* renamed from: b */
    public final void m5551b(StringBuilder sb, int i, int i2) {
        int a = m5549a().m5528a(i, i2);
        mo5550c(sb, a);
        int a2 = mo5552a(a);
        int i3 = 100000;
        for (int i4 = 0; i4 < 5; i4++) {
            if (a2 / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(a2);
    }

    /* renamed from: c */
    public abstract void mo5550c(StringBuilder sb, int i);
}
