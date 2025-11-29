package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.d */
/* loaded from: classes.dex */
public final class C1895d {
    /* renamed from: a */
    public static void m20547a(long j, C2461b0 c2461b0, AbstractC1891b0[] abstractC1891b0Arr) {
        while (true) {
            boolean z = true;
            if (c2461b0.m18614a() > 1) {
                int m20545c = m20545c(c2461b0);
                int m20545c2 = m20545c(c2461b0);
                int m18610e = c2461b0.m18610e() + m20545c2;
                if (m20545c2 == -1 || m20545c2 > c2461b0.m18614a()) {
                    C2509u.m18303h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    m18610e = c2461b0.m18609f();
                } else if (m20545c == 4 && m20545c2 >= 8) {
                    int m18628D = c2461b0.m18628D();
                    int m18622J = c2461b0.m18622J();
                    int m18601n = m18622J == 49 ? c2461b0.m18601n() : 0;
                    int m18628D2 = c2461b0.m18628D();
                    if (m18622J == 47) {
                        c2461b0.m18615Q(1);
                    }
                    boolean z2 = m18628D == 181 && (m18622J == 49 || m18622J == 47) && m18628D2 == 3;
                    if (m18622J == 49) {
                        if (m18601n != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        m20546b(j, c2461b0, abstractC1891b0Arr);
                    }
                }
                c2461b0.m18616P(m18610e);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m20546b(long j, C2461b0 c2461b0, AbstractC1891b0[] abstractC1891b0Arr) {
        int m18628D = c2461b0.m18628D();
        if (!((m18628D & 64) != 0)) {
            return;
        }
        c2461b0.m18615Q(1);
        int i = (m18628D & 31) * 3;
        int m18610e = c2461b0.m18610e();
        for (AbstractC1891b0 abstractC1891b0 : abstractC1891b0Arr) {
            c2461b0.m18616P(m18610e);
            abstractC1891b0.mo12791c(c2461b0, i);
            abstractC1891b0.mo12785d(j, 1, i, 0, null);
        }
    }

    /* renamed from: c */
    private static int m20545c(C2461b0 c2461b0) {
        int i = 0;
        while (c2461b0.m18614a() != 0) {
            int m18628D = c2461b0.m18628D();
            i += m18628D;
            if (m18628D != 255) {
                return i;
            }
        }
        return -1;
    }
}
