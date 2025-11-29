package p063c.p118i.p119a.p120a.p122c2;

import com.just.agentweb.WebIndicator;
import com.p380uc.crashsdk.export.LogType;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.c2.k */
/* loaded from: classes.dex */
public final class C1704k {

    /* renamed from: a */
    private static final int[] f7486a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, 12000, 11025, WebIndicator.MAX_UNIFORM_SPEED_DURATION, 7350};

    /* renamed from: b */
    private static final int[] f7487b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c.i.a.a.c2.k$b */
    /* loaded from: classes.dex */
    public static final class C1706b {

        /* renamed from: a */
        public final int f7488a;

        /* renamed from: b */
        public final int f7489b;

        /* renamed from: c */
        public final String f7490c;

        private C1706b(int i, int i2, String str) {
            this.f7488a = i;
            this.f7489b = i2;
            this.f7490c = str;
        }
    }

    /* renamed from: a */
    public static byte[] m20112a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f7486a;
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
            int[] iArr2 = f7487b;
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
        return m20111b(2, i5, i6);
    }

    /* renamed from: b */
    public static byte[] m20111b(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: c */
    private static int m20110c(C2435a0 c2435a0) {
        int m17636h = c2435a0.m17636h(5);
        return m17636h == 31 ? c2435a0.m17636h(6) + 32 : m17636h;
    }

    /* renamed from: d */
    public static int m20109d(int i) {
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
    private static int m20108e(C2435a0 c2435a0) {
        int m17636h = c2435a0.m17636h(4);
        if (m17636h == 15) {
            return c2435a0.m17636h(24);
        }
        if (m17636h >= 13) {
            throw new C1852h1();
        }
        return f7486a[m17636h];
    }

    /* renamed from: f */
    public static C1706b m20107f(C2435a0 c2435a0, boolean z) {
        int m20110c = m20110c(c2435a0);
        int m20108e = m20108e(c2435a0);
        int m17636h = c2435a0.m17636h(4);
        StringBuilder sb = new StringBuilder(19);
        sb.append("mp4a.40.");
        sb.append(m20110c);
        String sb2 = sb.toString();
        if (m20110c == 5 || m20110c == 29) {
            m20108e = m20108e(c2435a0);
            m20110c = m20110c(c2435a0);
            if (m20110c == 22) {
                m17636h = c2435a0.m17636h(4);
            }
        }
        if (z) {
            if (m20110c != 1 && m20110c != 2 && m20110c != 3 && m20110c != 4 && m20110c != 6 && m20110c != 7 && m20110c != 17) {
                switch (m20110c) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(m20110c);
                        throw new C1852h1(sb3.toString());
                }
            }
            m20105h(c2435a0, m20110c, m17636h);
            switch (m20110c) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int m17636h2 = c2435a0.m17636h(2);
                    if (m17636h2 == 2 || m17636h2 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(m17636h2);
                        throw new C1852h1(sb4.toString());
                    }
            }
        }
        int i = f7487b[m17636h];
        if (i != -1) {
            return new C1706b(m20108e, i, sb2);
        }
        throw new C1852h1();
    }

    /* renamed from: g */
    public static C1706b m20106g(byte[] bArr) {
        return m20107f(new C2435a0(bArr), false);
    }

    /* renamed from: h */
    private static void m20105h(C2435a0 c2435a0, int i, int i2) {
        if (c2435a0.m17637g()) {
            C2485u.m17296h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c2435a0.m17637g()) {
            c2435a0.m17626r(14);
        }
        boolean m17637g = c2435a0.m17637g();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                c2435a0.m17626r(3);
            }
            if (!m17637g) {
                return;
            }
            if (i == 22) {
                c2435a0.m17626r(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                c2435a0.m17626r(3);
            }
            c2435a0.m17626r(1);
            return;
        }
        throw new UnsupportedOperationException();
    }
}
