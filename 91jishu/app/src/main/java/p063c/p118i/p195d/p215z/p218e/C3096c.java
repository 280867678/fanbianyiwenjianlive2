package p063c.p118i.p195d.p215z.p218e;

import com.arialyy.aria.util.CommonUtil;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p195d.C2949s;
import p063c.p118i.p195d.EnumC2936f;
import p063c.p118i.p195d.p199u.C2957a;
import p063c.p118i.p195d.p199u.EnumC2960d;
import p063c.p118i.p195d.p199u.p201n.C2971a;
import p063c.p118i.p195d.p199u.p201n.C2974d;
import p063c.p118i.p195d.p215z.p216c.C3082j;
import p063c.p118i.p195d.p215z.p216c.EnumC3078f;
import p063c.p118i.p195d.p215z.p216c.EnumC3080h;

/* renamed from: c.i.d.z.e.c */
/* loaded from: classes.dex */
public final class C3096c {

    /* renamed from: a */
    private static final int[] f12839a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.z.e.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3097a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12840a;

        static {
            int[] iArr = new int[EnumC3080h.values().length];
            f12840a = iArr;
            try {
                iArr[EnumC3080h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12840a[EnumC3080h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12840a[EnumC3080h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12840a[EnumC3080h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    static void m15121a(String str, C2957a c2957a, String str2) {
        try {
            for (byte b : str.getBytes(str2)) {
                c2957a.m15695c(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new C2949s(e);
        }
    }

    /* renamed from: b */
    static void m15120b(CharSequence charSequence, C2957a c2957a) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int m15106p = m15106p(charSequence.charAt(i));
            if (m15106p == -1) {
                throw new C2949s();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int m15106p2 = m15106p(charSequence.charAt(i2));
                if (m15106p2 == -1) {
                    throw new C2949s();
                }
                c2957a.m15695c((m15106p * 45) + m15106p2, 11);
                i += 2;
            } else {
                c2957a.m15695c(m15106p, 6);
                i = i2;
            }
        }
    }

    /* renamed from: c */
    static void m15119c(String str, EnumC3080h enumC3080h, C2957a c2957a, String str2) {
        int i = C3097a.f12840a[enumC3080h.ordinal()];
        if (i == 1) {
            m15114h(str, c2957a);
        } else if (i == 2) {
            m15120b(str, c2957a);
        } else if (i == 3) {
            m15121a(str, c2957a, str2);
        } else if (i != 4) {
            throw new C2949s("Invalid mode: ".concat(String.valueOf(enumC3080h)));
        } else {
            m15117e(str, c2957a);
        }
    }

    /* renamed from: d */
    private static void m15118d(EnumC2960d enumC2960d, C2957a c2957a) {
        c2957a.m15695c(EnumC3080h.ECI.getBits(), 4);
        c2957a.m15695c(enumC2960d.getValue(), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[LOOP:0: B:4:0x0008->B:11:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void m15117e(String str, C2957a c2957a) {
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
                            throw new C2949s("Invalid byte sequence");
                        }
                        c2957a.m15695c(((i >> 8) * 192) + (i & 255), 13);
                    } else {
                        i4 = 49472;
                    }
                }
                i = i3 - i4;
                if (i != -1) {
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new C2949s(e);
        }
    }

    /* renamed from: f */
    static void m15116f(int i, C3082j c3082j, EnumC3080h enumC3080h, C2957a c2957a) {
        int characterCountBits = enumC3080h.getCharacterCountBits(c3082j);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            c2957a.m15695c(i, characterCountBits);
            return;
        }
        throw new C2949s(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: g */
    static void m15115g(EnumC3080h enumC3080h, C2957a c2957a) {
        c2957a.m15695c(enumC3080h.getBits(), 4);
    }

    /* renamed from: h */
    static void m15114h(CharSequence charSequence, C2957a c2957a) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                c2957a.m15695c((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    c2957a.m15695c((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    c2957a.m15695c(charAt, 4);
                }
            }
        }
    }

    /* renamed from: i */
    private static int m15113i(EnumC3080h enumC3080h, C2957a c2957a, C2957a c2957a2, C3082j c3082j) {
        return c2957a.m15687k() + enumC3080h.getCharacterCountBits(c3082j) + c2957a2.m15687k();
    }

    /* renamed from: j */
    private static int m15112j(C3095b c3095b) {
        return C3098d.m15099a(c3095b) + C3098d.m15097c(c3095b) + C3098d.m15096d(c3095b) + C3098d.m15095e(c3095b);
    }

    /* renamed from: k */
    private static int m15111k(C2957a c2957a, EnumC3078f enumC3078f, C3082j c3082j, C3095b c3095b) {
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            C3099e.m15091a(c2957a, enumC3078f, c3082j, i3, c3095b);
            int m15112j = m15112j(c3095b);
            if (m15112j < i) {
                i2 = i3;
                i = m15112j;
            }
        }
        return i2;
    }

    /* renamed from: l */
    private static EnumC3080h m15110l(String str, String str2) {
        if (!"Shift_JIS".equals(str2) || !m15103s(str)) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    z2 = true;
                } else if (m15106p(charAt) == -1) {
                    return EnumC3080h.BYTE;
                } else {
                    z = true;
                }
            }
            return z ? EnumC3080h.ALPHANUMERIC : z2 ? EnumC3080h.NUMERIC : EnumC3080h.BYTE;
        }
        return EnumC3080h.KANJI;
    }

    /* renamed from: m */
    private static C3082j m15109m(int i, EnumC3078f enumC3078f) {
        for (int i2 = 1; i2 <= 40; i2++) {
            C3082j m15178i = C3082j.m15178i(i2);
            if (m15100v(i, m15178i, enumC3078f)) {
                return m15178i;
            }
        }
        throw new C2949s("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3100f m15108n(String str, EnumC3078f enumC3078f, Map<EnumC2936f, ?> map) {
        C3082j m15102t;
        EnumC2960d characterSetECIByName;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EnumC2936f.CHARACTER_SET);
        String obj = z2 ? map.get(EnumC2936f.CHARACTER_SET).toString() : CommonUtil.SERVER_CHARSET;
        EnumC3080h m15110l = m15110l(str, obj);
        C2957a c2957a = new C2957a();
        EnumC3080h enumC3080h = EnumC3080h.BYTE;
        if (m15110l == enumC3080h && z2 && (characterSetECIByName = EnumC2960d.getCharacterSetECIByName(obj)) != null) {
            m15118d(characterSetECIByName, c2957a);
        }
        if (map == null || !map.containsKey(EnumC2936f.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EnumC2936f.GS1_FORMAT).toString()).booleanValue()) {
            m15115g(EnumC3080h.FNC1_FIRST_POSITION, c2957a);
        }
        m15115g(m15110l, c2957a);
        C2957a c2957a2 = new C2957a();
        m15119c(str, m15110l, c2957a2, obj);
        if (map != null) {
            EnumC2936f enumC2936f = EnumC2936f.QR_VERSION;
            if (map.containsKey(enumC2936f)) {
                m15102t = C3082j.m15178i(Integer.parseInt(map.get(enumC2936f).toString()));
                if (!m15100v(m15113i(m15110l, c2957a, c2957a2, m15102t), m15102t, enumC3078f)) {
                    throw new C2949s("Data too big for requested version");
                }
                C2957a c2957a3 = new C2957a();
                c2957a3.m15696b(c2957a);
                m15116f(m15110l != enumC3080h ? c2957a2.m15686m() : str.length(), m15102t, m15110l, c2957a3);
                c2957a3.m15696b(c2957a2);
                C3082j.C3084b m15181f = m15102t.m15181f(enumC3078f);
                int m15179h = m15102t.m15179h() - m15181f.m15171d();
                m15101u(m15179h, c2957a3);
                C2957a m15104r = m15104r(c2957a3, m15102t.m15179h(), m15179h, m15181f.m15172c());
                C3100f c3100f = new C3100f();
                c3100f.m15070c(enumC3078f);
                c3100f.m15067f(m15110l);
                c3100f.m15066g(m15102t);
                int m15182e = m15102t.m15182e();
                C3095b c3095b = new C3095b(m15182e, m15182e);
                int m15111k = m15111k(m15104r, enumC3078f, m15102t, c3095b);
                c3100f.m15069d(m15111k);
                C3099e.m15091a(m15104r, enumC3078f, m15102t, m15111k, c3095b);
                c3100f.m15068e(c3095b);
                return c3100f;
            }
        }
        m15102t = m15102t(enumC3078f, m15110l, c2957a, c2957a2);
        C2957a c2957a32 = new C2957a();
        c2957a32.m15696b(c2957a);
        m15116f(m15110l != enumC3080h ? c2957a2.m15686m() : str.length(), m15102t, m15110l, c2957a32);
        c2957a32.m15696b(c2957a2);
        C3082j.C3084b m15181f2 = m15102t.m15181f(enumC3078f);
        int m15179h2 = m15102t.m15179h() - m15181f2.m15171d();
        m15101u(m15179h2, c2957a32);
        C2957a m15104r2 = m15104r(c2957a32, m15102t.m15179h(), m15179h2, m15181f2.m15172c());
        C3100f c3100f2 = new C3100f();
        c3100f2.m15070c(enumC3078f);
        c3100f2.m15067f(m15110l);
        c3100f2.m15066g(m15102t);
        int m15182e2 = m15102t.m15182e();
        C3095b c3095b2 = new C3095b(m15182e2, m15182e2);
        int m15111k2 = m15111k(m15104r2, enumC3078f, m15102t, c3095b2);
        c3100f2.m15069d(m15111k2);
        C3099e.m15091a(m15104r2, enumC3078f, m15102t, m15111k2, c3095b2);
        c3100f2.m15068e(c3095b2);
        return c3100f2;
    }

    /* renamed from: o */
    static byte[] m15107o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new C2974d(C2971a.f12555e).m15591b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: p */
    static int m15106p(int i) {
        int[] iArr = f12839a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: q */
    static void m15105q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) {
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
                throw new C2949s("EC bytes mismatch");
            }
            if (i3 != i6 + i5) {
                throw new C2949s("RS blocks mismatch");
            }
            if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new C2949s("Total bytes mismatch");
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
        throw new C2949s("Block ID too large");
    }

    /* renamed from: r */
    static C2957a m15104r(C2957a c2957a, int i, int i2, int i3) {
        if (c2957a.m15686m() == i2) {
            ArrayList<C3094a> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m15105q(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                c2957a.m15680s(i4 << 3, bArr, 0, i8);
                byte[] m15107o = m15107o(bArr, iArr2[0]);
                arrayList.add(new C3094a(bArr, m15107o));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, m15107o.length);
                i4 += iArr[0];
            }
            if (i2 != i4) {
                throw new C2949s("Data bytes does not match offset");
            }
            C2957a c2957a2 = new C2957a();
            for (int i9 = 0; i9 < i5; i9++) {
                for (C3094a c3094a : arrayList) {
                    byte[] m15130a = c3094a.m15130a();
                    if (i9 < m15130a.length) {
                        c2957a2.m15695c(m15130a[i9], 8);
                    }
                }
            }
            for (int i10 = 0; i10 < i6; i10++) {
                for (C3094a c3094a2 : arrayList) {
                    byte[] m15129b = c3094a2.m15129b();
                    if (i10 < m15129b.length) {
                        c2957a2.m15695c(m15129b[i10], 8);
                    }
                }
            }
            if (i == c2957a2.m15686m()) {
                return c2957a2;
            }
            throw new C2949s("Interleaving error: " + i + " and " + c2957a2.m15686m() + " differ.");
        }
        throw new C2949s("Number of bits and data bytes does not match");
    }

    /* renamed from: s */
    private static boolean m15103s(String str) {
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
    private static C3082j m15102t(EnumC3078f enumC3078f, EnumC3080h enumC3080h, C2957a c2957a, C2957a c2957a2) {
        return m15109m(m15113i(enumC3080h, c2957a, c2957a2, m15109m(m15113i(enumC3080h, c2957a, c2957a2, C3082j.m15178i(1)), enumC3078f)), enumC3078f);
    }

    /* renamed from: u */
    static void m15101u(int i, C2957a c2957a) {
        int i2 = i << 3;
        if (c2957a.m15687k() > i2) {
            throw new C2949s("data bits cannot fit in the QR Code" + c2957a.m15687k() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && c2957a.m15687k() < i2; i3++) {
            c2957a.m15697a(false);
        }
        int m15687k = c2957a.m15687k() & 7;
        if (m15687k > 0) {
            while (m15687k < 8) {
                c2957a.m15697a(false);
                m15687k++;
            }
        }
        int m15686m = i - c2957a.m15686m();
        for (int i4 = 0; i4 < m15686m; i4++) {
            c2957a.m15695c((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (c2957a.m15687k() != i2) {
            throw new C2949s("Bits size does not equal capacity");
        }
    }

    /* renamed from: v */
    private static boolean m15100v(int i, C3082j c3082j, EnumC3078f enumC3078f) {
        return c3082j.m15179h() - c3082j.m15181f(enumC3078f).m15171d() >= (i + 7) / 8;
    }
}
