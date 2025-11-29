package p063c.p118i.p195d.p215z.p216c;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2959c;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.C2968l;
import p063c.p118i.p195d.p199u.EnumC2960d;

/* renamed from: c.i.d.z.c.d */
/* loaded from: classes.dex */
final class C3075d {

    /* renamed from: a */
    private static final char[] f12789a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: c.i.d.z.c.d$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3076a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12790a;

        static {
            int[] iArr = new int[EnumC3080h.values().length];
            f12790a = iArr;
            try {
                iArr[EnumC3080h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12790a[EnumC3080h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12790a[EnumC3080h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12790a[EnumC3080h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12790a[EnumC3080h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12790a[EnumC3080h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12790a[EnumC3080h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12790a[EnumC3080h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12790a[EnumC3080h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12790a[EnumC3080h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2961e m15203a(byte[] bArr, C3082j c3082j, EnumC3078f enumC3078f, Map<EnumC2935e, ?> map) {
        EnumC3080h enumC3080h;
        C2959c c2959c = new C2959c(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i = 1;
        ArrayList arrayList = new ArrayList(1);
        EnumC2960d enumC2960d = null;
        boolean z = false;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            try {
                EnumC3080h forBits = c2959c.m15663a() < 4 ? EnumC3080h.TERMINATOR : EnumC3080h.forBits(c2959c.m15660d(4));
                int[] iArr = C3076a.f12790a;
                switch (iArr[forBits.ordinal()]) {
                    case 5:
                        enumC3080h = forBits;
                        break;
                    case 6:
                    case 7:
                        enumC3080h = forBits;
                        z = true;
                        break;
                    case 8:
                        if (c2959c.m15663a() < 16) {
                            throw C2937g.m15758a();
                        }
                        int m15660d = c2959c.m15660d(8);
                        i3 = c2959c.m15660d(8);
                        i2 = m15660d;
                        enumC3080h = forBits;
                        break;
                    case 9:
                        enumC2960d = EnumC2960d.getCharacterSetECIByValue(m15197g(c2959c));
                        if (enumC2960d == null) {
                            throw C2937g.m15758a();
                        }
                        enumC3080h = forBits;
                        break;
                    case 10:
                        int m15660d2 = c2959c.m15660d(4);
                        int m15660d3 = c2959c.m15660d(forBits.getCharacterCountBits(c3082j));
                        if (m15660d2 == i) {
                            m15200d(c2959c, sb, m15660d3);
                        }
                        enumC3080h = forBits;
                        break;
                    default:
                        int m15660d4 = c2959c.m15660d(forBits.getCharacterCountBits(c3082j));
                        int i4 = iArr[forBits.ordinal()];
                        if (i4 == i) {
                            enumC3080h = forBits;
                            m15198f(c2959c, sb, m15660d4);
                            break;
                        } else if (i4 == 2) {
                            enumC3080h = forBits;
                            m15202b(c2959c, sb, m15660d4, z);
                            break;
                        } else if (i4 == 3) {
                            enumC3080h = forBits;
                            m15201c(c2959c, sb, m15660d4, enumC2960d, arrayList, map);
                            break;
                        } else if (i4 != 4) {
                            throw C2937g.m15758a();
                        } else {
                            m15199e(c2959c, sb, m15660d4);
                            enumC3080h = forBits;
                            break;
                        }
                }
                if (enumC3080h == EnumC3080h.TERMINATOR) {
                    return new C2961e(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, enumC3078f == null ? null : enumC3078f.toString(), i2, i3);
                }
                i = 1;
            } catch (IllegalArgumentException unused) {
                throw C2937g.m15758a();
            }
        }
    }

    /* renamed from: b */
    private static void m15202b(C2959c c2959c, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (c2959c.m15663a() < 11) {
                throw C2937g.m15758a();
            }
            int m15660d = c2959c.m15660d(11);
            sb.append(m15196h(m15660d / 45));
            sb.append(m15196h(m15660d % 45));
            i -= 2;
        }
        if (i == 1) {
            if (c2959c.m15663a() < 6) {
                throw C2937g.m15758a();
            }
            sb.append(m15196h(c2959c.m15660d(6)));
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
    private static void m15201c(C2959c c2959c, StringBuilder sb, int i, EnumC2960d enumC2960d, Collection<byte[]> collection, Map<EnumC2935e, ?> map) {
        if ((i << 3) <= c2959c.m15663a()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) c2959c.m15660d(8);
            }
            try {
                sb.append(new String(bArr, enumC2960d == null ? C2968l.m15625a(bArr, map) : enumC2960d.name()));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C2937g.m15758a();
            }
        }
        throw C2937g.m15758a();
    }

    /* renamed from: d */
    private static void m15200d(C2959c c2959c, StringBuilder sb, int i) {
        if (i * 13 <= c2959c.m15663a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int m15660d = c2959c.m15660d(13);
                int i3 = (m15660d % 96) | ((m15660d / 96) << 8);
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
                throw C2937g.m15758a();
            }
        }
        throw C2937g.m15758a();
    }

    /* renamed from: e */
    private static void m15199e(C2959c c2959c, StringBuilder sb, int i) {
        if (i * 13 <= c2959c.m15663a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int m15660d = c2959c.m15660d(13);
                int i3 = (m15660d % 192) | ((m15660d / 192) << 8);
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
                throw C2937g.m15758a();
            }
        }
        throw C2937g.m15758a();
    }

    /* renamed from: f */
    private static void m15198f(C2959c c2959c, StringBuilder sb, int i) {
        while (i >= 3) {
            if (c2959c.m15663a() < 10) {
                throw C2937g.m15758a();
            }
            int m15660d = c2959c.m15660d(10);
            if (m15660d >= 1000) {
                throw C2937g.m15758a();
            }
            sb.append(m15196h(m15660d / 100));
            sb.append(m15196h((m15660d / 10) % 10));
            sb.append(m15196h(m15660d % 10));
            i -= 3;
        }
        if (i == 2) {
            if (c2959c.m15663a() < 7) {
                throw C2937g.m15758a();
            }
            int m15660d2 = c2959c.m15660d(7);
            if (m15660d2 >= 100) {
                throw C2937g.m15758a();
            }
            sb.append(m15196h(m15660d2 / 10));
            sb.append(m15196h(m15660d2 % 10));
        } else if (i != 1) {
        } else {
            if (c2959c.m15663a() < 4) {
                throw C2937g.m15758a();
            }
            int m15660d3 = c2959c.m15660d(4);
            if (m15660d3 >= 10) {
                throw C2937g.m15758a();
            }
            sb.append(m15196h(m15660d3));
        }
    }

    /* renamed from: g */
    private static int m15197g(C2959c c2959c) {
        int m15660d = c2959c.m15660d(8);
        if ((m15660d & 128) == 0) {
            return m15660d & 127;
        }
        if ((m15660d & 192) == 128) {
            return c2959c.m15660d(8) | ((m15660d & 63) << 8);
        }
        if ((m15660d & 224) != 192) {
            throw C2937g.m15758a();
        }
        return c2959c.m15660d(16) | ((m15660d & 31) << 16);
    }

    /* renamed from: h */
    private static char m15196h(int i) {
        char[] cArr = f12789a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw C2937g.m15758a();
    }
}
