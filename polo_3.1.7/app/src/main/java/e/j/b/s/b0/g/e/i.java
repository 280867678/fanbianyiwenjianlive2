package e.j.b.s.b0.g.e;

import e.j.b.o.a;

/* compiled from: AI01weightDecoder.java */
/* loaded from: classes.dex */
public abstract class i extends h {
    public i(a aVar) {
        super(aVar);
    }

    public abstract int a(int i2);

    public final void b(StringBuilder sb, int i2, int i3) {
        int a2 = a().a(i2, i3);
        c(sb, a2);
        int a3 = a(a2);
        int i4 = 100000;
        for (int i5 = 0; i5 < 5; i5++) {
            if (a3 / i4 == 0) {
                sb.append('0');
            }
            i4 /= 10;
        }
        sb.append(a3);
    }

    public abstract void c(StringBuilder sb, int i2);
}
