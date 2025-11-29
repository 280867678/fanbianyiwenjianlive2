package p063c.p120j.p121a.p122a.p167p2;

import com.p385uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: c.j.a.a.p2.z */
/* loaded from: classes.dex */
public final class C2516z {

    /* renamed from: a */
    public static final byte[] f10544a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f10545b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    private static final Object f10546c = new Object();

    /* renamed from: d */
    private static int[] f10547d = new int[10];

    /* renamed from: c.j.a.a.p2.z$a */
    /* loaded from: classes.dex */
    public static final class C2517a {

        /* renamed from: a */
        public final int f10548a;

        /* renamed from: b */
        public final int f10549b;

        /* renamed from: c */
        public final boolean f10550c;

        public C2517a(int i, int i2, boolean z) {
            this.f10548a = i;
            this.f10549b = i2;
            this.f10550c = z;
        }
    }

    /* renamed from: c.j.a.a.p2.z$b */
    /* loaded from: classes.dex */
    public static final class C2518b {

        /* renamed from: a */
        public final int f10551a;

        /* renamed from: b */
        public final int f10552b;

        /* renamed from: c */
        public final int f10553c;

        /* renamed from: d */
        public final int f10554d;

        /* renamed from: e */
        public final int f10555e;

        /* renamed from: f */
        public final int f10556f;

        /* renamed from: g */
        public final float f10557g;

        /* renamed from: h */
        public final boolean f10558h;

        /* renamed from: i */
        public final boolean f10559i;

        /* renamed from: j */
        public final int f10560j;

        /* renamed from: k */
        public final int f10561k;

        /* renamed from: l */
        public final int f10562l;

        /* renamed from: m */
        public final boolean f10563m;

        public C2518b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.f10551a = i;
            this.f10552b = i2;
            this.f10553c = i3;
            this.f10554d = i4;
            this.f10555e = i5;
            this.f10556f = i6;
            this.f10557g = f;
            this.f10558h = z;
            this.f10559i = z2;
            this.f10560j = i7;
            this.f10561k = i8;
            this.f10562l = i9;
            this.f10563m = z3;
        }
    }

    /* renamed from: a */
    public static void m18269a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: b */
    public static void m18268b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= position) {
                byteBuffer.clear();
                return;
            }
            int i4 = byteBuffer.get(i) & 255;
            if (i2 == 3) {
                if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                    ByteBuffer duplicate = byteBuffer.duplicate();
                    duplicate.position(i - 3);
                    duplicate.limit(position);
                    byteBuffer.position(0);
                    byteBuffer.put(duplicate);
                    return;
                }
            } else if (i4 == 0) {
                i2++;
            }
            if (i4 != 0) {
                i2 = 0;
            }
            i = i3;
        }
    }

    /* renamed from: c */
    public static int m18267c(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        C2469f.m18566f(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m18269a(zArr);
            return i - 3;
        } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m18269a(zArr);
            return i - 2;
        } else if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            m18269a(zArr);
            return i - 1;
        } else {
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                if ((bArr[i5] & 254) == 0) {
                    int i6 = i5 - 2;
                    if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                        m18269a(zArr);
                        return i6;
                    }
                    i5 -= 2;
                }
                i5 += 3;
            }
            zArr[0] = i3 <= 2 ? !(i3 != 2 ? !zArr[1] || bArr[i4] != 1 : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
            zArr[1] = i3 <= 1 ? !(!zArr[2] || bArr[i4] != 0) : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
            if (bArr[i4] == 0) {
                z = true;
            }
            zArr[2] = z;
            return i2;
        }
    }

    /* renamed from: d */
    private static int m18266d(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: e */
    public static int m18265e(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* renamed from: f */
    public static int m18264f(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: g */
    public static boolean m18263g(String str, byte b) {
        if (!"video/avc".equals(str) || (b & 31) != 6) {
            return "video/hevc".equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: h */
    public static C2517a m18262h(byte[] bArr, int i, int i2) {
        C2463c0 c2463c0 = new C2463c0(bArr, i, i2);
        c2463c0.m18577l(8);
        int m18581h = c2463c0.m18581h();
        int m18581h2 = c2463c0.m18581h();
        c2463c0.m18578k();
        return new C2517a(m18581h, m18581h2, c2463c0.m18585d());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0149  */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean, int] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2518b m18261i(byte[] bArr, int i, int i2) {
        int m18581h;
        boolean m18585d;
        int i3;
        boolean z;
        ?? m18585d2;
        float f;
        int m18584e;
        int i4;
        int i5;
        int i6;
        C2463c0 c2463c0 = new C2463c0(bArr, i, i2);
        c2463c0.m18577l(8);
        int m18584e2 = c2463c0.m18584e(8);
        int m18584e3 = c2463c0.m18584e(8);
        int m18584e4 = c2463c0.m18584e(8);
        int m18581h2 = c2463c0.m18581h();
        int i7 = 1;
        if (m18584e2 == 100 || m18584e2 == 110 || m18584e2 == 122 || m18584e2 == 244 || m18584e2 == 44 || m18584e2 == 83 || m18584e2 == 86 || m18584e2 == 118 || m18584e2 == 128 || m18584e2 == 138) {
            m18581h = c2463c0.m18581h();
            m18585d = m18581h == 3 ? c2463c0.m18585d() : false;
            c2463c0.m18581h();
            c2463c0.m18581h();
            c2463c0.m18578k();
            if (c2463c0.m18585d()) {
                int i8 = m18581h != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (c2463c0.m18585d()) {
                        m18260j(c2463c0, i9 < 6 ? 16 : 64);
                    }
                    i9++;
                }
            }
        } else {
            m18581h = 1;
            m18585d = false;
        }
        int m18581h3 = c2463c0.m18581h() + 4;
        int m18581h4 = c2463c0.m18581h();
        if (m18581h4 == 0) {
            i3 = c2463c0.m18581h() + 4;
        } else if (m18581h4 == 1) {
            boolean m18585d3 = c2463c0.m18585d();
            c2463c0.m18582g();
            c2463c0.m18582g();
            long m18581h5 = c2463c0.m18581h();
            for (int i10 = 0; i10 < m18581h5; i10++) {
                c2463c0.m18581h();
            }
            z = m18585d3;
            i3 = 0;
            c2463c0.m18581h();
            c2463c0.m18578k();
            int m18581h6 = c2463c0.m18581h() + 1;
            m18585d2 = c2463c0.m18585d();
            int m18581h7 = (2 - (m18585d2 == true ? 1 : 0)) * (c2463c0.m18581h() + 1);
            if (m18585d2 == 0) {
                c2463c0.m18578k();
            }
            c2463c0.m18578k();
            int i11 = m18581h6 * 16;
            int i12 = m18581h7 * 16;
            if (c2463c0.m18585d()) {
                int m18581h8 = c2463c0.m18581h();
                int m18581h9 = c2463c0.m18581h();
                int m18581h10 = c2463c0.m18581h();
                int m18581h11 = c2463c0.m18581h();
                if (m18581h == 0) {
                    i6 = 2 - m18585d2;
                } else {
                    if (m18581h == 3) {
                        i4 = 1;
                        i5 = 1;
                    } else {
                        i4 = 1;
                        i5 = 2;
                    }
                    if (m18581h == i4) {
                        i4 = 2;
                    }
                    i6 = (2 - m18585d2) * i4;
                    i7 = i5;
                }
                i11 -= (m18581h8 + m18581h9) * i7;
                i12 -= (m18581h10 + m18581h11) * i6;
            }
            int i13 = i12;
            int i14 = i11;
            float f2 = 1.0f;
            if (c2463c0.m18585d() && c2463c0.m18585d()) {
                m18584e = c2463c0.m18584e(8);
                if (m18584e != 255) {
                    int m18584e5 = c2463c0.m18584e(16);
                    int m18584e6 = c2463c0.m18584e(16);
                    if (m18584e5 != 0 && m18584e6 != 0) {
                        f2 = m18584e5 / m18584e6;
                    }
                    f = f2;
                } else {
                    float[] fArr = f10545b;
                    if (m18584e < fArr.length) {
                        f = fArr[m18584e];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(m18584e);
                        C2509u.m18303h("NalUnitUtil", sb.toString());
                    }
                }
                return new C2518b(m18584e2, m18584e3, m18584e4, m18581h2, i14, i13, f, m18585d, m18585d2, m18581h3, m18581h4, i3, z);
            }
            f = 1.0f;
            return new C2518b(m18584e2, m18584e3, m18584e4, m18581h2, i14, i13, f, m18585d, m18585d2, m18581h3, m18581h4, i3, z);
        } else {
            i3 = 0;
        }
        z = false;
        c2463c0.m18581h();
        c2463c0.m18578k();
        int m18581h62 = c2463c0.m18581h() + 1;
        m18585d2 = c2463c0.m18585d();
        int m18581h72 = (2 - (m18585d2 == true ? 1 : 0)) * (c2463c0.m18581h() + 1);
        if (m18585d2 == 0) {
        }
        c2463c0.m18578k();
        int i112 = m18581h62 * 16;
        int i122 = m18581h72 * 16;
        if (c2463c0.m18585d()) {
        }
        int i132 = i122;
        int i142 = i112;
        float f22 = 1.0f;
        if (c2463c0.m18585d()) {
            m18584e = c2463c0.m18584e(8);
            if (m18584e != 255) {
            }
            return new C2518b(m18584e2, m18584e3, m18584e4, m18581h2, i142, i132, f, m18585d, m18585d2, m18581h3, m18581h4, i3, z);
        }
        f = 1.0f;
        return new C2518b(m18584e2, m18584e3, m18584e4, m18581h2, i142, i132, f, m18585d, m18585d2, m18581h3, m18581h4, i3, z);
    }

    /* renamed from: j */
    private static void m18260j(C2463c0 c2463c0, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((c2463c0.m18582g() + i3) + LogType.UNEXP) % LogType.UNEXP;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }

    /* renamed from: k */
    public static int m18259k(byte[] bArr, int i) {
        int i2;
        synchronized (f10546c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m18266d(bArr, i3, i);
                    if (i3 < i) {
                        int[] iArr = f10547d;
                        if (iArr.length <= i4) {
                            f10547d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f10547d[i4] = i3;
                        i3 += 3;
                        i4++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = f10547d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i10 + 1;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }
}
