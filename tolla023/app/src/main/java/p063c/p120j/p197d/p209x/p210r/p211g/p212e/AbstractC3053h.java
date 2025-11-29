package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.r.g.e.h */
/* loaded from: classes.dex */
abstract class AbstractC3053h extends AbstractC3055j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3053h(C2981a c2981a) {
        super(c2981a);
    }

    /* renamed from: e */
    private static void m16419e(StringBuilder sb, int i) {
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
    public final void m16418f(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        m16417g(sb, i, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final void m16417g(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            int m16381f = m16412b().m16381f((i3 * 10) + i, 10);
            if (m16381f / 100 == 0) {
                sb.append('0');
            }
            if (m16381f / 10 == 0) {
                sb.append('0');
            }
            sb.append(m16381f);
        }
        m16419e(sb, i2);
    }
}
