package p063c.p120j.p121a.p122a.p124c2;

import com.just.agentweb.WebIndicator;
import com.p385uc.crashsdk.export.LogType;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.c2.k */
/* loaded from: classes.dex */
public final class C1728k {

    /* renamed from: a */
    private static final int[] f7514a = {96000, 88200, 64000, 48000, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, 16000, 12000, 11025, WebIndicator.MAX_UNIFORM_SPEED_DURATION, 7350};

    /* renamed from: b */
    private static final int[] f7515b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c.j.a.a.c2.k$b */
    /* loaded from: classes.dex */
    public static final class C1730b {

        /* renamed from: a */
        public final int f7516a;

        /* renamed from: b */
        public final int f7517b;

        /* renamed from: c */
        public final String f7518c;

        private C1730b(int i, int i2, String str) {
            this.f7516a = i;
            this.f7517b = i2;
            this.f7518c = str;
        }
    }

    /* renamed from: a */
    public static byte[] m21119a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f7514a;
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
            int[] iArr2 = f7515b;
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
        return m21118b(2, i5, i6);
    }

    /* renamed from: b */
    public static byte[] m21118b(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: c */
    private static int m21117c(C2459a0 c2459a0) {
        int m18643h = c2459a0.m18643h(5);
        return m18643h == 31 ? c2459a0.m18643h(6) + 32 : m18643h;
    }

    /* renamed from: d */
    public static int m21116d(int i) {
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
    private static int m21115e(C2459a0 c2459a0) {
        int m18643h = c2459a0.m18643h(4);
        if (m18643h == 15) {
            return c2459a0.m18643h(24);
        }
        if (m18643h >= 13) {
            throw new C1876h1();
        }
        return f7514a[m18643h];
    }

    /* renamed from: f */
    public static C1730b m21114f(C2459a0 c2459a0, boolean z) {
        int m21117c = m21117c(c2459a0);
        int m21115e = m21115e(c2459a0);
        int m18643h = c2459a0.m18643h(4);
        StringBuilder sb = new StringBuilder(19);
        sb.append("mp4a.40.");
        sb.append(m21117c);
        String sb2 = sb.toString();
        if (m21117c == 5 || m21117c == 29) {
            m21115e = m21115e(c2459a0);
            m21117c = m21117c(c2459a0);
            if (m21117c == 22) {
                m18643h = c2459a0.m18643h(4);
            }
        }
        if (z) {
            if (m21117c != 1 && m21117c != 2 && m21117c != 3 && m21117c != 4 && m21117c != 6 && m21117c != 7 && m21117c != 17) {
                switch (m21117c) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(m21117c);
                        throw new C1876h1(sb3.toString());
                }
            }
            m21112h(c2459a0, m21117c, m18643h);
            switch (m21117c) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int m18643h2 = c2459a0.m18643h(2);
                    if (m18643h2 == 2 || m18643h2 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(m18643h2);
                        throw new C1876h1(sb4.toString());
                    }
            }
        }
        int i = f7515b[m18643h];
        if (i != -1) {
            return new C1730b(m21115e, i, sb2);
        }
        throw new C1876h1();
    }

    /* renamed from: g */
    public static C1730b m21113g(byte[] bArr) {
        return m21114f(new C2459a0(bArr), false);
    }

    /* renamed from: h */
    private static void m21112h(C2459a0 c2459a0, int i, int i2) {
        if (c2459a0.m18644g()) {
            C2509u.m18303h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c2459a0.m18644g()) {
            c2459a0.m18633r(14);
        }
        boolean m18644g = c2459a0.m18644g();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                c2459a0.m18633r(3);
            }
            if (!m18644g) {
                return;
            }
            if (i == 22) {
                c2459a0.m18633r(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                c2459a0.m18633r(3);
            }
            c2459a0.m18633r(1);
            return;
        }
        throw new UnsupportedOperationException();
    }
}
