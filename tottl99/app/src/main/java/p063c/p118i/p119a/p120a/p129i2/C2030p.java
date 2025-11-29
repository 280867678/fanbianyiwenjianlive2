package p063c.p118i.p119a.p120a.p129i2;

import com.p381uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.i2.p */
/* loaded from: classes.dex */
public final class C2030p {

    /* renamed from: c.i.a.a.i2.p$a */
    /* loaded from: classes.dex */
    public static final class C2031a {

        /* renamed from: a */
        public long f8994a;
    }

    /* renamed from: a */
    private static boolean m9804a(C2419b0 c2419b0, C2035s c2035s, int i) {
        int m9813j = m9813j(c2419b0, i);
        return m9813j != -1 && m9813j <= c2035s.f8999b;
    }

    /* renamed from: b */
    private static boolean m9805b(C2419b0 c2419b0, int i) {
        return c2419b0.mo8853D() == C2458p0.m11986u(c2419b0.mo8870d(), i, c2419b0.mo8871e() - 1, 0);
    }

    /* renamed from: c */
    private static boolean m9806c(C2419b0 c2419b0, C2035s c2035s, boolean z, C2031a c2031a) {
        try {
            long mo8860K = c2419b0.mo8860K();
            if (!z) {
                mo8860K *= c2035s.f8999b;
            }
            c2031a.f8994a = mo8860K;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m9807d(C2419b0 c2419b0, C2035s c2035s, int i, C2031a c2031a) {
        int mo8871e = c2419b0.mo8871e();
        long mo8855F = c2419b0.mo8855F();
        long j = mo8855F >>> 16;
        if (j != i) {
            return false;
        }
        return m9810g((int) (15 & (mo8855F >> 4)), c2035s) && m9809f((int) ((mo8855F >> 1) & 7), c2035s) && !(((mo8855F & 1) > 1L ? 1 : ((mo8855F & 1) == 1L ? 0 : -1)) == 0) && m9806c(c2419b0, c2035s, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, c2031a) && m9804a(c2419b0, c2035s, (int) ((mo8855F >> 12) & 15)) && m9808e(c2419b0, c2035s, (int) ((mo8855F >> 8) & 15)) && m9805b(c2419b0, mo8871e);
    }

    /* renamed from: e */
    private static boolean m9808e(C2419b0 c2419b0, C2035s c2035s, int i) {
        int i2 = c2035s.f9002e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == c2035s.f9003f;
        } else if (i == 12) {
            return c2419b0.mo8853D() * IjkMediaCodecInfo.RANK_MAX == i2;
        } else if (i > 14) {
            return false;
        } else {
            int mo8859J = c2419b0.mo8859J();
            if (i == 14) {
                mo8859J *= 10;
            }
            return mo8859J == i2;
        }
    }

    /* renamed from: f */
    private static boolean m9809f(int i, C2035s c2035s) {
        return i == 0 || i == c2035s.f9006i;
    }

    /* renamed from: g */
    private static boolean m9810g(int i, C2035s c2035s) {
        return i <= 7 ? i == c2035s.f9004g - 1 : i <= 10 && c2035s.f9004g == 2;
    }

    /* renamed from: h */
    public static boolean m9811h(AbstractC1910k abstractC1910k, C2035s c2035s, int i, C2031a c2031a) {
        long mo7645f = abstractC1910k.mo7645f();
        byte[] bArr = new byte[2];
        abstractC1910k.mo7653o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            abstractC1910k.mo7650k();
            abstractC1910k.mo7646g((int) (mo7645f - abstractC1910k.getPosition()));
            return false;
        }
        C2419b0 c2419b0 = new C2419b0(16);
        System.arraycopy(bArr, 0, c2419b0.mo8870d(), 0, 2);
        c2419b0.mo8864O(C1963m.m9471a(abstractC1910k, c2419b0.mo8870d(), 2, 14));
        abstractC1910k.mo7650k();
        abstractC1910k.mo7646g((int) (mo7645f - abstractC1910k.getPosition()));
        return m9807d(c2419b0, c2035s, i, c2031a);
    }

    /* renamed from: i */
    public static long m9812i(AbstractC1910k abstractC1910k, C2035s c2035s) {
        abstractC1910k.mo7650k();
        boolean z = true;
        abstractC1910k.mo7646g(1);
        byte[] bArr = new byte[1];
        abstractC1910k.mo7653o(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        abstractC1910k.mo7646g(2);
        int i = z ? 7 : 6;
        C2419b0 c2419b0 = new C2419b0(i);
        c2419b0.mo8864O(C1963m.m9471a(abstractC1910k, c2419b0.mo8870d(), 0, i));
        abstractC1910k.mo7650k();
        C2031a c2031a = new C2031a();
        if (m9806c(c2419b0, c2035s, z, c2031a)) {
            return c2031a.f8994a;
        }
        throw new C1834h1();
    }

    /* renamed from: j */
    public static int m9813j(C2419b0 c2419b0, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return c2419b0.mo8853D() + 1;
            case 7:
                return c2419b0.mo8859J() + 1;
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
