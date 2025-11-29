package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.b */
/* loaded from: classes.dex */
public final class AI01320xDecoder extends AI013x0xDecoder {
    public AI01320xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AI01weightDecoder
    /* renamed from: a */
    public int mo5552a(int i) {
        return i < 10000 ? i : i - 10000;
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AI01weightDecoder
    /* renamed from: c */
    public void mo5550c(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }
}
