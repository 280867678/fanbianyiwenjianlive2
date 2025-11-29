package p063c.p118i.p119a.p120a.p165p2;

import com.p381uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: c.i.a.a.p2.z */
/* loaded from: classes.dex */
public final class C2474z {

    /* renamed from: a */
    public static final byte[] f10510a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f10511b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    private static final Object f10512c = new Object();

    /* renamed from: d */
    private static int[] f10513d = new int[10];

    /* renamed from: c.i.a.a.p2.z$a */
    /* loaded from: classes.dex */
    public static final class C2475a {

        /* renamed from: a */
        public final int f10514a;

        /* renamed from: b */
        public final int f10515b;

        /* renamed from: c */
        public final boolean f10516c;

        public C2475a(int i, int i2, boolean z) {
            this.f10514a = i;
            this.f10515b = i2;
            this.f10516c = z;
        }
    }

    /* renamed from: c.i.a.a.p2.z$b */
    /* loaded from: classes.dex */
    public static final class C2476b {

        /* renamed from: a */
        public final int f10517a;

        /* renamed from: b */
        public final int f10518b;

        /* renamed from: c */
        public final int f10519c;

        /* renamed from: d */
        public final int f10520d;

        /* renamed from: e */
        public final int f10521e;

        /* renamed from: f */
        public final int f10522f;

        /* renamed from: g */
        public final float f10523g;

        /* renamed from: h */
        public final boolean f10524h;

        /* renamed from: i */
        public final boolean f10525i;

        /* renamed from: j */
        public final int f10526j;

        /* renamed from: k */
        public final int f10527k;

        /* renamed from: l */
        public final int f10528l;

        /* renamed from: m */
        public final boolean f10529m;

        public C2476b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.f10517a = i;
            this.f10518b = i2;
            this.f10519c = i3;
            this.f10520d = i4;
            this.f10521e = i5;
            this.f10522f = i6;
            this.f10523g = f;
            this.f10524h = z;
            this.f10525i = z2;
            this.f10526j = i7;
            this.f10527k = i8;
            this.f10528l = i9;
            this.f10529m = z3;
        }
    }

    /* renamed from: a */
    public static void m12088a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: b */
    public static void m12089b(ByteBuffer byteBuffer) {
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
    public static int m12090c(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        C2427f.m11767f(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m12088a(zArr);
            return i - 3;
        } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m12088a(zArr);
            return i - 2;
        } else if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            m12088a(zArr);
            return i - 1;
        } else {
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                if ((bArr[i5] & 254) == 0) {
                    int i6 = i5 - 2;
                    if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                        m12088a(zArr);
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
    private static int m12091d(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: e */
    public static int m12092e(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* renamed from: f */
    public static int m12093f(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: g */
    public static boolean m12094g(String str, byte b) {
        if (!"video/avc".equals(str) || (b & 31) != 6) {
            return "video/hevc".equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: h */
    public static C2475a m12095h(byte[] bArr, int i, int i2) {
        C2421c0 c2421c0 = new C2421c0(bArr, i, i2);
        c2421c0.mo8902l(8);
        int mo8899h = c2421c0.mo8899h();
        int mo8899h2 = c2421c0.mo8899h();
        c2421c0.mo8901k();
        return new C2475a(mo8899h, mo8899h2, c2421c0.mo8896d());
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
    public static C2476b m12096i(byte[] bArr, int i, int i2) {
        int mo8899h;
        boolean mo8896d;
        int i3;
        boolean z;
        ?? mo8896d2;
        float f;
        int mo8897e;
        int i4;
        int i5;
        int i6;
        C2421c0 c2421c0 = new C2421c0(bArr, i, i2);
        c2421c0.mo8902l(8);
        int mo8897e2 = c2421c0.mo8897e(8);
        int mo8897e3 = c2421c0.mo8897e(8);
        int mo8897e4 = c2421c0.mo8897e(8);
        int mo8899h2 = c2421c0.mo8899h();
        int i7 = 1;
        if (mo8897e2 == 100 || mo8897e2 == 110 || mo8897e2 == 122 || mo8897e2 == 244 || mo8897e2 == 44 || mo8897e2 == 83 || mo8897e2 == 86 || mo8897e2 == 118 || mo8897e2 == 128 || mo8897e2 == 138) {
            mo8899h = c2421c0.mo8899h();
            mo8896d = mo8899h == 3 ? c2421c0.mo8896d() : false;
            c2421c0.mo8899h();
            c2421c0.mo8899h();
            c2421c0.mo8901k();
            if (c2421c0.mo8896d()) {
                int i8 = mo8899h != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (c2421c0.mo8896d()) {
                        m12097j(c2421c0, i9 < 6 ? 16 : 64);
                    }
                    i9++;
                }
            }
        } else {
            mo8899h = 1;
            mo8896d = false;
        }
        int mo8899h3 = c2421c0.mo8899h() + 4;
        int mo8899h4 = c2421c0.mo8899h();
        if (mo8899h4 == 0) {
            i3 = c2421c0.mo8899h() + 4;
        } else if (mo8899h4 == 1) {
            boolean mo8896d3 = c2421c0.mo8896d();
            c2421c0.mo8898g();
            c2421c0.mo8898g();
            long mo8899h5 = c2421c0.mo8899h();
            for (int i10 = 0; i10 < mo8899h5; i10++) {
                c2421c0.mo8899h();
            }
            z = mo8896d3;
            i3 = 0;
            c2421c0.mo8899h();
            c2421c0.mo8901k();
            int mo8899h6 = c2421c0.mo8899h() + 1;
            mo8896d2 = c2421c0.mo8896d();
            int mo8899h7 = (2 - (mo8896d2 == true ? 1 : 0)) * (c2421c0.mo8899h() + 1);
            if (mo8896d2 == 0) {
                c2421c0.mo8901k();
            }
            c2421c0.mo8901k();
            int i11 = mo8899h6 * 16;
            int i12 = mo8899h7 * 16;
            if (c2421c0.mo8896d()) {
                int mo8899h8 = c2421c0.mo8899h();
                int mo8899h9 = c2421c0.mo8899h();
                int mo8899h10 = c2421c0.mo8899h();
                int mo8899h11 = c2421c0.mo8899h();
                if (mo8899h == 0) {
                    i6 = 2 - mo8896d2;
                } else {
                    if (mo8899h == 3) {
                        i4 = 1;
                        i5 = 1;
                    } else {
                        i4 = 1;
                        i5 = 2;
                    }
                    if (mo8899h == i4) {
                        i4 = 2;
                    }
                    i6 = (2 - mo8896d2) * i4;
                    i7 = i5;
                }
                i11 -= (mo8899h8 + mo8899h9) * i7;
                i12 -= (mo8899h10 + mo8899h11) * i6;
            }
            int i13 = i12;
            int i14 = i11;
            float f2 = 1.0f;
            if (c2421c0.mo8896d() && c2421c0.mo8896d()) {
                mo8897e = c2421c0.mo8897e(8);
                if (mo8897e != 255) {
                    int mo8897e5 = c2421c0.mo8897e(16);
                    int mo8897e6 = c2421c0.mo8897e(16);
                    if (mo8897e5 != 0 && mo8897e6 != 0) {
                        f2 = mo8897e5 / mo8897e6;
                    }
                    f = f2;
                } else {
                    float[] fArr = f10511b;
                    if (mo8897e < fArr.length) {
                        f = fArr[mo8897e];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(mo8897e);
                        C2467u.m12054h("NalUnitUtil", sb.toString());
                    }
                }
                return new C2476b(mo8897e2, mo8897e3, mo8897e4, mo8899h2, i14, i13, f, mo8896d, mo8896d2, mo8899h3, mo8899h4, i3, z);
            }
            f = 1.0f;
            return new C2476b(mo8897e2, mo8897e3, mo8897e4, mo8899h2, i14, i13, f, mo8896d, mo8896d2, mo8899h3, mo8899h4, i3, z);
        } else {
            i3 = 0;
        }
        z = false;
        c2421c0.mo8899h();
        c2421c0.mo8901k();
        int mo8899h62 = c2421c0.mo8899h() + 1;
        mo8896d2 = c2421c0.mo8896d();
        int mo8899h72 = (2 - (mo8896d2 == true ? 1 : 0)) * (c2421c0.mo8899h() + 1);
        if (mo8896d2 == 0) {
        }
        c2421c0.mo8901k();
        int i112 = mo8899h62 * 16;
        int i122 = mo8899h72 * 16;
        if (c2421c0.mo8896d()) {
        }
        int i132 = i122;
        int i142 = i112;
        float f22 = 1.0f;
        if (c2421c0.mo8896d()) {
            mo8897e = c2421c0.mo8897e(8);
            if (mo8897e != 255) {
            }
            return new C2476b(mo8897e2, mo8897e3, mo8897e4, mo8899h2, i142, i132, f, mo8896d, mo8896d2, mo8899h3, mo8899h4, i3, z);
        }
        f = 1.0f;
        return new C2476b(mo8897e2, mo8897e3, mo8897e4, mo8899h2, i142, i132, f, mo8896d, mo8896d2, mo8899h3, mo8899h4, i3, z);
    }

    /* renamed from: j */
    private static void m12097j(C2421c0 c2421c0, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((c2421c0.mo8898g() + i3) + LogType.UNEXP) % LogType.UNEXP;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }

    /* renamed from: k */
    public static int m12098k(byte[] bArr, int i) {
        int i2;
        synchronized (f10512c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m12091d(bArr, i3, i);
                    if (i3 < i) {
                        int[] iArr = f10513d;
                        if (iArr.length <= i4) {
                            f10513d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f10513d[i4] = i3;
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
                int i8 = f10513d[i7] - i6;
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
