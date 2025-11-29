package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.g */
/* loaded from: classes.dex */
public final class AI01AndOtherAIs extends AI01decoder {
    public AI01AndOtherAIs(BitArray aVar) {
        super(aVar);
    }

    @Override // p067e.p170j.p222b.p235s.p236b0.p237g.p238e.AbstractExpandedDecoder
    /* renamed from: c */
    public String mo5546c() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(m5549a().m5528a(4, 4));
        m5554a(sb, 8, length);
        return m5549a().m5525a(sb, 48);
    }
}
