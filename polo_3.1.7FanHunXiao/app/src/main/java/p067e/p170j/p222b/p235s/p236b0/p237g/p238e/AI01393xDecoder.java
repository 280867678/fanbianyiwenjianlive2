package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.d */
/* loaded from: classes.dex */
public final class AI01393xDecoder extends AI01decoder {
    public AI01393xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AbstractExpandedDecoder
    /* renamed from: c */
    public String mo5546c() throws NotFoundException, FormatException {
        if (m5547b().m5830c() >= 48) {
            StringBuilder sb = new StringBuilder();
            m5555a(sb, 8);
            int a = m5549a().m5528a(48, 2);
            sb.append("(393");
            sb.append(a);
            sb.append(')');
            int a2 = m5549a().m5528a(50, 10);
            if (a2 / 100 == 0) {
                sb.append('0');
            }
            if (a2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(a2);
            sb.append(m5549a().m5527a(60, (String) null).m5541b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
