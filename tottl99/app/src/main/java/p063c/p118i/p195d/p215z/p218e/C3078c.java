package p063c.p118i.p195d.p215z.p218e;

import com.arialyy.aria.util.CommonUtil;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p195d.C2931s;
import p063c.p118i.p195d.EnumC2918f;
import p063c.p118i.p195d.p199u.C2939a;
import p063c.p118i.p195d.p199u.EnumC2942d;
import p063c.p118i.p195d.p199u.p201n.C2953a;
import p063c.p118i.p195d.p199u.p201n.C2956d;
import p063c.p118i.p195d.p215z.p216c.C3064j;
import p063c.p118i.p195d.p215z.p216c.EnumC3060f;
import p063c.p118i.p195d.p215z.p216c.EnumC3062h;

/* renamed from: c.i.d.z.e.c */
/* loaded from: classes.dex */
public final class C3078c {

    /* renamed from: a */
    private static final int[] f12833a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.z.e.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3079a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12834a;

        static {
            int[] iArr = new int[EnumC3062h.values().length];
            f12834a = iArr;
            try {
                iArr[EnumC3062h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12834a[EnumC3062h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12834a[EnumC3062h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12834a[EnumC3062h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    static void m14638a(String str, C2939a c2939a, String str2) {
        try {
            for (byte b : str.getBytes(str2)) {
                c2939a.mo10167c(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new C2931s(e);
        }
    }

    /* renamed from: b */
    static void m14639b(CharSequence charSequence, C2939a c2939a) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int m14653p = m14653p(charSequence.charAt(i));
            if (m14653p == -1) {
                throw new C2931s();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int m14653p2 = m14653p(charSequence.charAt(i2));
                if (m14653p2 == -1) {
                    throw new C2931s();
                }
                c2939a.mo10167c((m14653p * 45) + m14653p2, 11);
                i += 2;
            } else {
                c2939a.mo10167c(m14653p, 6);
                i = i2;
            }
        }
    }

    /* renamed from: c */
    static void m14640c(String str, EnumC3062h enumC3062h, C2939a c2939a, String str2) {
        int i = C3079a.f12834a[enumC3062h.ordinal()];
        if (i == 1) {
            m14645h(str, c2939a);
        } else if (i == 2) {
            m14639b(str, c2939a);
        } else if (i == 3) {
            m14638a(str, c2939a, str2);
        } else if (i != 4) {
            throw new C2931s("Invalid mode: ".concat(String.valueOf(enumC3062h)));
        } else {
            m14642e(str, c2939a);
        }
    }

    /* renamed from: d */
    private static void m14641d(EnumC2942d enumC2942d, C2939a c2939a) {
        c2939a.mo10167c(EnumC3062h.ECI.getBits(), 4);
        c2939a.mo10167c(enumC2942d.getValue(), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[LOOP:0: B:4:0x0008->B:11:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void m14642e(String str, C2939a c2939a) {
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
                            throw new C2931s("Invalid byte sequence");
                        }
                        c2939a.mo10167c(((i >> 8) * 192) + (i & 255), 13);
                    } else {
                        i4 = 49472;
                    }
                }
                i = i3 - i4;
                if (i != -1) {
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new C2931s(e);
        }
    }

    /* renamed from: f */
    static void m14643f(int i, C3064j c3064j, EnumC3062h enumC3062h, C2939a c2939a) {
        int characterCountBits = enumC3062h.getCharacterCountBits(c3064j);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            c2939a.mo10167c(i, characterCountBits);
            return;
        }
        throw new C2931s(i + " is bigger than " + (i2 - 1));
    }

    /* renamed from: g */
    static void m14644g(EnumC3062h enumC3062h, C2939a c2939a) {
        c2939a.mo10167c(enumC3062h.getBits(), 4);
    }

    /* renamed from: h */
    static void m14645h(CharSequence charSequence, C2939a c2939a) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                c2939a.mo10167c((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    c2939a.mo10167c((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    c2939a.mo10167c(charAt, 4);
                }
            }
        }
    }

    /* renamed from: i */
    private static int m14646i(EnumC3062h enumC3062h, C2939a c2939a, C2939a c2939a2, C3064j c3064j) {
        return c2939a.mo10177k() + enumC3062h.getCharacterCountBits(c3064j) + c2939a2.mo10177k();
    }

    /* renamed from: j */
    private static int m14647j(C3077b c3077b) {
        return C3080d.m14660a(c3077b) + C3080d.m14662c(c3077b) + C3080d.m14663d(c3077b) + C3080d.m14664e(c3077b);
    }

    /* renamed from: k */
    private static int m14648k(C2939a c2939a, EnumC3060f enumC3060f, C3064j c3064j, C3077b c3077b) {
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            C3081e.m14668a(c2939a, enumC3060f, c3064j, i3, c3077b);
            int m14647j = m14647j(c3077b);
            if (m14647j < i) {
                i2 = i3;
                i = m14647j;
            }
        }
        return i2;
    }

    /* renamed from: l */
    private static EnumC3062h m14649l(String str, String str2) {
        if (!"Shift_JIS".equals(str2) || !m14656s(str)) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt >= '0' && charAt <= '9') {
                    z2 = true;
                } else if (m14653p(charAt) == -1) {
                    return EnumC3062h.BYTE;
                } else {
                    z = true;
                }
            }
            return z ? EnumC3062h.ALPHANUMERIC : z2 ? EnumC3062h.NUMERIC : EnumC3062h.BYTE;
        }
        return EnumC3062h.KANJI;
    }

    /* renamed from: m */
    private static C3064j m14650m(int i, EnumC3060f enumC3060f) {
        for (int i2 = 1; i2 <= 40; i2++) {
            C3064j m14576i = C3064j.m14576i(i2);
            if (m14659v(i, m14576i, enumC3060f)) {
                return m14576i;
            }
        }
        throw new C2931s("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3082f m14651n(String str, EnumC3060f enumC3060f, Map<EnumC2918f, ?> map) {
        C3064j m14657t;
        EnumC2942d characterSetECIByName;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(EnumC2918f.CHARACTER_SET);
        String obj = z2 ? map.get(EnumC2918f.CHARACTER_SET).toString() : CommonUtil.SERVER_CHARSET;
        EnumC3062h m14649l = m14649l(str, obj);
        C2939a c2939a = new C2939a();
        EnumC3062h enumC3062h = EnumC3062h.BYTE;
        if (m14649l == enumC3062h && z2 && (characterSetECIByName = EnumC2942d.getCharacterSetECIByName(obj)) != null) {
            m14641d(characterSetECIByName, c2939a);
        }
        if (map == null || !map.containsKey(EnumC2918f.GS1_FORMAT)) {
            z = false;
        }
        if (z && Boolean.valueOf(map.get(EnumC2918f.GS1_FORMAT).toString()).booleanValue()) {
            m14644g(EnumC3062h.FNC1_FIRST_POSITION, c2939a);
        }
        m14644g(m14649l, c2939a);
        C2939a c2939a2 = new C2939a();
        m14640c(str, m14649l, c2939a2, obj);
        if (map != null) {
            EnumC2918f enumC2918f = EnumC2918f.QR_VERSION;
            if (map.containsKey(enumC2918f)) {
                m14657t = C3064j.m14576i(Integer.parseInt(map.get(enumC2918f).toString()));
                if (!m14659v(m14646i(m14649l, c2939a, c2939a2, m14657t), m14657t, enumC3060f)) {
                    throw new C2931s("Data too big for requested version");
                }
                C2939a c2939a3 = new C2939a();
                c2939a3.mo10166b(c2939a);
                m14643f(m14649l != enumC3062h ? c2939a2.mo10178m() : str.length(), m14657t, m14649l, c2939a3);
                c2939a3.mo10166b(c2939a2);
                C3064j.C3066b mo10461f = m14657t.mo10461f(enumC3060f);
                int mo10462h = m14657t.mo10462h() - mo10461f.mo10470d();
                m14658u(mo10462h, c2939a3);
                C2939a m14655r = m14655r(c2939a3, m14657t.mo10462h(), mo10462h, mo10461f.mo10469c());
                C3082f c3082f = new C3082f();
                c3082f.mo10504c(enumC3060f);
                c3082f.mo10507f(m14649l);
                c3082f.mo10508g(m14657t);
                int mo10460e = m14657t.mo10460e();
                C3077b c3077b = new C3077b(mo10460e, mo10460e);
                int m14648k = m14648k(m14655r, enumC3060f, m14657t, c3077b);
                c3082f.mo10505d(m14648k);
                C3081e.m14668a(m14655r, enumC3060f, m14657t, m14648k, c3077b);
                c3082f.mo10506e(c3077b);
                return c3082f;
            }
        }
        m14657t = m14657t(enumC3060f, m14649l, c2939a, c2939a2);
        C2939a c2939a32 = new C2939a();
        c2939a32.mo10166b(c2939a);
        m14643f(m14649l != enumC3062h ? c2939a2.mo10178m() : str.length(), m14657t, m14649l, c2939a32);
        c2939a32.mo10166b(c2939a2);
        C3064j.C3066b mo10461f2 = m14657t.mo10461f(enumC3060f);
        int mo10462h2 = m14657t.mo10462h() - mo10461f2.mo10470d();
        m14658u(mo10462h2, c2939a32);
        C2939a m14655r2 = m14655r(c2939a32, m14657t.mo10462h(), mo10462h2, mo10461f2.mo10469c());
        C3082f c3082f2 = new C3082f();
        c3082f2.mo10504c(enumC3060f);
        c3082f2.mo10507f(m14649l);
        c3082f2.mo10508g(m14657t);
        int mo10460e2 = m14657t.mo10460e();
        C3077b c3077b2 = new C3077b(mo10460e2, mo10460e2);
        int m14648k2 = m14648k(m14655r2, enumC3060f, m14657t, c3077b2);
        c3082f2.mo10505d(m14648k2);
        C3081e.m14668a(m14655r2, enumC3060f, m14657t, m14648k2, c3077b2);
        c3082f2.mo10506e(c3077b2);
        return c3082f2;
    }

    /* renamed from: o */
    static byte[] m14652o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new C2956d(C2953a.f12549e).mo10252b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* renamed from: p */
    static int m14653p(int i) {
        int[] iArr = f12833a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    /* renamed from: q */
    static void m14654q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) {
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
                throw new C2931s("EC bytes mismatch");
            }
            if (i3 != i6 + i5) {
                throw new C2931s("RS blocks mismatch");
            }
            if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new C2931s("Total bytes mismatch");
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
        throw new C2931s("Block ID too large");
    }

    /* renamed from: r */
    static C2939a m14655r(C2939a c2939a, int i, int i2, int i3) {
        if (c2939a.mo10178m() == i2) {
            ArrayList<C3076a> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                m14654q(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                c2939a.mo10183s(i4 << 3, bArr, 0, i8);
                byte[] m14652o = m14652o(bArr, iArr2[0]);
                arrayList.add(new C3076a(bArr, m14652o));
                i5 = Math.max(i5, i8);
                i6 = Math.max(i6, m14652o.length);
                i4 += iArr[0];
            }
            if (i2 != i4) {
                throw new C2931s("Data bytes does not match offset");
            }
            C2939a c2939a2 = new C2939a();
            for (int i9 = 0; i9 < i5; i9++) {
                for (C3076a c3076a : arrayList) {
                    byte[] mo10493a = c3076a.mo10493a();
                    if (i9 < mo10493a.length) {
                        c2939a2.mo10167c(mo10493a[i9], 8);
                    }
                }
            }
            for (int i10 = 0; i10 < i6; i10++) {
                for (C3076a c3076a2 : arrayList) {
                    byte[] mo10494b = c3076a2.mo10494b();
                    if (i10 < mo10494b.length) {
                        c2939a2.mo10167c(mo10494b[i10], 8);
                    }
                }
            }
            if (i == c2939a2.mo10178m()) {
                return c2939a2;
            }
            throw new C2931s("Interleaving error: " + i + " and " + c2939a2.mo10178m() + " differ.");
        }
        throw new C2931s("Number of bits and data bytes does not match");
    }

    /* renamed from: s */
    private static boolean m14656s(String str) {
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
    private static C3064j m14657t(EnumC3060f enumC3060f, EnumC3062h enumC3062h, C2939a c2939a, C2939a c2939a2) {
        return m14650m(m14646i(enumC3062h, c2939a, c2939a2, m14650m(m14646i(enumC3062h, c2939a, c2939a2, C3064j.m14576i(1)), enumC3060f)), enumC3060f);
    }

    /* renamed from: u */
    static void m14658u(int i, C2939a c2939a) {
        int i2 = i << 3;
        if (c2939a.mo10177k() > i2) {
            throw new C2931s("data bits cannot fit in the QR Code" + c2939a.mo10177k() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && c2939a.mo10177k() < i2; i3++) {
            c2939a.mo10165a(false);
        }
        int mo10177k = c2939a.mo10177k() & 7;
        if (mo10177k > 0) {
            while (mo10177k < 8) {
                c2939a.mo10165a(false);
                mo10177k++;
            }
        }
        int mo10178m = i - c2939a.mo10178m();
        for (int i4 = 0; i4 < mo10178m; i4++) {
            c2939a.mo10167c((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (c2939a.mo10177k() != i2) {
            throw new C2931s("Bits size does not equal capacity");
        }
    }

    /* renamed from: v */
    private static boolean m14659v(int i, C3064j c3064j, EnumC3060f enumC3060f) {
        return c3064j.mo10462h() - c3064j.mo10461f(enumC3060f).mo10470d() >= (i + 7) / 8;
    }
}
