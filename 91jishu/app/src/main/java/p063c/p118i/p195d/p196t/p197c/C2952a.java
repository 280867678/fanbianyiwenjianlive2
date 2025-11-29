package p063c.p118i.p195d.p196t.p197c;

import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.p196t.C2950a;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.p201n.C2971a;
import p063c.p118i.p195d.p199u.p201n.C2973c;
import p063c.p118i.p195d.p199u.p201n.C2975e;

/* renamed from: c.i.d.t.c.a */
/* loaded from: classes.dex */
public final class C2952a {

    /* renamed from: a */
    private static final String[] f12491a = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: b */
    private static final String[] f12492b = {"CTRL_PS", " ", C6475am.f26180av, "b", C6475am.f26138aF, "d", "e", "f", "g", "h", C6475am.f26135aC, "j", "k", "l", "m", "n", "o", C6475am.f26182ax, "q", "r", C6475am.f26134aB, C6475am.f26140aH, C6475am.f26139aG, C6475am.f26137aE, "w", "x", "y", C6475am.f26136aD, "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f12493c = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f12494d = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: e */
    private static final String[] f12495e = {"CTRL_PS", " ", "0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: f */
    private C2950a f12496f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.t.c.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2953a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12497a;

        static {
            int[] iArr = new int[EnumC2954b.values().length];
            f12497a = iArr;
            try {
                iArr[EnumC2954b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12497a[EnumC2954b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12497a[EnumC2954b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12497a[EnumC2954b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12497a[EnumC2954b.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.t.c.a$b */
    /* loaded from: classes.dex */
    public enum EnumC2954b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    static byte[] m15728a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = m15721h(zArr, i << 3);
        }
        return bArr;
    }

    /* renamed from: b */
    private boolean[] m15727b(boolean[] zArr) {
        C2971a c2971a;
        int i = 8;
        if (this.f12496f.m15730d() <= 2) {
            i = 6;
            c2971a = C2971a.f12553c;
        } else if (this.f12496f.m15730d() <= 8) {
            c2971a = C2971a.f12557g;
        } else if (this.f12496f.m15730d() <= 22) {
            i = 10;
            c2971a = C2971a.f12552b;
        } else {
            i = 12;
            c2971a = C2971a.f12551a;
        }
        int m15731c = this.f12496f.m15731c();
        int length = zArr.length / i;
        if (length >= m15731c) {
            int length2 = zArr.length % i;
            int[] iArr = new int[length];
            int i2 = 0;
            while (i2 < length) {
                iArr[i2] = m15720i(zArr, length2, i);
                i2++;
                length2 += i;
            }
            try {
                new C2973c(c2971a).m15596a(iArr, length - m15731c);
                int i3 = (1 << i) - 1;
                int i4 = 0;
                for (int i5 = 0; i5 < m15731c; i5++) {
                    int i6 = iArr[i5];
                    if (i6 == 0 || i6 == i3) {
                        throw C2937g.m15758a();
                    }
                    if (i6 == 1 || i6 == i3 - 1) {
                        i4++;
                    }
                }
                boolean[] zArr2 = new boolean[(m15731c * i) - i4];
                int i7 = 0;
                for (int i8 = 0; i8 < m15731c; i8++) {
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
            } catch (C2975e e) {
                throw C2937g.m15757b(e);
            }
        }
        throw C2937g.m15758a();
    }

    /* renamed from: d */
    private boolean[] m15725d(C2958b c2958b) {
        boolean m15729e = this.f12496f.m15729e();
        int m15730d = this.f12496f.m15730d();
        int i = (m15729e ? 11 : 14) + (m15730d << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[m15719j(m15730d, m15729e)];
        int i2 = 2;
        if (m15729e) {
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
        while (i8 < m15730d) {
            int i10 = ((m15730d - i8) << i2) + (m15729e ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = c2958b.m15675d(iArr[i16], iArr[i17]);
                    int i18 = iArr[i17];
                    int i19 = i12 - i15;
                    boolean z = m15729e;
                    zArr[(i10 * 2) + i9 + i14 + i15] = c2958b.m15675d(i18, iArr[i19]);
                    int i20 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = c2958b.m15675d(iArr[i19], iArr[i20]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = c2958b.m15675d(iArr[i20], iArr[i16]);
                    i15++;
                    m15730d = m15730d;
                    m15729e = z;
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
    private static String m15724e(EnumC2954b enumC2954b, int i) {
        int i2 = C2953a.f12497a[enumC2954b.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return f12492b[i];
            }
            if (i2 == 3) {
                return f12493c[i];
            }
            if (i2 == 4) {
                return f12494d[i];
            }
            if (i2 != 5) {
                throw new IllegalStateException("Bad table");
            }
            return f12495e[i];
        }
        return f12491a[i];
    }

    /* renamed from: f */
    private static String m15723f(boolean[] zArr) {
        int length = zArr.length;
        EnumC2954b enumC2954b = EnumC2954b.UPPER;
        StringBuilder sb = new StringBuilder(20);
        EnumC2954b enumC2954b2 = enumC2954b;
        int i = 0;
        while (i < length) {
            if (enumC2954b != EnumC2954b.BINARY) {
                int i2 = enumC2954b == EnumC2954b.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int m15720i = m15720i(zArr, i, i2);
                i += i2;
                String m15724e = m15724e(enumC2954b, m15720i);
                if (m15724e.startsWith("CTRL_")) {
                    enumC2954b2 = m15722g(m15724e.charAt(5));
                    if (m15724e.charAt(6) != 'L') {
                        enumC2954b2 = enumC2954b;
                        enumC2954b = enumC2954b2;
                    }
                } else {
                    sb.append(m15724e);
                }
                enumC2954b = enumC2954b2;
            } else if (length - i < 5) {
                break;
            } else {
                int m15720i2 = m15720i(zArr, i, 5);
                i += 5;
                if (m15720i2 == 0) {
                    if (length - i < 11) {
                        break;
                    }
                    m15720i2 = m15720i(zArr, i, 11) + 31;
                    i += 11;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= m15720i2) {
                        break;
                    } else if (length - i < 8) {
                        i = length;
                        break;
                    } else {
                        sb.append((char) m15720i(zArr, i, 8));
                        i += 8;
                        i3++;
                    }
                }
                enumC2954b = enumC2954b2;
            }
        }
        return sb.toString();
    }

    /* renamed from: g */
    private static EnumC2954b m15722g(char c) {
        return c != 'B' ? c != 'D' ? c != 'P' ? c != 'L' ? c != 'M' ? EnumC2954b.UPPER : EnumC2954b.MIXED : EnumC2954b.LOWER : EnumC2954b.PUNCT : EnumC2954b.DIGIT : EnumC2954b.BINARY;
    }

    /* renamed from: h */
    private static byte m15721h(boolean[] zArr, int i) {
        int length = zArr.length - i;
        return (byte) (length >= 8 ? m15720i(zArr, i, 8) : m15720i(zArr, i, length) << (8 - length));
    }

    /* renamed from: i */
    private static int m15720i(boolean[] zArr, int i, int i2) {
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
    private static int m15719j(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    /* renamed from: c */
    public C2961e m15726c(C2950a c2950a) {
        this.f12496f = c2950a;
        boolean[] m15727b = m15727b(m15725d(c2950a.m15646a()));
        C2961e c2961e = new C2961e(m15728a(m15727b), m15723f(m15727b), null, null);
        c2961e.m15648l(m15727b.length);
        return c2961e;
    }
}
