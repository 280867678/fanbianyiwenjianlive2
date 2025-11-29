package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.p199u.C2957a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.e.i */
/* loaded from: classes.dex */
public abstract class AbstractC3030i extends AbstractC3029h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3030i(C2957a c2957a) {
        super(c2957a);
    }

    /* renamed from: h */
    protected abstract void mo15409h(StringBuilder sb, int i);

    /* renamed from: i */
    protected abstract int mo15408i(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final void m15407j(StringBuilder sb, int i, int i2) {
        int m15374f = m15405b().m15374f(i, i2);
        mo15409h(sb, m15374f);
        int mo15408i = mo15408i(m15374f);
        int i3 = 100000;
        for (int i4 = 0; i4 < 5; i4++) {
            if (mo15408i / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(mo15408i);
    }
}
