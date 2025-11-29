package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.f */
/* loaded from: classes.dex */
public abstract class AI013x0xDecoder extends AI01weightDecoder {
    public AI013x0xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AbstractExpandedDecoder
    /* renamed from: c */
    public String mo5546c() throws NotFoundException {
        if (m5547b().m5830c() == 60) {
            StringBuilder sb = new StringBuilder();
            m5555a(sb, 5);
            m5551b(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
