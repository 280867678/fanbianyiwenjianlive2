package e.j.b.s.b0.g.e;

import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: AI013x0xDecoder.java */
/* loaded from: classes.dex */
public abstract class f extends i {
    public f(a aVar) {
        super(aVar);
    }

    @Override // e.j.b.s.b0.g.e.j
    public String c() throws NotFoundException {
        if (b().c() == 60) {
            StringBuilder sb = new StringBuilder();
            a(sb, 5);
            b(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
