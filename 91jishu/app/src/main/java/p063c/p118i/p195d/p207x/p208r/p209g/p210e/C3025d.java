package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.p199u.C2957a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.e.d */
/* loaded from: classes.dex */
public final class C3025d extends AbstractC3029h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3025d(C2957a c2957a) {
        super(c2957a);
    }

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3031j
    /* renamed from: d */
    public String mo15403d() {
        if (m15404c().m15687k() >= 48) {
            StringBuilder sb = new StringBuilder();
            m15411f(sb, 8);
            int m15374f = m15405b().m15374f(48, 2);
            sb.append("(393");
            sb.append(m15374f);
            sb.append(')');
            int m15374f2 = m15405b().m15374f(50, 10);
            if (m15374f2 / 100 == 0) {
                sb.append('0');
            }
            if (m15374f2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(m15374f2);
            sb.append(m15405b().m15377c(60, null).m15390b());
            return sb.toString();
        }
        throw C2940j.m15749a();
    }
}
