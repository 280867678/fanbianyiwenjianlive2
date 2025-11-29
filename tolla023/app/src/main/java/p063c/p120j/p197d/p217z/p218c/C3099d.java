package p063c.p120j.p197d.p217z.p218c;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2983c;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.C2992l;
import p063c.p120j.p197d.p201u.EnumC2984d;

/* renamed from: c.j.d.z.c.d */
/* loaded from: classes.dex */
final class C3099d {

    /* renamed from: a */
    private static final char[] f12817a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: c.j.d.z.c.d$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3100a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12818a;

        static {
            int[] iArr = new int[EnumC3104h.values().length];
            f12818a = iArr;
            try {
                iArr[EnumC3104h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12818a[EnumC3104h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12818a[EnumC3104h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12818a[EnumC3104h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12818a[EnumC3104h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12818a[EnumC3104h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12818a[EnumC3104h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12818a[EnumC3104h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12818a[EnumC3104h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12818a[EnumC3104h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2985e m16210a(byte[] bArr, C3106j c3106j, EnumC3102f enumC3102f, Map<EnumC2959e, ?> map) {
        EnumC3104h enumC3104h;
        C2983c c2983c = new C2983c(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i = 1;
        ArrayList arrayList = new ArrayList(1);
        EnumC2984d enumC2984d = null;
        boolean z = false;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            try {
                EnumC3104h forBits = c2983c.m16670a() < 4 ? EnumC3104h.TERMINATOR : EnumC3104h.forBits(c2983c.m16667d(4));
                int[] iArr = C3100a.f12818a;
                switch (iArr[forBits.ordinal()]) {
                    case 5:
                        enumC3104h = forBits;
                        break;
                    case 6:
                    case 7:
                        enumC3104h = forBits;
                        z = true;
                        break;
                    case 8:
                        if (c2983c.m16670a() < 16) {
                            throw C2961g.m16765a();
                        }
                        int m16667d = c2983c.m16667d(8);
                        i3 = c2983c.m16667d(8);
                        i2 = m16667d;
                        enumC3104h = forBits;
                        break;
                    case 9:
                        enumC2984d = EnumC2984d.getCharacterSetECIByValue(m16204g(c2983c));
                        if (enumC2984d == null) {
                            throw C2961g.m16765a();
                        }
                        enumC3104h = forBits;
                        break;
                    case 10:
                        int m16667d2 = c2983c.m16667d(4);
                        int m16667d3 = c2983c.m16667d(forBits.getCharacterCountBits(c3106j));
                        if (m16667d2 == i) {
                            m16207d(c2983c, sb, m16667d3);
                        }
                        enumC3104h = forBits;
                        break;
                    default:
                        int m16667d4 = c2983c.m16667d(forBits.getCharacterCountBits(c3106j));
                        int i4 = iArr[forBits.ordinal()];
                        if (i4 == i) {
                            enumC3104h = forBits;
                            m16205f(c2983c, sb, m16667d4);
                            break;
                        } else if (i4 == 2) {
                            enumC3104h = forBits;
                            m16209b(c2983c, sb, m16667d4, z);
                            break;
                        } else if (i4 == 3) {
                            enumC3104h = forBits;
                            m16208c(c2983c, sb, m16667d4, enumC2984d, arrayList, map);
                            break;
                        } else if (i4 != 4) {
                            throw C2961g.m16765a();
                        } else {
                            m16206e(c2983c, sb, m16667d4);
                            enumC3104h = forBits;
                            break;
                        }
                }
                if (enumC3104h == EnumC3104h.TERMINATOR) {
                    return new C2985e(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, enumC3102f == null ? null : enumC3102f.toString(), i2, i3);
                }
                i = 1;
            } catch (IllegalArgumentException unused) {
                throw C2961g.m16765a();
            }
        }
    }

    /* renamed from: b */
    private static void m16209b(C2983c c2983c, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (c2983c.m16670a() < 11) {
                throw C2961g.m16765a();
            }
            int m16667d = c2983c.m16667d(11);
            sb.append(m16203h(m16667d / 45));
            sb.append(m16203h(m16667d % 45));
            i -= 2;
        }
        if (i == 1) {
            if (c2983c.m16670a() < 6) {
                throw C2961g.m16765a();
            }
            sb.append(m16203h(c2983c.m16667d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* renamed from: c */
    private static void m16208c(C2983c c2983c, StringBuilder sb, int i, EnumC2984d enumC2984d, Collection<byte[]> collection, Map<EnumC2959e, ?> map) {
        if ((i << 3) <= c2983c.m16670a()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) c2983c.m16667d(8);
            }
            try {
                sb.append(new String(bArr, enumC2984d == null ? C2992l.m16632a(bArr, map) : enumC2984d.name()));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C2961g.m16765a();
            }
        }
        throw C2961g.m16765a();
    }

    /* renamed from: d */
    private static void m16207d(C2983c c2983c, StringBuilder sb, int i) {
        if (i * 13 <= c2983c.m16670a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int m16667d = c2983c.m16667d(13);
                int i3 = (m16667d % 96) | ((m16667d / 96) << 8);
                int i4 = i3 + (i3 < 959 ? 41377 : 42657);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C2961g.m16765a();
            }
        }
        throw C2961g.m16765a();
    }

    /* renamed from: e */
    private static void m16206e(C2983c c2983c, StringBuilder sb, int i) {
        if (i * 13 <= c2983c.m16670a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int m16667d = c2983c.m16667d(13);
                int i3 = (m16667d % 192) | ((m16667d / 192) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, "SJIS"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C2961g.m16765a();
            }
        }
        throw C2961g.m16765a();
    }

    /* renamed from: f */
    private static void m16205f(C2983c c2983c, StringBuilder sb, int i) {
        while (i >= 3) {
            if (c2983c.m16670a() < 10) {
                throw C2961g.m16765a();
            }
            int m16667d = c2983c.m16667d(10);
            if (m16667d >= 1000) {
                throw C2961g.m16765a();
            }
            sb.append(m16203h(m16667d / 100));
            sb.append(m16203h((m16667d / 10) % 10));
            sb.append(m16203h(m16667d % 10));
            i -= 3;
        }
        if (i == 2) {
            if (c2983c.m16670a() < 7) {
                throw C2961g.m16765a();
            }
            int m16667d2 = c2983c.m16667d(7);
            if (m16667d2 >= 100) {
                throw C2961g.m16765a();
            }
            sb.append(m16203h(m16667d2 / 10));
            sb.append(m16203h(m16667d2 % 10));
        } else if (i != 1) {
        } else {
            if (c2983c.m16670a() < 4) {
                throw C2961g.m16765a();
            }
            int m16667d3 = c2983c.m16667d(4);
            if (m16667d3 >= 10) {
                throw C2961g.m16765a();
            }
            sb.append(m16203h(m16667d3));
        }
    }

    /* renamed from: g */
    private static int m16204g(C2983c c2983c) {
        int m16667d = c2983c.m16667d(8);
        if ((m16667d & 128) == 0) {
            return m16667d & 127;
        }
        if ((m16667d & 192) == 128) {
            return c2983c.m16667d(8) | ((m16667d & 63) << 8);
        }
        if ((m16667d & 224) != 192) {
            throw C2961g.m16765a();
        }
        return c2983c.m16667d(16) | ((m16667d & 31) << 16);
    }

    /* renamed from: h */
    private static char m16203h(int i) {
        char[] cArr = f12817a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw C2961g.m16765a();
    }
}
