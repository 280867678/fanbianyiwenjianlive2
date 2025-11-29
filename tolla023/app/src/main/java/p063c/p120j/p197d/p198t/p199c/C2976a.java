package p063c.p120j.p197d.p198t.p199c;

import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.p198t.C2974a;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.p203n.C2995a;
import p063c.p120j.p197d.p201u.p203n.C2997c;
import p063c.p120j.p197d.p201u.p203n.C2999e;

/* renamed from: c.j.d.t.c.a */
/* loaded from: classes.dex */
public final class C2976a {

    /* renamed from: a */
    private static final String[] f12519a = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: b */
    private static final String[] f12520b = {"CTRL_PS", " ", C6817am.f26938av, "b", C6817am.f26896aF, "d", "e", "f", "g", "h", C6817am.f26893aC, "j", "k", "l", "m", "n", "o", C6817am.f26940ax, "q", "r", C6817am.f26892aB, C6817am.f26898aH, C6817am.f26897aG, C6817am.f26895aE, "w", "x", "y", C6817am.f26894aD, "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f12521c = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f12522d = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: e */
    private static final String[] f12523e = {"CTRL_PS", " ", "0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: f */
    private C2974a f12524f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.d.t.c.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2977a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12525a;

        static {
            int[] iArr = new int[EnumC2978b.values().length];
            f12525a = iArr;
            try {
                iArr[EnumC2978b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12525a[EnumC2978b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12525a[EnumC2978b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12525a[EnumC2978b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12525a[EnumC2978b.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.d.t.c.a$b */
    /* loaded from: classes.dex */
    public enum EnumC2978b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    static byte[] m16735a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = m16728h(zArr, i << 3);
        }
        return bArr;
    }

    /* renamed from: b */
    private boolean[] m16734b(boolean[] zArr) {
        C2995a c2995a;
        int i = 8;
        if (this.f12524f.m16737d() <= 2) {
            i = 6;
            c2995a = C2995a.f12581c;
        } else if (this.f12524f.m16737d() <= 8) {
            c2995a = C2995a.f12585g;
        } else if (this.f12524f.m16737d() <= 22) {
            i = 10;
            c2995a = C2995a.f12580b;
        } else {
            i = 12;
            c2995a = C2995a.f12579a;
        }
        int m16738c = this.f12524f.m16738c();
        int length = zArr.length / i;
        if (length >= m16738c) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m16727i(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new C2997c(c2995a).m16603a(iArr, length - m16738c);
                int i3 = (1 << i) - 1;
                int i4 = 0;
                for (int i5 = 0; i5 < m16738c; i5++) {
                    int i6 = iArr[i5];
                    if (i6 == 0 || i6 == i3) {
                        throw C2961g.m16765a();
                    }
                    if (i6 == 1 || i6 == i3 - 1) {
                        i4++;
                    }
                }
                boolean[] zArr2 = new boolean[(m16738c * i) - i4];
                int i7 = 0;
                for (int i8 = 0; i8 < m16738c; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == 1 || i9 == i3 - 1) {
                        Arrays.fill(zArr2, i7, (i7 + i) - 1, i9 > 1);
                        i7 += i - 1;
                    } else {
                        int i10 = i - 1;
                        while (i10 >= 0) {
                            int i11 = i7 + 1;
                            zArr2[i7] = ((1 << i10) & i9) != 0;
                            i10--;
                            i7 = i11;
                        }
                    }
                }
                return zArr2;
            } catch (C2999e e) {
                throw C2961g.m16764b(e);
            }
        }
        throw C2961g.m16765a();
    }

    /* renamed from: d */
    private boolean[] m16732d(C2982b c2982b) {
        boolean m16736e = this.f12524f.m16736e();
        int m16737d = this.f12524f.m16737d();
        int i = (m16736e ? 11 : 14) + (m16737d << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m16726j(m16737d, m16736e)];
        int i2 = 2;
        if (m16736e) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 / 15) + i6;
                iArr[(i4 - i6) - 1] = (i5 - i7) - 1;
                iArr[i4 + i6] = i7 + i5 + 1;
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < m16737d) {
            int i10 = ((m16737d - i8) << i2) + (m16736e ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = c2982b.m16682d(iArr[i16], iArr[i17]);
                    int i18 = iArr[i17];
                    int i19 = i12 - i15;
                    boolean z = m16736e;
                    zArr[(i10 * 2) + i9 + i14 + i15] = c2982b.m16682d(i18, iArr[i19]);
                    int i20 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = c2982b.m16682d(iArr[i19], iArr[i20]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = c2982b.m16682d(iArr[i20], iArr[i16]);
                    i15++;
                    m16737d = m16737d;
                    m16736e = z;
                    i2 = 2;
                }
                i13++;
                i2 = 2;
            }
            i9 += i10 << 3;
            i8++;
            i2 = 2;
        }
        return zArr;
    }

    /* renamed from: e */
    private static String m16731e(EnumC2978b enumC2978b, int i) {
        int i2 = C2977a.f12525a[enumC2978b.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return f12520b[i];
            }
            if (i2 == 3) {
                return f12521c[i];
            }
            if (i2 == 4) {
                return f12522d[i];
            }
            if (i2 != 5) {
                throw new IllegalStateException("Bad table");
            }
            return f12523e[i];
        }
        return f12519a[i];
    }

    /* renamed from: f */
    private static String m16730f(boolean[] zArr) {
        int length = zArr.length;
        EnumC2978b enumC2978b = EnumC2978b.UPPER;
        StringBuilder sb = new StringBuilder(20);
        EnumC2978b enumC2978b2 = enumC2978b;
        int i = 0;
        while (i < length) {
            if (enumC2978b != EnumC2978b.BINARY) {
                int i2 = enumC2978b == EnumC2978b.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int m16727i = m16727i(zArr, i, i2);
                i += i2;
                String m16731e = m16731e(enumC2978b, m16727i);
                if (m16731e.startsWith("CTRL_")) {
                    enumC2978b2 = m16729g(m16731e.charAt(5));
                    if (m16731e.charAt(6) != 'L') {
                        enumC2978b2 = enumC2978b;
                        enumC2978b = enumC2978b2;
                    }
                } else {
                    sb.append(m16731e);
                }
                enumC2978b = enumC2978b2;
            } else if (length - i < 5) {
                break;
            } else {
                int m16727i2 = m16727i(zArr, i, 5);
                i += 5;
                if (m16727i2 == 0) {
                    if (length - i < 11) {
                        break;
                    }
                    m16727i2 = m16727i(zArr, i, 11) + 31;
                    i += 11;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= m16727i2) {
                        break;
                    } else if (length - i < 8) {
                        i = length;
                        break;
                    } else {
                        sb.append((char) m16727i(zArr, i, 8));
                        i += 8;
                        i3++;
                    }
                }
                enumC2978b = enumC2978b2;
            }
        }
        return sb.toString();
    }

    /* renamed from: g */
    private static EnumC2978b m16729g(char c) {
        return c != 'B' ? c != 'D' ? c != 'P' ? c != 'L' ? c != 'M' ? EnumC2978b.UPPER : EnumC2978b.MIXED : EnumC2978b.LOWER : EnumC2978b.PUNCT : EnumC2978b.DIGIT : EnumC2978b.BINARY;
    }

    /* renamed from: h */
    private static byte m16728h(boolean[] zArr, int i) {
        int length = zArr.length - i;
        return (byte) (length >= 8 ? m16727i(zArr, i, 8) : m16727i(zArr, i, length) << (8 - length));
    }

    /* renamed from: i */
    private static int m16727i(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    /* renamed from: j */
    private static int m16726j(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: c */
    public C2985e m16733c(C2974a c2974a) {
        this.f12524f = c2974a;
        boolean[] m16734b = m16734b(m16732d(c2974a.m16653a()));
        C2985e c2985e = new C2985e(m16735a(m16734b), m16730f(m16734b), null, null);
        c2985e.m16655l(m16734b.length);
        return c2985e;
    }
}
