package p063c.p120j.p121a.p122a.p131i2;

import com.p385uc.crashsdk.export.LogType;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.j.a.a.i2.p */
/* loaded from: classes.dex */
public final class C2072p {

    /* renamed from: c.j.a.a.i2.p$a */
    /* loaded from: classes.dex */
    public static final class C2073a {

        /* renamed from: a */
        public long f9028a;
    }

    /* renamed from: a */
    private static boolean m19939a(C2461b0 c2461b0, C2077s c2077s, int i) {
        int m19930j = m19930j(c2461b0, i);
        return m19930j != -1 && m19930j <= c2077s.f9033b;
    }

    /* renamed from: b */
    private static boolean m19938b(C2461b0 c2461b0, int i) {
        return c2461b0.m18628D() == C2500p0.m18370u(c2461b0.m18611d(), i, c2461b0.m18610e() - 1, 0);
    }

    /* renamed from: c */
    private static boolean m19937c(C2461b0 c2461b0, C2077s c2077s, boolean z, C2073a c2073a) {
        try {
            long m18621K = c2461b0.m18621K();
            if (!z) {
                m18621K *= c2077s.f9033b;
            }
            c2073a.f9028a = m18621K;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m19936d(C2461b0 c2461b0, C2077s c2077s, int i, C2073a c2073a) {
        int m18610e = c2461b0.m18610e();
        long m18626F = c2461b0.m18626F();
        long j = m18626F >>> 16;
        if (j != i) {
            return false;
        }
        return m19933g((int) (15 & (m18626F >> 4)), c2077s) && m19934f((int) ((m18626F >> 1) & 7), c2077s) && !(((m18626F & 1) > 1L ? 1 : ((m18626F & 1) == 1L ? 0 : -1)) == 0) && m19937c(c2461b0, c2077s, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, c2073a) && m19939a(c2461b0, c2077s, (int) ((m18626F >> 12) & 15)) && m19935e(c2461b0, c2077s, (int) ((m18626F >> 8) & 15)) && m19938b(c2461b0, m18610e);
    }

    /* renamed from: e */
    private static boolean m19935e(C2461b0 c2461b0, C2077s c2077s, int i) {
        int i2 = c2077s.f9036e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == c2077s.f9037f;
        } else if (i == 12) {
            return c2461b0.m18628D() * IjkMediaCodecInfo.RANK_MAX == i2;
        } else if (i > 14) {
            return false;
        } else {
            int m18622J = c2461b0.m18622J();
            if (i == 14) {
                m18622J *= 10;
            }
            return m18622J == i2;
        }
    }

    /* renamed from: f */
    private static boolean m19934f(int i, C2077s c2077s) {
        return i == 0 || i == c2077s.f9040i;
    }

    /* renamed from: g */
    private static boolean m19933g(int i, C2077s c2077s) {
        return i <= 7 ? i == c2077s.f9038g - 1 : i <= 10 && c2077s.f9038g == 2;
    }

    /* renamed from: h */
    public static boolean m19932h(AbstractC1952k abstractC1952k, C2077s c2077s, int i, C2073a c2073a) {
        long mo19903f = abstractC1952k.mo19903f();
        byte[] bArr = new byte[2];
        abstractC1952k.mo19896o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            abstractC1952k.mo19899k();
            abstractC1952k.mo19902g((int) (mo19903f - abstractC1952k.getPosition()));
            return false;
        }
        C2461b0 c2461b0 = new C2461b0(16);
        System.arraycopy(bArr, 0, c2461b0.m18611d(), 0, 2);
        c2461b0.m18617O(C2005m.m20147a(abstractC1952k, c2461b0.m18611d(), 2, 14));
        abstractC1952k.mo19899k();
        abstractC1952k.mo19902g((int) (mo19903f - abstractC1952k.getPosition()));
        return m19936d(c2461b0, c2077s, i, c2073a);
    }

    /* renamed from: i */
    public static long m19931i(AbstractC1952k abstractC1952k, C2077s c2077s) {
        abstractC1952k.mo19899k();
        boolean z = true;
        abstractC1952k.mo19902g(1);
        byte[] bArr = new byte[1];
        abstractC1952k.mo19896o(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        abstractC1952k.mo19902g(2);
        int i = z ? 7 : 6;
        C2461b0 c2461b0 = new C2461b0(i);
        c2461b0.m18617O(C2005m.m20147a(abstractC1952k, c2461b0.m18611d(), 0, i));
        abstractC1952k.mo19899k();
        C2073a c2073a = new C2073a();
        if (m19937c(c2461b0, c2077s, z, c2073a)) {
            return c2073a.f9028a;
        }
        throw new C1876h1();
    }

    /* renamed from: j */
    public static int m19930j(C2461b0 c2461b0, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return c2461b0.m18628D() + 1;
            case 7:
                return c2461b0.m18622J() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return LogType.UNEXP << (i - 8);
            default:
                return -1;
        }
    }
}
