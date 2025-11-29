package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.r.g.e.h */
/* loaded from: classes.dex */
abstract class AbstractC3029h extends AbstractC3031j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3029h(C2957a c2957a) {
        super(c2957a);
    }

    /* renamed from: e */
    private static void m15412e(StringBuilder sb, int i) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 13; i4++) {
            int charAt = sb.charAt(i4 + i) - '0';
            if ((i4 & 1) == 0) {
                charAt *= 3;
            }
            i3 += charAt;
        }
        int i5 = 10 - (i3 % 10);
        if (i5 != 10) {
            i2 = i5;
        }
        sb.append(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final void m15411f(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        m15410g(sb, i, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final void m15410g(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            int m15374f = m15405b().m15374f((i3 * 10) + i, 10);
            if (m15374f / 100 == 0) {
                sb.append('0');
            }
            if (m15374f / 10 == 0) {
                sb.append('0');
            }
            sb.append(m15374f);
        }
        m15412e(sb, i2);
    }
}
