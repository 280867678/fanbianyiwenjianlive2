package p063c.p118i.p195d.p196t.p197c;

import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.p196t.C2932a;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.p201n.C2953a;
import p063c.p118i.p195d.p199u.p201n.C2955c;
import p063c.p118i.p195d.p199u.p201n.C2957e;

/* renamed from: c.i.d.t.c.a */
/* loaded from: classes.dex */
public final class C2934a {

    /* renamed from: a */
    private static final String[] f12485a = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: b */
    private static final String[] f12486b = {"CTRL_PS", " ", C6448am.f24019av, "b", C6448am.f23977aF, "d", "e", "f", "g", "h", C6448am.f23974aC, "j", "k", "l", "m", "n", "o", C6448am.f24021ax, "q", "r", C6448am.f23973aB, C6448am.f23979aH, C6448am.f23978aG, C6448am.f23976aE, "w", "x", "y", C6448am.f23975aD, "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f12487c = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f12488d = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: e */
    private static final String[] f12489e = {"CTRL_PS", " ", "0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: f */
    private C2932a f12490f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.t.c.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2935a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12491a;

        static {
            int[] iArr = new int[EnumC2936b.values().length];
            f12491a = iArr;
            try {
                iArr[EnumC2936b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12491a[EnumC2936b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12491a[EnumC2936b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12491a[EnumC2936b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12491a[EnumC2936b.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.t.c.a$b */
    /* loaded from: classes.dex */
    public enum EnumC2936b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    static byte[] m13988a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = m13994h(zArr, i << 3);
        }
        return bArr;
    }

    /* renamed from: b */
    private boolean[] m13989b(boolean[] zArr) {
        C2953a c2953a;
        int i = 8;
        if (this.f12490f.mo10157d() <= 2) {
            i = 6;
            c2953a = C2953a.f12547c;
        } else if (this.f12490f.mo10157d() <= 8) {
            c2953a = C2953a.f12551g;
        } else if (this.f12490f.mo10157d() <= 22) {
            i = 10;
            c2953a = C2953a.f12546b;
        } else {
            i = 12;
            c2953a = C2953a.f12545a;
        }
        int mo10156c = this.f12490f.mo10156c();
        int length = zArr.length / i;
        if (length >= mo10156c) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m13995i(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new C2955c(c2953a).mo10251a(iArr, length - mo10156c);
                int i3 = (1 << i) - 1;
                int i4 = 0;
                for (int i5 = 0; i5 < mo10156c; i5++) {
                    int i6 = iArr[i5];
                    if (i6 == 0 || i6 == i3) {
                        throw C2919g.m13951a();
                    }
                    if (i6 == 1 || i6 == i3 - 1) {
                        i4++;
                    }
                }
                boolean[] zArr2 = new boolean[(mo10156c * i) - i4];
                int i7 = 0;
                for (int i8 = 0; i8 < mo10156c; i8++) {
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
            } catch (C2957e e) {
                throw C2919g.m13952b(e);
            }
        }
        throw C2919g.m13951a();
    }

    /* renamed from: d */
    private boolean[] m13990d(C2940b c2940b) {
        boolean mo10158e = this.f12490f.mo10158e();
        int mo10157d = this.f12490f.mo10157d();
        int i = (mo10158e ? 11 : 14) + (mo10157d << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m13996j(mo10157d, mo10158e)];
        int i2 = 2;
        if (mo10158e) {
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
        while (i8 < mo10157d) {
            int i10 = ((mo10157d - i8) << i2) + (mo10158e ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = c2940b.mo10189d(iArr[i16], iArr[i17]);
                    int i18 = iArr[i17];
                    int i19 = i12 - i15;
                    boolean z = mo10158e;
                    zArr[(i10 * 2) + i9 + i14 + i15] = c2940b.mo10189d(i18, iArr[i19]);
                    int i20 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = c2940b.mo10189d(iArr[i19], iArr[i20]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = c2940b.mo10189d(iArr[i20], iArr[i16]);
                    i15++;
                    mo10157d = mo10157d;
                    mo10158e = z;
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
    private static String m13991e(EnumC2936b enumC2936b, int i) {
        int i2 = C2935a.f12491a[enumC2936b.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return f12486b[i];
            }
            if (i2 == 3) {
                return f12487c[i];
            }
            if (i2 == 4) {
                return f12488d[i];
            }
            if (i2 != 5) {
                throw new IllegalStateException("Bad table");
            }
            return f12489e[i];
        }
        return f12485a[i];
    }

    /* renamed from: f */
    private static String m13992f(boolean[] zArr) {
        int length = zArr.length;
        EnumC2936b enumC2936b = EnumC2936b.UPPER;
        StringBuilder sb = new StringBuilder(20);
        EnumC2936b enumC2936b2 = enumC2936b;
        int i = 0;
        while (i < length) {
            if (enumC2936b != EnumC2936b.BINARY) {
                int i2 = enumC2936b == EnumC2936b.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int m13995i = m13995i(zArr, i, i2);
                i += i2;
                String m13991e = m13991e(enumC2936b, m13995i);
                if (m13991e.startsWith("CTRL_")) {
                    enumC2936b2 = m13993g(m13991e.charAt(5));
                    if (m13991e.charAt(6) != 'L') {
                        enumC2936b2 = enumC2936b;
                        enumC2936b = enumC2936b2;
                    }
                } else {
                    sb.append(m13991e);
                }
                enumC2936b = enumC2936b2;
            } else if (length - i < 5) {
                break;
            } else {
                int m13995i2 = m13995i(zArr, i, 5);
                i += 5;
                if (m13995i2 == 0) {
                    if (length - i < 11) {
                        break;
                    }
                    m13995i2 = m13995i(zArr, i, 11) + 31;
                    i += 11;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= m13995i2) {
                        break;
                    } else if (length - i < 8) {
                        i = length;
                        break;
                    } else {
                        sb.append((char) m13995i(zArr, i, 8));
                        i += 8;
                        i3++;
                    }
                }
                enumC2936b = enumC2936b2;
            }
        }
        return sb.toString();
    }

    /* renamed from: g */
    private static EnumC2936b m13993g(char c) {
        return c != 'B' ? c != 'D' ? c != 'P' ? c != 'L' ? c != 'M' ? EnumC2936b.UPPER : EnumC2936b.MIXED : EnumC2936b.LOWER : EnumC2936b.PUNCT : EnumC2936b.DIGIT : EnumC2936b.BINARY;
    }

    /* renamed from: h */
    private static byte m13994h(boolean[] zArr, int i) {
        int length = zArr.length - i;
        return (byte) (length >= 8 ? m13995i(zArr, i, 8) : m13995i(zArr, i, length) << (8 - length));
    }

    /* renamed from: i */
    private static int m13995i(boolean[] zArr, int i, int i2) {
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
    private static int m13996j(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: c */
    public C2943e mo10159c(C2932a c2932a) {
        this.f12490f = c2932a;
        boolean[] m13989b = m13989b(m13990d(c2932a.mo10224a()));
        C2943e c2943e = new C2943e(m13988a(m13989b), m13992f(m13989b), null, null);
        c2943e.mo10220l(m13989b.length);
        return c2943e;
    }
}
