package e.j.b.s.b0.g.e;

import e.j.b.o.a;

/* compiled from: AI01320xDecoder.java */
/* loaded from: classes.dex */
public final class b extends f {
    public b(a aVar) {
        super(aVar);
    }

    @Override // e.j.b.s.b0.g.e.i
    public int a(int i2) {
        return i2 < 10000 ? i2 : i2 - 10000;
    }

    @Override // e.j.b.s.b0.g.e.i
    public void c(StringBuilder sb, int i2) {
        if (i2 < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }
}
