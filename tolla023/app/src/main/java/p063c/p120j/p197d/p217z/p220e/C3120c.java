package p063c.p120j.p197d.p217z.p220e;

import com.arialyy.aria.util.CommonUtil;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import p063c.p120j.p197d.C2973s;
import p063c.p120j.p197d.EnumC2960f;
import p063c.p120j.p197d.p201u.C2981a;
import p063c.p120j.p197d.p201u.EnumC2984d;
import p063c.p120j.p197d.p201u.p203n.C2995a;
import p063c.p120j.p197d.p201u.p203n.C2998d;
import p063c.p120j.p197d.p217z.p218c.C3106j;
import p063c.p120j.p197d.p217z.p218c.EnumC3102f;
import p063c.p120j.p197d.p217z.p218c.EnumC3104h;

/* renamed from: c.j.d.z.e.c */
/* loaded from: classes.dex */
public final class C3120c {

    /* renamed from: a */
    private static final int[] f12867a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.d.z.e.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3121a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12868a;

        static {
            int[] iArr = new int[EnumC3104h.values().length];
            f12868a = iArr;
            try {
                iArr[EnumC3104h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12868a[EnumC3104h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12868a[EnumC3104h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12868a[EnumC3104h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    static void m16128a(String str, C2981a c2981a, String str2) {
        try {
            for (byte b : str.getBytes(str2)) {
                c2981a.m16702c(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new C2973s(e);
        }
    }

    /* renamed from: b */
    static void m16127b(CharSequence charSequence, C2981a c2981a) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int m16113p = m16113p(charSequence.charAt(i));
            if (m16113p == -1) {
                throw new C2973s();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int m16113p2 = m16113p(charSequence.charAt(i2));
                if (m16113p2 == -1) {
                    throw new C2973s();
                }
                c2981a.m16702c((m16113p * 45) + m16113p2, 11);
                i += 2;
            } else {
                c2981a.m16702c(m16113p, 6);
                i = i2;
            }
        }
    }

    /* renamed from: c */
    static void m16126c(String str, EnumC3104h enumC3104h, C2981a c2981a, String str2) {
        int i = C3121a.f12868a[enumC3104h.ordinal()];
        if (i == 1) {
            m16121h(str, c2981a);
        } else if (i == 2) {
            m16127b(str, c2981a);
        } else if (i == 3) {
            m16128a(str, c2981a, str2);
        } else if (i != 4) {
            throw new C2973s("Invalid mode: ".concat(String.valueOf(enumC3104h)));
        } else {
            m16124e(str, c2981a);
        }
    }

    /* renamed from: d */
    private static void m16125d(EnumC2984d enumC2984d, C2981a c2981a) {
        c2981a.m16702c(EnumC3104h.ECI.getBits(), 4);
        c2981a.m16702c(enumC2984d.getValue(), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[LOOP:0: B:4:0x0008->B:11:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void m16124e(String str, C2981a c2981a) {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 < 33088 || i3 > 40956) {
                    if (i3 < 57408 || i3 > 60351) {
                        i = -1;
                        if (i != -1) {
                            throw new C2973s("Invalid byte sequence");
                        }
                        c2981a.m16702c(((i >> 8) * 192) + (i & 255), 13);
                    } else {
                        i4 = 49472;
                    }
                }
                i = i3 - i4;
                if (i != -1) {
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new C2973s(e);
        }
    }

    /* renamed from: f */
    static void m16123f(int i, C3106j c3106j, EnumC3104h enumC3104h, C2981a c2981a) {
        int characterCountBits = enumC3104h.getCharacterCountBits(c3106j);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            c2981a.m16702c(i, characterCountBits);
            return;
        }
        throw new C2973s(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: g */
    static void m16122g(EnumC3104h enumC3104h, C2981a c2981a) {
        c2981a.m16702c(enumC3104h.getBits(), 4);
    }

    /* renamed from: h */
    static void m16121h(CharSequence charSequence, C2981a c2981a) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                c2981a.m16702c((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    c2981a.m16702c((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    c2981a.m16702c(charAt, 4);
                }
            }
        }
    }

    /* renamed from: i */
    private static int m16120i(EnumC3104h enumC3104h, C2981a c2981a, C2981a c2981a2, C3106j c3106j) {
        return c2981a.m16694k() + enumC3104h.getCharacterCountBits(c3106j) + c2981a2.m16694k();
    }

    /* renamed from: j */
    private static int m16119j(C3119b c3119b) {
        return C3122d.m16106a(c3119b) + C3122d.m16104c(c3119b) + C3122d.m16103d(c3119b) + C3122d.m16102e(c3119b);
    }

    /* renamed from: k */
    private static int m16118k(C2981a c2981a, EnumC3102f enumC3102f, C3106j c3106j, C3119b c3119b) {
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            C3123e.m16098a(c2981a, enumC3102f, c3106j, i3, c3119b);
            int m16119j = m16119j(c3119b);
            if (m16119j < i) {
                i2 = i3;
                i = m16119j;
            }
        }
        return i2;
    }

    /* renamed from: l */
    private static EnumC3104h m16117l(String str, String str2) {
        if (!"Shift_JIS".equals(str2) || !m16110s(str)) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    z2 = true;
                } else if (m16113p(charAt) == -1) {
                    return EnumC3104h.BYTE;
                } else {
                    z = true;
                }
            }
            return z ? EnumC3104h.ALPHANUMERIC : z2 ? EnumC3104h.NUMERIC : EnumC3104h.BYTE;
        }
        return EnumC3104h.KANJI;
    }

    /* renamed from: m */
    private static C3106j m16116m(int i, EnumC3102f enumC3102f) {
        for (int i2 = 1; i2 <= 40; i2++) {
            C3106j m16185i = C3106j.m16185i(i2);
            if (m16107v(i, m16185i, enumC3102f)) {
                return m16185i;
            }
        }
        throw new C2973s("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3124f m16115n(String str, EnumC3102f enumC3102f, Map<EnumC2960f, ?> map) {
        C3106j m16109t;
        EnumC2984d characterSetECIByName;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EnumC2960f.CHARACTER_SET);
        String obj = z2 ? map.get(EnumC2960f.CHARACTER_SET).toString() : CommonUtil.SERVER_CHARSET;
        EnumC3104h m16117l = m16117l(str, obj);
        C2981a c2981a = new C2981a();
        EnumC3104h enumC3104h = EnumC3104h.BYTE;
        if (m16117l == enumC3104h && z2 && (characterSetECIByName = EnumC2984d.getCharacterSetECIByName(obj)) != null) {
            m16125d(characterSetECIByName, c2981a);
        }
        if (map == null || !map.containsKey(EnumC2960f.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EnumC2960f.GS1_FORMAT).toString()).booleanValue()) {
            m16122g(EnumC3104h.FNC1_FIRST_POSITION, c2981a);
        }
        m16122g(m16117l, c2981a);
        C2981a c2981a2 = new C2981a();
        m16126c(str, m16117l, c2981a2, obj);
        if (map != null) {
            EnumC2960f enumC2960f = EnumC2960f.QR_VERSION;
            if (map.containsKey(enumC2960f)) {
                m16109t = C3106j.m16185i(Integer.parseInt(map.get(enumC2960f).toString()));
                if (!m16107v(m16120i(m16117l, c2981a, c2981a2, m16109t), m16109t, enumC3102f)) {
                    throw new C2973s("Data too big for requested version");
                }
                C2981a c2981a3 = new C2981a();
                c2981a3.m16703b(c2981a);
                m16123f(m16117l != enumC3104h ? c2981a2.m16693l() : str.length(), m16109t, m16117l, c2981a3);
                c2981a3.m16703b(c2981a2);
                C3106j.C3108b m16188f = m16109t.m16188f(enumC3102f);
                int m16186h = m16109t.m16186h() - m16188f.m16178d();
                m16108u(m16186h, c2981a3);
                C2981a m16111r = m16111r(c2981a3, m16109t.m16186h(), m16186h, m16188f.m16179c());
                C3124f c3124f = new C3124f();
                c3124f.m16077c(enumC3102f);
                c3124f.m16074f(m16117l);
                c3124f.m16073g(m16109t);
                int m16189e = m16109t.m16189e();
                C3119b c3119b = new C3119b(m16189e, m16189e);
                int m16118k = m16118k(m16111r, enumC3102f, m16109t, c3119b);
                c3124f.m16076d(m16118k);
                C3123e.m16098a(m16111r, enumC3102f, m16109t, m16118k, c3119b);
                c3124f.m16075e(c3119b);
                return c3124f;
            }
        }
        m16109t = m16109t(enumC3102f, m16117l, c2981a, c2981a2);
        C2981a c2981a32 = new C2981a();
        c2981a32.m16703b(c2981a);
        m16123f(m16117l != enumC3104h ? c2981a2.m16693l() : str.length(), m16109t, m16117l, c2981a32);
        c2981a32.m16703b(c2981a2);
        C3106j.C3108b m16188f2 = m16109t.m16188f(enumC3102f);
        int m16186h2 = m16109t.m16186h() - m16188f2.m16178d();
        m16108u(m16186h2, c2981a32);
        C2981a m16111r2 = m16111r(c2981a32, m16109t.m16186h(), m16186h2, m16188f2.m16179c());
        C3124f c3124f2 = new C3124f();
        c3124f2.m16077c(enumC3102f);
        c3124f2.m16074f(m16117l);
        c3124f2.m16073g(m16109t);
        int m16189e2 = m16109t.m16189e();
        C3119b c3119b2 = new C3119b(m16189e2, m16189e2);
        int m16118k2 = m16118k(m16111r2, enumC3102f, m16109t, c3119b2);
        c3124f2.m16076d(m16118k2);
        C3123e.m16098a(m16111r2, enumC3102f, m16109t, m16118k2, c3119b2);
        c3124f2.m16075e(c3119b2);
        return c3124f2;
    }

    /* renamed from: o */
    static byte[] m16114o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new C2998d(C2995a.f12583e).m16598b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: p */
    static int m16113p(int i) {
        int[] iArr = f12867a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: q */
    static void m16112q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 != i12) {
                throw new C2973s("EC bytes mismatch");
            }
            if (i3 != i6 + i5) {
                throw new C2973s("RS blocks mismatch");
            }
            if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new C2973s("Total bytes mismatch");
            }
            if (i4 < i6) {
                iArr[0] = i9;
                iArr2[0] = i11;
                return;
            }
            iArr[0] = i10;
            iArr2[0] = i12;
            return;
        }
        throw new C2973s("Block ID too large");
    }

    /* renamed from: r */
    static C2981a m16111r(C2981a c2981a, int i, int i2, int i3) {
        if (c2981a.m16693l() == i2) {
            ArrayList<C3118a> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m16112q(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                c2981a.m16687s(i4 << 3, bArr, 0, i8);
                byte[] m16114o = m16114o(bArr, iArr2[0]);
                arrayList.add(new C3118a(bArr, m16114o));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, m16114o.length);
                i4 += iArr[0];
            }
            if (i2 != i4) {
                throw new C2973s("Data bytes does not match offset");
            }
            C2981a c2981a2 = new C2981a();
            for (int i9 = 0; i9 < i5; i9++) {
                for (C3118a c3118a : arrayList) {
                    byte[] m16137a = c3118a.m16137a();
                    if (i9 < m16137a.length) {
                        c2981a2.m16702c(m16137a[i9], 8);
                    }
                }
            }
            for (int i10 = 0; i10 < i6; i10++) {
                for (C3118a c3118a2 : arrayList) {
                    byte[] m16136b = c3118a2.m16136b();
                    if (i10 < m16136b.length) {
                        c2981a2.m16702c(m16136b[i10], 8);
                    }
                }
            }
            if (i == c2981a2.m16693l()) {
                return c2981a2;
            }
            throw new C2973s("Interleaving error: " + i + " and " + c2981a2.m16693l() + " differ.");
        }
        throw new C2973s("Number of bits and data bytes does not match");
    }

    /* renamed from: s */
    private static boolean m16110s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* renamed from: t */
    private static C3106j m16109t(EnumC3102f enumC3102f, EnumC3104h enumC3104h, C2981a c2981a, C2981a c2981a2) {
        return m16116m(m16120i(enumC3104h, c2981a, c2981a2, m16116m(m16120i(enumC3104h, c2981a, c2981a2, C3106j.m16185i(1)), enumC3102f)), enumC3102f);
    }

    /* renamed from: u */
    static void m16108u(int i, C2981a c2981a) {
        int i2 = i << 3;
        if (c2981a.m16694k() > i2) {
            throw new C2973s("data bits cannot fit in the QR Code" + c2981a.m16694k() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && c2981a.m16694k() < i2; i3++) {
            c2981a.m16704a(false);
        }
        int m16694k = c2981a.m16694k() & 7;
        if (m16694k > 0) {
            while (m16694k < 8) {
                c2981a.m16704a(false);
                m16694k++;
            }
        }
        int m16693l = i - c2981a.m16693l();
        for (int i4 = 0; i4 < m16693l; i4++) {
            c2981a.m16702c((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (c2981a.m16694k() != i2) {
            throw new C2973s("Bits size does not equal capacity");
        }
    }

    /* renamed from: v */
    private static boolean m16107v(int i, C3106j c3106j, EnumC3102f enumC3102f) {
        return c3106j.m16186h() - c3106j.m16188f(enumC3102f).m16178d() >= (i + 7) / 8;
    }
}
