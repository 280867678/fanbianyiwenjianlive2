package b.b.b;

import b.b.b.y.a;
import b.b.b.y.b;
import b.b.b.y.c;

/* loaded from: classes.dex */
public class e extends t<Number> {
    public e(i iVar) {
    }

    @Override // b.b.b.t
    public Number a(a aVar) {
        if (aVar.T() != b.NULL) {
            return Double.valueOf(aVar.K());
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
        i.a(number2.doubleValue());
        cVar.M(number2);
    }
}
