package p063c.p118i.p119a.p120a.p129i2;

import com.p380uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.i2.p */
/* loaded from: classes.dex */
public final class C2048p {

    /* renamed from: c.i.a.a.i2.p$a */
    /* loaded from: classes.dex */
    public static final class C2049a {

        /* renamed from: a */
        public long f9000a;
    }

    /* renamed from: a */
    private static boolean m18932a(C2437b0 c2437b0, C2053s c2053s, int i) {
        int m18923j = m18923j(c2437b0, i);
        return m18923j != -1 && m18923j <= c2053s.f9005b;
    }

    /* renamed from: b */
    private static boolean m18931b(C2437b0 c2437b0, int i) {
        return c2437b0.m17621D() == C2476p0.m17363u(c2437b0.m17604d(), i, c2437b0.m17603e() - 1, 0);
    }

    /* renamed from: c */
    private static boolean m18930c(C2437b0 c2437b0, C2053s c2053s, boolean z, C2049a c2049a) {
        try {
            long m17614K = c2437b0.m17614K();
            if (!z) {
                m17614K *= c2053s.f9005b;
            }
            c2049a.f9000a = m17614K;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m18929d(C2437b0 c2437b0, C2053s c2053s, int i, C2049a c2049a) {
        int m17603e = c2437b0.m17603e();
        long m17619F = c2437b0.m17619F();
        long j = m17619F >>> 16;
        if (j != i) {
            return false;
        }
        return m18926g((int) (15 & (m17619F >> 4)), c2053s) && m18927f((int) ((m17619F >> 1) & 7), c2053s) && !(((m17619F & 1) > 1L ? 1 : ((m17619F & 1) == 1L ? 0 : -1)) == 0) && m18930c(c2437b0, c2053s, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, c2049a) && m18932a(c2437b0, c2053s, (int) ((m17619F >> 12) & 15)) && m18928e(c2437b0, c2053s, (int) ((m17619F >> 8) & 15)) && m18931b(c2437b0, m17603e);
    }

    /* renamed from: e */
    private static boolean m18928e(C2437b0 c2437b0, C2053s c2053s, int i) {
        int i2 = c2053s.f9008e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == c2053s.f9009f;
        } else if (i == 12) {
            return c2437b0.m17621D() * IjkMediaCodecInfo.RANK_MAX == i2;
        } else if (i > 14) {
            return false;
        } else {
            int m17615J = c2437b0.m17615J();
            if (i == 14) {
                m17615J *= 10;
            }
            return m17615J == i2;
        }
    }

    /* renamed from: f */
    private static boolean m18927f(int i, C2053s c2053s) {
        return i == 0 || i == c2053s.f9012i;
    }

    /* renamed from: g */
    private static boolean m18926g(int i, C2053s c2053s) {
        return i <= 7 ? i == c2053s.f9010g - 1 : i <= 10 && c2053s.f9010g == 2;
    }

    /* renamed from: h */
    public static boolean m18925h(AbstractC1928k abstractC1928k, C2053s c2053s, int i, C2049a c2049a) {
        long mo18896f = abstractC1928k.mo18896f();
        byte[] bArr = new byte[2];
        abstractC1928k.mo18889o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            abstractC1928k.mo18892k();
            abstractC1928k.mo18895g((int) (mo18896f - abstractC1928k.getPosition()));
            return false;
        }
        C2437b0 c2437b0 = new C2437b0(16);
        System.arraycopy(bArr, 0, c2437b0.m17604d(), 0, 2);
        c2437b0.m17610O(C1981m.m19140a(abstractC1928k, c2437b0.m17604d(), 2, 14));
        abstractC1928k.mo18892k();
        abstractC1928k.mo18895g((int) (mo18896f - abstractC1928k.getPosition()));
        return m18929d(c2437b0, c2053s, i, c2049a);
    }

    /* renamed from: i */
    public static long m18924i(AbstractC1928k abstractC1928k, C2053s c2053s) {
        abstractC1928k.mo18892k();
        boolean z = true;
        abstractC1928k.mo18895g(1);
        byte[] bArr = new byte[1];
        abstractC1928k.mo18889o(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        abstractC1928k.mo18895g(2);
        int i = z ? 7 : 6;
        C2437b0 c2437b0 = new C2437b0(i);
        c2437b0.m17610O(C1981m.m19140a(abstractC1928k, c2437b0.m17604d(), 0, i));
        abstractC1928k.mo18892k();
        C2049a c2049a = new C2049a();
        if (m18930c(c2437b0, c2053s, z, c2049a)) {
            return c2049a.f9000a;
        }
        throw new C1852h1();
    }

    /* renamed from: j */
    public static int m18923j(C2437b0 c2437b0, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return c2437b0.m17621D() + 1;
            case 7:
                return c2437b0.m17615J() + 1;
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
