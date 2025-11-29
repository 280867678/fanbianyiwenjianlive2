package p063c.p118i.p119a.p120a.p129i2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.C2035s;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2132h;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: c.i.a.a.i2.q */
/* loaded from: classes.dex */
public final class C2032q {

    /* renamed from: c.i.a.a.i2.q$a */
    /* loaded from: classes.dex */
    public static final class C2033a {

        /* renamed from: a */
        public C2035s f8995a;

        public C2033a(C2035s c2035s) {
            this.f8995a = c2035s;
        }
    }

    /* renamed from: a */
    public static boolean m9814a(AbstractC1910k abstractC1910k) {
        C2419b0 c2419b0 = new C2419b0(4);
        abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 4);
        return c2419b0.mo8855F() == 1716281667;
    }

    /* renamed from: b */
    public static int m9815b(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7650k();
        C2419b0 c2419b0 = new C2419b0(2);
        abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 2);
        int mo8859J = c2419b0.mo8859J();
        int i = mo8859J >> 2;
        abstractC1910k.mo7650k();
        if (i == 16382) {
            return mo8859J;
        }
        throw new C1834h1("First frame does not start with sync code.");
    }

    /* renamed from: c */
    public static C2092a m9816c(AbstractC1910k abstractC1910k, boolean z) {
        C2092a mo7839a = new C2039v().mo7839a(abstractC1910k, z ? null : C2132h.f9274a);
        if (mo7839a == null || mo7839a.mo7970E() == 0) {
            return null;
        }
        return mo7839a;
    }

    /* renamed from: d */
    public static C2092a m9817d(AbstractC1910k abstractC1910k, boolean z) {
        abstractC1910k.mo7650k();
        long mo7645f = abstractC1910k.mo7645f();
        C2092a m9816c = m9816c(abstractC1910k, z);
        abstractC1910k.mo7651l((int) (abstractC1910k.mo7645f() - mo7645f));
        return m9816c;
    }

    /* renamed from: e */
    public static boolean m9818e(AbstractC1910k abstractC1910k, C2033a c2033a) {
        C2035s mo7828b;
        abstractC1910k.mo7650k();
        C2417a0 c2417a0 = new C2417a0(new byte[4]);
        abstractC1910k.mo7653o(c2417a0.f10391a, 0, 4);
        boolean mo8836g = c2417a0.mo8836g();
        int mo8837h = c2417a0.mo8837h(7);
        int mo8837h2 = c2417a0.mo8837h(24) + 4;
        if (mo8837h == 0) {
            mo7828b = m9822i(abstractC1910k);
        } else {
            C2035s c2035s = c2033a.f8995a;
            if (c2035s == null) {
                throw new IllegalArgumentException();
            }
            if (mo8837h == 3) {
                mo7828b = c2035s.mo7829c(m9820g(abstractC1910k, mo8837h2));
            } else if (mo8837h == 4) {
                mo7828b = c2035s.mo7830d(m9824k(abstractC1910k, mo8837h2));
            } else if (mo8837h != 6) {
                abstractC1910k.mo7651l(mo8837h2);
                return mo8836g;
            } else {
                mo7828b = c2035s.mo7828b(Collections.singletonList(m9819f(abstractC1910k, mo8837h2)));
            }
        }
        c2033a.f8995a = mo7828b;
        return mo8836g;
    }

    /* renamed from: f */
    private static C2110a m9819f(AbstractC1910k abstractC1910k, int i) {
        C2419b0 c2419b0 = new C2419b0(i);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, i);
        c2419b0.mo8866Q(4);
        int mo8880n = c2419b0.mo8880n();
        String mo8851B = c2419b0.mo8851B(c2419b0.mo8880n(), C2623c.f11980a);
        String mo8850A = c2419b0.mo8850A(c2419b0.mo8880n());
        int mo8880n2 = c2419b0.mo8880n();
        int mo8880n3 = c2419b0.mo8880n();
        int mo8880n4 = c2419b0.mo8880n();
        int mo8880n5 = c2419b0.mo8880n();
        int mo8880n6 = c2419b0.mo8880n();
        byte[] bArr = new byte[mo8880n6];
        c2419b0.mo8876j(bArr, 0, mo8880n6);
        return new C2110a(mo8880n, mo8851B, mo8850A, mo8880n2, mo8880n3, mo8880n4, mo8880n5, bArr);
    }

    /* renamed from: g */
    private static C2035s.C2036a m9820g(AbstractC1910k abstractC1910k, int i) {
        C2419b0 c2419b0 = new C2419b0(i);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, i);
        return m9821h(c2419b0);
    }

    /* renamed from: h */
    public static C2035s.C2036a m9821h(C2419b0 c2419b0) {
        c2419b0.mo8866Q(1);
        int mo8856G = c2419b0.mo8856G();
        long mo8871e = c2419b0.mo8871e() + mo8856G;
        int i = mo8856G / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long mo8889w = c2419b0.mo8889w();
            if (mo8889w == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = mo8889w;
            jArr2[i2] = c2419b0.mo8889w();
            c2419b0.mo8866Q(2);
            i2++;
        }
        c2419b0.mo8866Q((int) (mo8871e - c2419b0.mo8871e()));
        return new C2035s.C2036a(jArr, jArr2);
    }

    /* renamed from: i */
    private static C2035s m9822i(AbstractC1910k abstractC1910k) {
        byte[] bArr = new byte[38];
        abstractC1910k.readFully(bArr, 0, 38);
        return new C2035s(bArr, 4);
    }

    /* renamed from: j */
    public static void m9823j(AbstractC1910k abstractC1910k) {
        C2419b0 c2419b0 = new C2419b0(4);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, 4);
        if (c2419b0.mo8855F() == 1716281667) {
            return;
        }
        throw new C1834h1("Failed to read FLAC stream marker.");
    }

    /* renamed from: k */
    private static List<String> m9824k(AbstractC1910k abstractC1910k, int i) {
        C2419b0 c2419b0 = new C2419b0(i);
        abstractC1910k.readFully(c2419b0.mo8870d(), 0, i);
        c2419b0.mo8866Q(4);
        return Arrays.asList(C1854d0.m8902i(c2419b0, false, false).f8005b);
    }
}
