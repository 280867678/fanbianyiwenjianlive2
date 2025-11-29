package p063c.p118i.p119a.p120a.p129i2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.C2053s;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2128a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2150h;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: c.i.a.a.i2.q */
/* loaded from: classes.dex */
public final class C2050q {

    /* renamed from: c.i.a.a.i2.q$a */
    /* loaded from: classes.dex */
    public static final class C2051a {

        /* renamed from: a */
        public C2053s f9001a;

        public C2051a(C2053s c2053s) {
            this.f9001a = c2053s;
        }
    }

    /* renamed from: a */
    public static boolean m18922a(AbstractC1928k abstractC1928k) {
        C2437b0 c2437b0 = new C2437b0(4);
        abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 4);
        return c2437b0.m17619F() == 1716281667;
    }

    /* renamed from: b */
    public static int m18921b(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18892k();
        C2437b0 c2437b0 = new C2437b0(2);
        abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 2);
        int m17615J = c2437b0.m17615J();
        int i = m17615J >> 2;
        abstractC1928k.mo18892k();
        if (i == 16382) {
            return m17615J;
        }
        throw new C1852h1("First frame does not start with sync code.");
    }

    /* renamed from: c */
    public static C2110a m18920c(AbstractC1928k abstractC1928k, boolean z) {
        C2110a m18884a = new C2057v().m18884a(abstractC1928k, z ? null : C2150h.f9280a);
        if (m18884a == null || m18884a.m18638E() == 0) {
            return null;
        }
        return m18884a;
    }

    /* renamed from: d */
    public static C2110a m18919d(AbstractC1928k abstractC1928k, boolean z) {
        abstractC1928k.mo18892k();
        long mo18896f = abstractC1928k.mo18896f();
        C2110a m18920c = m18920c(abstractC1928k, z);
        abstractC1928k.mo18891l((int) (abstractC1928k.mo18896f() - mo18896f));
        return m18920c;
    }

    /* renamed from: e */
    public static boolean m18918e(AbstractC1928k abstractC1928k, C2051a c2051a) {
        C2053s m18909b;
        abstractC1928k.mo18892k();
        C2435a0 c2435a0 = new C2435a0(new byte[4]);
        abstractC1928k.mo18889o(c2435a0.f10397a, 0, 4);
        boolean m17637g = c2435a0.m17637g();
        int m17636h = c2435a0.m17636h(7);
        int m17636h2 = c2435a0.m17636h(24) + 4;
        if (m17636h == 0) {
            m18909b = m18914i(abstractC1928k);
        } else {
            C2053s c2053s = c2051a.f9001a;
            if (c2053s == null) {
                throw new IllegalArgumentException();
            }
            if (m17636h == 3) {
                m18909b = c2053s.m18908c(m18916g(abstractC1928k, m17636h2));
            } else if (m17636h == 4) {
                m18909b = c2053s.m18907d(m18912k(abstractC1928k, m17636h2));
            } else if (m17636h != 6) {
                abstractC1928k.mo18891l(m17636h2);
                return m17637g;
            } else {
                m18909b = c2053s.m18909b(Collections.singletonList(m18917f(abstractC1928k, m17636h2)));
            }
        }
        c2051a.f9001a = m18909b;
        return m17637g;
    }

    /* renamed from: f */
    private static C2128a m18917f(AbstractC1928k abstractC1928k, int i) {
        C2437b0 c2437b0 = new C2437b0(i);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, i);
        c2437b0.m17608Q(4);
        int m17594n = c2437b0.m17594n();
        String m17623B = c2437b0.m17623B(c2437b0.m17594n(), C2641c.f11986a);
        String m17624A = c2437b0.m17624A(c2437b0.m17594n());
        int m17594n2 = c2437b0.m17594n();
        int m17594n3 = c2437b0.m17594n();
        int m17594n4 = c2437b0.m17594n();
        int m17594n5 = c2437b0.m17594n();
        int m17594n6 = c2437b0.m17594n();
        byte[] bArr = new byte[m17594n6];
        c2437b0.m17598j(bArr, 0, m17594n6);
        return new C2128a(m17594n, m17623B, m17624A, m17594n2, m17594n3, m17594n4, m17594n5, bArr);
    }

    /* renamed from: g */
    private static C2053s.C2054a m18916g(AbstractC1928k abstractC1928k, int i) {
        C2437b0 c2437b0 = new C2437b0(i);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, i);
        return m18915h(c2437b0);
    }

    /* renamed from: h */
    public static C2053s.C2054a m18915h(C2437b0 c2437b0) {
        c2437b0.m17608Q(1);
        int m17618G = c2437b0.m17618G();
        long m17603e = c2437b0.m17603e() + m17618G;
        int i = m17618G / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long m17585w = c2437b0.m17585w();
            if (m17585w == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = m17585w;
            jArr2[i2] = c2437b0.m17585w();
            c2437b0.m17608Q(2);
            i2++;
        }
        c2437b0.m17608Q((int) (m17603e - c2437b0.m17603e()));
        return new C2053s.C2054a(jArr, jArr2);
    }

    /* renamed from: i */
    private static C2053s m18914i(AbstractC1928k abstractC1928k) {
        byte[] bArr = new byte[38];
        abstractC1928k.readFully(bArr, 0, 38);
        return new C2053s(bArr, 4);
    }

    /* renamed from: j */
    public static void m18913j(AbstractC1928k abstractC1928k) {
        C2437b0 c2437b0 = new C2437b0(4);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, 4);
        if (c2437b0.m17619F() == 1716281667) {
            return;
        }
        throw new C1852h1("Failed to read FLAC stream marker.");
    }

    /* renamed from: k */
    private static List<String> m18912k(AbstractC1928k abstractC1928k, int i) {
        C2437b0 c2437b0 = new C2437b0(i);
        abstractC1928k.readFully(c2437b0.m17604d(), 0, i);
        c2437b0.m17608Q(4);
        return Arrays.asList(C1872d0.m19529i(c2437b0, false, false).f8011b);
    }
}
