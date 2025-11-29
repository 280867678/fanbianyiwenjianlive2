package e.j.b.s.b0.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: AI01AndOtherAIs.java */
/* loaded from: classes.dex */
public final class g extends h {
    public g(a aVar) {
        super(aVar);
    }

    @Override // e.j.b.s.b0.g.e.j
    public String c() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(a().a(4, 4));
        a(sb, 8, length);
        return a().a(sb, 48);
    }
}
