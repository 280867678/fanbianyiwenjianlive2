package e.j.b.s.b0.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: AI01392xDecoder.java */
/* loaded from: classes.dex */
public final class c extends h {
    public c(a aVar) {
        super(aVar);
    }

    @Override // e.j.b.s.b0.g.e.j
    public String c() throws NotFoundException, FormatException {
        if (b().c() >= 48) {
            StringBuilder sb = new StringBuilder();
            a(sb, 8);
            int a2 = a().a(48, 2);
            sb.append("(392");
            sb.append(a2);
            sb.append(')');
            sb.append(a().a(50, (String) null).b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
