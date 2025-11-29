package p063c.p120j.p121a.p122a.p131i2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.C2077s;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p147k.C2152a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2174h;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: c.j.a.a.i2.q */
/* loaded from: classes.dex */
public final class C2074q {

    /* renamed from: c.j.a.a.i2.q$a */
    /* loaded from: classes.dex */
    public static final class C2075a {

        /* renamed from: a */
        public C2077s f9029a;

        public C2075a(C2077s c2077s) {
            this.f9029a = c2077s;
        }
    }

    /* renamed from: a */
    public static boolean m19929a(AbstractC1952k abstractC1952k) {
        C2461b0 c2461b0 = new C2461b0(4);
        abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 4);
        return c2461b0.m18626F() == 1716281667;
    }

    /* renamed from: b */
    public static int m19928b(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19899k();
        C2461b0 c2461b0 = new C2461b0(2);
        abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 2);
        int m18622J = c2461b0.m18622J();
        int i = m18622J >> 2;
        abstractC1952k.mo19899k();
        if (i == 16382) {
            return m18622J;
        }
        throw new C1876h1("First frame does not start with sync code.");
    }

    /* renamed from: c */
    public static C2134a m19927c(AbstractC1952k abstractC1952k, boolean z) {
        C2134a m19891a = new C2081v().m19891a(abstractC1952k, z ? null : C2174h.f9308a);
        if (m19891a == null || m19891a.m19645E() == 0) {
            return null;
        }
        return m19891a;
    }

    /* renamed from: d */
    public static C2134a m19926d(AbstractC1952k abstractC1952k, boolean z) {
        abstractC1952k.mo19899k();
        long mo19903f = abstractC1952k.mo19903f();
        C2134a m19927c = m19927c(abstractC1952k, z);
        abstractC1952k.mo19898l((int) (abstractC1952k.mo19903f() - mo19903f));
        return m19927c;
    }

    /* renamed from: e */
    public static boolean m19925e(AbstractC1952k abstractC1952k, C2075a c2075a) {
        C2077s m19916b;
        abstractC1952k.mo19899k();
        C2459a0 c2459a0 = new C2459a0(new byte[4]);
        abstractC1952k.mo19896o(c2459a0.f10425a, 0, 4);
        boolean m18644g = c2459a0.m18644g();
        int m18643h = c2459a0.m18643h(7);
        int m18643h2 = c2459a0.m18643h(24) + 4;
        if (m18643h == 0) {
            m19916b = m19921i(abstractC1952k);
        } else {
            C2077s c2077s = c2075a.f9029a;
            if (c2077s == null) {
                throw new IllegalArgumentException();
            }
            if (m18643h == 3) {
                m19916b = c2077s.m19915c(m19923g(abstractC1952k, m18643h2));
            } else if (m18643h == 4) {
                m19916b = c2077s.m19914d(m19919k(abstractC1952k, m18643h2));
            } else if (m18643h != 6) {
                abstractC1952k.mo19898l(m18643h2);
                return m18644g;
            } else {
                m19916b = c2077s.m19916b(Collections.singletonList(m19924f(abstractC1952k, m18643h2)));
            }
        }
        c2075a.f9029a = m19916b;
        return m18644g;
    }

    /* renamed from: f */
    private static C2152a m19924f(AbstractC1952k abstractC1952k, int i) {
        C2461b0 c2461b0 = new C2461b0(i);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, i);
        c2461b0.m18615Q(4);
        int m18601n = c2461b0.m18601n();
        String m18630B = c2461b0.m18630B(c2461b0.m18601n(), C2665c.f12014a);
        String m18631A = c2461b0.m18631A(c2461b0.m18601n());
        int m18601n2 = c2461b0.m18601n();
        int m18601n3 = c2461b0.m18601n();
        int m18601n4 = c2461b0.m18601n();
        int m18601n5 = c2461b0.m18601n();
        int m18601n6 = c2461b0.m18601n();
        byte[] bArr = new byte[m18601n6];
        c2461b0.m18605j(bArr, 0, m18601n6);
        return new C2152a(m18601n, m18630B, m18631A, m18601n2, m18601n3, m18601n4, m18601n5, bArr);
    }

    /* renamed from: g */
    private static C2077s.C2078a m19923g(AbstractC1952k abstractC1952k, int i) {
        C2461b0 c2461b0 = new C2461b0(i);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, i);
        return m19922h(c2461b0);
    }

    /* renamed from: h */
    public static C2077s.C2078a m19922h(C2461b0 c2461b0) {
        c2461b0.m18615Q(1);
        int m18625G = c2461b0.m18625G();
        long m18610e = c2461b0.m18610e() + m18625G;
        int i = m18625G / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long m18592w = c2461b0.m18592w();
            if (m18592w == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = m18592w;
            jArr2[i2] = c2461b0.m18592w();
            c2461b0.m18615Q(2);
            i2++;
        }
        c2461b0.m18615Q((int) (m18610e - c2461b0.m18610e()));
        return new C2077s.C2078a(jArr, jArr2);
    }

    /* renamed from: i */
    private static C2077s m19921i(AbstractC1952k abstractC1952k) {
        byte[] bArr = new byte[38];
        abstractC1952k.readFully(bArr, 0, 38);
        return new C2077s(bArr, 4);
    }

    /* renamed from: j */
    public static void m19920j(AbstractC1952k abstractC1952k) {
        C2461b0 c2461b0 = new C2461b0(4);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, 4);
        if (c2461b0.m18626F() == 1716281667) {
            return;
        }
        throw new C1876h1("Failed to read FLAC stream marker.");
    }

    /* renamed from: k */
    private static List<String> m19919k(AbstractC1952k abstractC1952k, int i) {
        C2461b0 c2461b0 = new C2461b0(i);
        abstractC1952k.readFully(c2461b0.m18611d(), 0, i);
        c2461b0.m18615Q(4);
        return Arrays.asList(C1896d0.m20536i(c2461b0, false, false).f8039b);
    }
}
