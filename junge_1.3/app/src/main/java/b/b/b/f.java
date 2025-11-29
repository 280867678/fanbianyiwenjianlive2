package b.b.b;

import b.b.b.y.a;
import b.b.b.y.b;
import b.b.b.y.c;

/* loaded from: classes.dex */
public class f extends t<Number> {
    public f(i iVar) {
    }

    @Override // b.b.b.t
    public Number a(a aVar) {
        if (aVar.T() != b.NULL) {
            return Float.valueOf((float) aVar.K());
        }
        aVar.P();
        return null;
    }

    @Override // b.b.b.t
    public void b(c cVar, Number number) {
        Number number2 = number;
        if (number2 == null) {
            cVar.G();
            return;
        }
        i.a(number2.floatValue());
        cVar.M(number2);
    }
}
