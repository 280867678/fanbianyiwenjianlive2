package p063c.p118i.p195d.p215z.p216c;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2941c;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.C2950l;
import p063c.p118i.p195d.p199u.EnumC2942d;

/* renamed from: c.i.d.z.c.d */
/* loaded from: classes.dex */
final class C3057d {

    /* renamed from: a */
    private static final char[] f12783a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: c.i.d.z.c.d$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C3058a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12784a;

        static {
            int[] iArr = new int[EnumC3062h.values().length];
            f12784a = iArr;
            try {
                iArr[EnumC3062h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12784a[EnumC3062h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12784a[EnumC3062h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12784a[EnumC3062h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12784a[EnumC3062h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12784a[EnumC3062h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12784a[EnumC3062h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12784a[EnumC3062h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12784a[EnumC3062h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12784a[EnumC3062h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2943e m14556a(byte[] bArr, C3064j c3064j, EnumC3060f enumC3060f, Map<EnumC2917e, ?> map) {
        EnumC3062h enumC3062h;
        C2941c c2941c = new C2941c(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i = 1;
        ArrayList arrayList = new ArrayList(1);
        EnumC2942d enumC2942d = null;
        boolean z = false;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            try {
                EnumC3062h forBits = c2941c.mo10204a() < 4 ? EnumC3062h.TERMINATOR : EnumC3062h.forBits(c2941c.mo10207d(4));
                int[] iArr = C3058a.f12784a;
                switch (iArr[forBits.ordinal()]) {
                    case 5:
                        enumC3062h = forBits;
                        break;
                    case 6:
                    case 7:
                        enumC3062h = forBits;
                        z = true;
                        break;
                    case 8:
                        if (c2941c.mo10204a() < 16) {
                            throw C2919g.m13951a();
                        }
                        int mo10207d = c2941c.mo10207d(8);
                        i3 = c2941c.mo10207d(8);
                        i2 = mo10207d;
                        enumC3062h = forBits;
                        break;
                    case 9:
                        enumC2942d = EnumC2942d.getCharacterSetECIByValue(m14562g(c2941c));
                        if (enumC2942d == null) {
                            throw C2919g.m13951a();
                        }
                        enumC3062h = forBits;
                        break;
                    case 10:
                        int mo10207d2 = c2941c.mo10207d(4);
                        int mo10207d3 = c2941c.mo10207d(forBits.getCharacterCountBits(c3064j));
                        if (mo10207d2 == i) {
                            m14559d(c2941c, sb, mo10207d3);
                        }
                        enumC3062h = forBits;
                        break;
                    default:
                        int mo10207d4 = c2941c.mo10207d(forBits.getCharacterCountBits(c3064j));
                        int i4 = iArr[forBits.ordinal()];
                        if (i4 == i) {
                            enumC3062h = forBits;
                            m14561f(c2941c, sb, mo10207d4);
                            break;
                        } else if (i4 == 2) {
                            enumC3062h = forBits;
                            m14557b(c2941c, sb, mo10207d4, z);
                            break;
                        } else if (i4 == 3) {
                            enumC3062h = forBits;
                            m14558c(c2941c, sb, mo10207d4, enumC2942d, arrayList, map);
                            break;
                        } else if (i4 != 4) {
                            throw C2919g.m13951a();
                        } else {
                            m14560e(c2941c, sb, mo10207d4);
                            enumC3062h = forBits;
                            break;
                        }
                }
                if (enumC3062h == EnumC3062h.TERMINATOR) {
                    return new C2943e(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, enumC3060f == null ? null : enumC3060f.toString(), i2, i3);
                }
                i = 1;
            } catch (IllegalArgumentException unused) {
                throw C2919g.m13951a();
            }
        }
    }

    /* renamed from: b */
    private static void m14557b(C2941c c2941c, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (c2941c.mo10204a() < 11) {
                throw C2919g.m13951a();
            }
            int mo10207d = c2941c.mo10207d(11);
            sb.append(m14563h(mo10207d / 45));
            sb.append(m14563h(mo10207d % 45));
            i -= 2;
        }
        if (i == 1) {
            if (c2941c.mo10204a() < 6) {
                throw C2919g.m13951a();
            }
            sb.append(m14563h(c2941c.mo10207d(6)));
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
    private static void m14558c(C2941c c2941c, StringBuilder sb, int i, EnumC2942d enumC2942d, Collection<byte[]> collection, Map<EnumC2917e, ?> map) {
        if ((i << 3) <= c2941c.mo10204a()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) c2941c.mo10207d(8);
            }
            try {
                sb.append(new String(bArr, enumC2942d == null ? C2950l.m14095a(bArr, map) : enumC2942d.name()));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C2919g.m13951a();
            }
        }
        throw C2919g.m13951a();
    }

    /* renamed from: d */
    private static void m14559d(C2941c c2941c, StringBuilder sb, int i) {
        if (i * 13 <= c2941c.mo10204a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int mo10207d = c2941c.mo10207d(13);
                int i3 = (mo10207d % 96) | ((mo10207d / 96) << 8);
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
                throw C2919g.m13951a();
            }
        }
        throw C2919g.m13951a();
    }

    /* renamed from: e */
    private static void m14560e(C2941c c2941c, StringBuilder sb, int i) {
        if (i * 13 <= c2941c.mo10204a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int mo10207d = c2941c.mo10207d(13);
                int i3 = (mo10207d % 192) | ((mo10207d / 192) << 8);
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
                throw C2919g.m13951a();
            }
        }
        throw C2919g.m13951a();
    }

    /* renamed from: f */
    private static void m14561f(C2941c c2941c, StringBuilder sb, int i) {
        while (i >= 3) {
            if (c2941c.mo10204a() < 10) {
                throw C2919g.m13951a();
            }
            int mo10207d = c2941c.mo10207d(10);
            if (mo10207d >= 1000) {
                throw C2919g.m13951a();
            }
            sb.append(m14563h(mo10207d / 100));
            sb.append(m14563h((mo10207d / 10) % 10));
            sb.append(m14563h(mo10207d % 10));
            i -= 3;
        }
        if (i == 2) {
            if (c2941c.mo10204a() < 7) {
                throw C2919g.m13951a();
            }
            int mo10207d2 = c2941c.mo10207d(7);
            if (mo10207d2 >= 100) {
                throw C2919g.m13951a();
            }
            sb.append(m14563h(mo10207d2 / 10));
            sb.append(m14563h(mo10207d2 % 10));
        } else if (i != 1) {
        } else {
            if (c2941c.mo10204a() < 4) {
                throw C2919g.m13951a();
            }
            int mo10207d3 = c2941c.mo10207d(4);
            if (mo10207d3 >= 10) {
                throw C2919g.m13951a();
            }
            sb.append(m14563h(mo10207d3));
        }
    }

    /* renamed from: g */
    private static int m14562g(C2941c c2941c) {
        int mo10207d = c2941c.mo10207d(8);
        if ((mo10207d & 128) == 0) {
            return mo10207d & 127;
        }
        if ((mo10207d & 192) == 128) {
            return c2941c.mo10207d(8) | ((mo10207d & 63) << 8);
        }
        if ((mo10207d & 224) != 192) {
            throw C2919g.m13951a();
        }
        return c2941c.mo10207d(16) | ((mo10207d & 31) << 16);
    }

    /* renamed from: h */
    private static char m14563h(int i) {
        char[] cArr = f12783a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw C2919g.m13951a();
    }
}
