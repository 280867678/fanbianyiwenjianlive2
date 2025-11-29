package p063c.p118i.p119a.p120a.p122c2;

import com.just.agentweb.WebIndicator;
import com.p381uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.c2.k */
/* loaded from: classes.dex */
public final class C1686k {

    /* renamed from: a */
    private static final int[] f7480a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, 12000, 11025, WebIndicator.MAX_UNIFORM_SPEED_DURATION, 7350};

    /* renamed from: b */
    private static final int[] f7481b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c.i.a.a.c2.k$b */
    /* loaded from: classes.dex */
    public static final class C1688b {

        /* renamed from: a */
        public final int f7482a;

        /* renamed from: b */
        public final int f7483b;

        /* renamed from: c */
        public final String f7484c;

        private C1688b(int i, int i2, String str) {
            this.f7482a = i;
            this.f7483b = i2;
            this.f7484c = str;
        }
    }

    /* renamed from: a */
    public static byte[] m8122a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f7480a;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i5 = i4;
            }
            i4++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = f7481b;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i == -1 || i6 == -1) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("Invalid sample rate or number of channels: ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
        return m8123b(2, i5, i6);
    }

    /* renamed from: b */
    public static byte[] m8123b(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: c */
    private static int m8124c(C2417a0 c2417a0) {
        int mo8837h = c2417a0.mo8837h(5);
        return mo8837h == 31 ? c2417a0.mo8837h(6) + 32 : mo8837h;
    }

    /* renamed from: d */
    public static int m8125d(int i) {
        if (i != 2) {
            if (i == 5) {
                return 11;
            }
            if (i == 29) {
                return 12;
            }
            if (i == 42) {
                return 16;
            }
            if (i == 22) {
                return 1073741824;
            }
            return i != 23 ? 0 : 15;
        }
        return 10;
    }

    /* renamed from: e */
    private static int m8126e(C2417a0 c2417a0) {
        int mo8837h = c2417a0.mo8837h(4);
        if (mo8837h == 15) {
            return c2417a0.mo8837h(24);
        }
        if (mo8837h >= 13) {
            throw new C1834h1();
        }
        return f7480a[mo8837h];
    }

    /* renamed from: f */
    public static C1688b m8127f(C2417a0 c2417a0, boolean z) {
        int m8124c = m8124c(c2417a0);
        int m8126e = m8126e(c2417a0);
        int mo8837h = c2417a0.mo8837h(4);
        StringBuilder sb = new StringBuilder(19);
        sb.append("mp4a.40.");
        sb.append(m8124c);
        String sb2 = sb.toString();
        if (m8124c == 5 || m8124c == 29) {
            m8126e = m8126e(c2417a0);
            m8124c = m8124c(c2417a0);
            if (m8124c == 22) {
                mo8837h = c2417a0.mo8837h(4);
            }
        }
        if (z) {
            if (m8124c != 1 && m8124c != 2 && m8124c != 3 && m8124c != 4 && m8124c != 6 && m8124c != 7 && m8124c != 17) {
                switch (m8124c) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(m8124c);
                        throw new C1834h1(sb3.toString());
                }
            }
            m8129h(c2417a0, m8124c, mo8837h);
            switch (m8124c) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int mo8837h2 = c2417a0.mo8837h(2);
                    if (mo8837h2 == 2 || mo8837h2 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(mo8837h2);
                        throw new C1834h1(sb4.toString());
                    }
            }
        }
        int i = f7481b[mo8837h];
        if (i != -1) {
            return new C1688b(m8126e, i, sb2);
        }
        throw new C1834h1();
    }

    /* renamed from: g */
    public static C1688b m8128g(byte[] bArr) {
        return m8127f(new C2417a0(bArr), false);
    }

    /* renamed from: h */
    private static void m8129h(C2417a0 c2417a0, int i, int i2) {
        if (c2417a0.mo8836g()) {
            C2467u.m12054h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c2417a0.mo8836g()) {
            c2417a0.mo8847r(14);
        }
        boolean mo8836g = c2417a0.mo8836g();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                c2417a0.mo8847r(3);
            }
            if (!mo8836g) {
                return;
            }
            if (i == 22) {
                c2417a0.mo8847r(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                c2417a0.mo8847r(3);
            }
            c2417a0.mo8847r(1);
            return;
        }
        throw new UnsupportedOperationException();
    }
}
