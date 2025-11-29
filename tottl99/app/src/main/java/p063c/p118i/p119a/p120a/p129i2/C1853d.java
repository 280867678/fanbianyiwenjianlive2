package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.d */
/* loaded from: classes.dex */
public final class C1853d {
    /* renamed from: a */
    public static void m8891a(long j, C2419b0 c2419b0, AbstractC1849b0[] abstractC1849b0Arr) {
        while (true) {
            boolean z = true;
            if (c2419b0.mo8867a() > 1) {
                int m8893c = m8893c(c2419b0);
                int m8893c2 = m8893c(c2419b0);
                int mo8871e = c2419b0.mo8871e() + m8893c2;
                if (m8893c2 == -1 || m8893c2 > c2419b0.mo8867a()) {
                    C2467u.m12054h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    mo8871e = c2419b0.mo8872f();
                } else if (m8893c == 4 && m8893c2 >= 8) {
                    int mo8853D = c2419b0.mo8853D();
                    int mo8859J = c2419b0.mo8859J();
                    int mo8880n = mo8859J == 49 ? c2419b0.mo8880n() : 0;
                    int mo8853D2 = c2419b0.mo8853D();
                    if (mo8859J == 47) {
                        c2419b0.mo8866Q(1);
                    }
                    boolean z2 = mo8853D == 181 && (mo8859J == 49 || mo8859J == 47) && mo8853D2 == 3;
                    if (mo8859J == 49) {
                        if (mo8880n != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        m8892b(j, c2419b0, abstractC1849b0Arr);
                    }
                }
                c2419b0.mo8865P(mo8871e);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m8892b(long j, C2419b0 c2419b0, AbstractC1849b0[] abstractC1849b0Arr) {
        int mo8853D = c2419b0.mo8853D();
        if (!((mo8853D & 64) != 0)) {
            return;
        }
        c2419b0.mo8866Q(1);
        int i = (mo8853D & 31) * 3;
        int mo8871e = c2419b0.mo8871e();
        for (AbstractC1849b0 abstractC1849b0 : abstractC1849b0Arr) {
            c2419b0.mo8865P(mo8871e);
            abstractC1849b0.mo7624c(c2419b0, i);
            abstractC1849b0.mo7625d(j, 1, i, 0, null);
        }
    }

    /* renamed from: c */
    private static int m8893c(C2419b0 c2419b0) {
        int i = 0;
        while (c2419b0.mo8867a() != 0) {
            int mo8853D = c2419b0.mo8853D();
            i += mo8853D;
            if (mo8853D != 255) {
                return i;
            }
        }
        return -1;
    }
}
