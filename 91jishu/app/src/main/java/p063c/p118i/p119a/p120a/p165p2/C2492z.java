package p063c.p118i.p119a.p120a.p165p2;

import com.p380uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: c.i.a.a.p2.z */
/* loaded from: classes.dex */
public final class C2492z {

    /* renamed from: a */
    public static final byte[] f10516a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f10517b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    private static final Object f10518c = new Object();

    /* renamed from: d */
    private static int[] f10519d = new int[10];

    /* renamed from: c.i.a.a.p2.z$a */
    /* loaded from: classes.dex */
    public static final class C2493a {

        /* renamed from: a */
        public final int f10520a;

        /* renamed from: b */
        public final int f10521b;

        /* renamed from: c */
        public final boolean f10522c;

        public C2493a(int i, int i2, boolean z) {
            this.f10520a = i;
            this.f10521b = i2;
            this.f10522c = z;
        }
    }

    /* renamed from: c.i.a.a.p2.z$b */
    /* loaded from: classes.dex */
    public static final class C2494b {

        /* renamed from: a */
        public final int f10523a;

        /* renamed from: b */
        public final int f10524b;

        /* renamed from: c */
        public final int f10525c;

        /* renamed from: d */
        public final int f10526d;

        /* renamed from: e */
        public final int f10527e;

        /* renamed from: f */
        public final int f10528f;

        /* renamed from: g */
        public final float f10529g;

        /* renamed from: h */
        public final boolean f10530h;

        /* renamed from: i */
        public final boolean f10531i;

        /* renamed from: j */
        public final int f10532j;

        /* renamed from: k */
        public final int f10533k;

        /* renamed from: l */
        public final int f10534l;

        /* renamed from: m */
        public final boolean f10535m;

        public C2494b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.f10523a = i;
            this.f10524b = i2;
            this.f10525c = i3;
            this.f10526d = i4;
            this.f10527e = i5;
            this.f10528f = i6;
            this.f10529g = f;
            this.f10530h = z;
            this.f10531i = z2;
            this.f10532j = i7;
            this.f10533k = i8;
            this.f10534l = i9;
            this.f10535m = z3;
        }
    }

    /* renamed from: a */
    public static void m17262a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: b */
    public static void m17261b(ByteBuffer byteBuffer) {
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
    public static int m17260c(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        C2445f.m17559f(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m17262a(zArr);
            return i - 3;
        } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m17262a(zArr);
            return i - 2;
        } else if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            m17262a(zArr);
            return i - 1;
        } else {
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                if ((bArr[i5] & 254) == 0) {
                    int i6 = i5 - 2;
                    if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                        m17262a(zArr);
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
    private static int m17259d(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: e */
    public static int m17258e(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* renamed from: f */
    public static int m17257f(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: g */
    public static boolean m17256g(String str, byte b) {
        if (!"video/avc".equals(str) || (b & 31) != 6) {
            return "video/hevc".equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: h */
    public static C2493a m17255h(byte[] bArr, int i, int i2) {
        C2439c0 c2439c0 = new C2439c0(bArr, i, i2);
        c2439c0.m17570l(8);
        int m17574h = c2439c0.m17574h();
        int m17574h2 = c2439c0.m17574h();
        c2439c0.m17571k();
        return new C2493a(m17574h, m17574h2, c2439c0.m17578d());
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
    public static C2494b m17254i(byte[] bArr, int i, int i2) {
        int m17574h;
        boolean m17578d;
        int i3;
        boolean z;
        ?? m17578d2;
        float f;
        int m17577e;
        int i4;
        int i5;
        int i6;
        C2439c0 c2439c0 = new C2439c0(bArr, i, i2);
        c2439c0.m17570l(8);
        int m17577e2 = c2439c0.m17577e(8);
        int m17577e3 = c2439c0.m17577e(8);
        int m17577e4 = c2439c0.m17577e(8);
        int m17574h2 = c2439c0.m17574h();
        int i7 = 1;
        if (m17577e2 == 100 || m17577e2 == 110 || m17577e2 == 122 || m17577e2 == 244 || m17577e2 == 44 || m17577e2 == 83 || m17577e2 == 86 || m17577e2 == 118 || m17577e2 == 128 || m17577e2 == 138) {
            m17574h = c2439c0.m17574h();
            m17578d = m17574h == 3 ? c2439c0.m17578d() : false;
            c2439c0.m17574h();
            c2439c0.m17574h();
            c2439c0.m17571k();
            if (c2439c0.m17578d()) {
                int i8 = m17574h != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (c2439c0.m17578d()) {
                        m17253j(c2439c0, i9 < 6 ? 16 : 64);
                    }
                    i9++;
                }
            }
        } else {
            m17574h = 1;
            m17578d = false;
        }
        int m17574h3 = c2439c0.m17574h() + 4;
        int m17574h4 = c2439c0.m17574h();
        if (m17574h4 == 0) {
            i3 = c2439c0.m17574h() + 4;
        } else if (m17574h4 == 1) {
            boolean m17578d3 = c2439c0.m17578d();
            c2439c0.m17575g();
            c2439c0.m17575g();
            long m17574h5 = c2439c0.m17574h();
            for (int i10 = 0; i10 < m17574h5; i10++) {
                c2439c0.m17574h();
            }
            z = m17578d3;
            i3 = 0;
            c2439c0.m17574h();
            c2439c0.m17571k();
            int m17574h6 = c2439c0.m17574h() + 1;
            m17578d2 = c2439c0.m17578d();
            int m17574h7 = (2 - (m17578d2 == true ? 1 : 0)) * (c2439c0.m17574h() + 1);
            if (m17578d2 == 0) {
                c2439c0.m17571k();
            }
            c2439c0.m17571k();
            int i11 = m17574h6 * 16;
            int i12 = m17574h7 * 16;
            if (c2439c0.m17578d()) {
                int m17574h8 = c2439c0.m17574h();
                int m17574h9 = c2439c0.m17574h();
                int m17574h10 = c2439c0.m17574h();
                int m17574h11 = c2439c0.m17574h();
                if (m17574h == 0) {
                    i6 = 2 - m17578d2;
                } else {
                    if (m17574h == 3) {
                        i4 = 1;
                        i5 = 1;
                    } else {
                        i4 = 1;
                        i5 = 2;
                    }
                    if (m17574h == i4) {
                        i4 = 2;
                    }
                    i6 = (2 - m17578d2) * i4;
                    i7 = i5;
                }
                i11 -= (m17574h8 + m17574h9) * i7;
                i12 -= (m17574h10 + m17574h11) * i6;
            }
            int i13 = i12;
            int i14 = i11;
            float f2 = 1.0f;
            if (c2439c0.m17578d() && c2439c0.m17578d()) {
                m17577e = c2439c0.m17577e(8);
                if (m17577e != 255) {
                    int m17577e5 = c2439c0.m17577e(16);
                    int m17577e6 = c2439c0.m17577e(16);
                    if (m17577e5 != 0 && m17577e6 != 0) {
                        f2 = m17577e5 / m17577e6;
                    }
                    f = f2;
                } else {
                    float[] fArr = f10517b;
                    if (m17577e < fArr.length) {
                        f = fArr[m17577e];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(m17577e);
                        C2485u.m17296h("NalUnitUtil", sb.toString());
                    }
                }
                return new C2494b(m17577e2, m17577e3, m17577e4, m17574h2, i14, i13, f, m17578d, m17578d2, m17574h3, m17574h4, i3, z);
            }
            f = 1.0f;
            return new C2494b(m17577e2, m17577e3, m17577e4, m17574h2, i14, i13, f, m17578d, m17578d2, m17574h3, m17574h4, i3, z);
        } else {
            i3 = 0;
        }
        z = false;
        c2439c0.m17574h();
        c2439c0.m17571k();
        int m17574h62 = c2439c0.m17574h() + 1;
        m17578d2 = c2439c0.m17578d();
        int m17574h72 = (2 - (m17578d2 == true ? 1 : 0)) * (c2439c0.m17574h() + 1);
        if (m17578d2 == 0) {
        }
        c2439c0.m17571k();
        int i112 = m17574h62 * 16;
        int i122 = m17574h72 * 16;
        if (c2439c0.m17578d()) {
        }
        int i132 = i122;
        int i142 = i112;
        float f22 = 1.0f;
        if (c2439c0.m17578d()) {
            m17577e = c2439c0.m17577e(8);
            if (m17577e != 255) {
            }
            return new C2494b(m17577e2, m17577e3, m17577e4, m17574h2, i142, i132, f, m17578d, m17578d2, m17574h3, m17574h4, i3, z);
        }
        f = 1.0f;
        return new C2494b(m17577e2, m17577e3, m17577e4, m17574h2, i142, i132, f, m17578d, m17578d2, m17574h3, m17574h4, i3, z);
    }

    /* renamed from: j */
    private static void m17253j(C2439c0 c2439c0, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((c2439c0.m17575g() + i3) + LogType.UNEXP) % LogType.UNEXP;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }

    /* renamed from: k */
    public static int m17252k(byte[] bArr, int i) {
        int i2;
        synchronized (f10518c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m17259d(bArr, i3, i);
                    if (i3 < i) {
                        int[] iArr = f10519d;
                        if (iArr.length <= i4) {
                            f10519d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f10519d[i4] = i3;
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
                int i8 = f10519d[i7] - i6;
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
