package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.r.g.e.h */
/* loaded from: classes.dex */
abstract class AbstractC3011h extends AbstractC3013j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3011h(C2939a c2939a) {
        super(c2939a);
    }

    /* renamed from: e */
    private static void m14345e(StringBuilder sb, int i) {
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
    public final void mo10327f(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        mo10328g(sb, i, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final void mo10328g(StringBuilder sb, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            int mo10354f = mo10330b().mo10354f((i3 * 10) + i, 10);
            if (mo10354f / 100 == 0) {
                sb.append('0');
            }
            if (mo10354f / 10 == 0) {
                sb.append('0');
            }
            sb.append(mo10354f);
        }
        m14345e(sb, i2);
    }
}
