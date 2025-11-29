package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.i2.d */
/* loaded from: classes.dex */
public final class C1871d {
    /* renamed from: a */
    public static void m19540a(long j, C2437b0 c2437b0, AbstractC1867b0[] abstractC1867b0Arr) {
        while (true) {
            boolean z = true;
            if (c2437b0.m17607a() > 1) {
                int m19538c = m19538c(c2437b0);
                int m19538c2 = m19538c(c2437b0);
                int m17603e = c2437b0.m17603e() + m19538c2;
                if (m19538c2 == -1 || m19538c2 > c2437b0.m17607a()) {
                    C2485u.m17296h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    m17603e = c2437b0.m17602f();
                } else if (m19538c == 4 && m19538c2 >= 8) {
                    int m17621D = c2437b0.m17621D();
                    int m17615J = c2437b0.m17615J();
                    int m17594n = m17615J == 49 ? c2437b0.m17594n() : 0;
                    int m17621D2 = c2437b0.m17621D();
                    if (m17615J == 47) {
                        c2437b0.m17608Q(1);
                    }
                    boolean z2 = m17621D == 181 && (m17615J == 49 || m17615J == 47) && m17621D2 == 3;
                    if (m17615J == 49) {
                        if (m17594n != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        m19539b(j, c2437b0, abstractC1867b0Arr);
                    }
                }
                c2437b0.m17609P(m17603e);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m19539b(long j, C2437b0 c2437b0, AbstractC1867b0[] abstractC1867b0Arr) {
        int m17621D = c2437b0.m17621D();
        if (!((m17621D & 64) != 0)) {
            return;
        }
        c2437b0.m17608Q(1);
        int i = (m17621D & 31) * 3;
        int m17603e = c2437b0.m17603e();
        for (AbstractC1867b0 abstractC1867b0 : abstractC1867b0Arr) {
            c2437b0.m17609P(m17603e);
            abstractC1867b0.mo11881c(c2437b0, i);
            abstractC1867b0.mo11875d(j, 1, i, 0, null);
        }
    }

    /* renamed from: c */
    private static int m19538c(C2437b0 c2437b0) {
        int i = 0;
        while (c2437b0.m17607a() != 0) {
            int m17621D = c2437b0.m17621D();
            i += m17621D;
            if (m17621D != 255) {
                return i;
            }
        }
        return -1;
    }
}
