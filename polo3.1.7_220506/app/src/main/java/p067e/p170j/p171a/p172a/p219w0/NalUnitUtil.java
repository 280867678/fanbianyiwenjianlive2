package p067e.p170j.p171a.p172a.p219w0;

import com.flurry.android.Constants;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: e.j.a.a.w0.s */
/* loaded from: classes.dex */
public final class NalUnitUtil {

    /* renamed from: a */
    public static final byte[] f16450a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f16451b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    public static final Object f16452c = new Object();

    /* renamed from: d */
    public static int[] f16453d = new int[10];

    /* compiled from: NalUnitUtil.java */
    /* renamed from: e.j.a.a.w0.s$a */
    /* loaded from: classes.dex */
    public static final class C4648a {

        /* renamed from: a */
        public final int f16454a;

        /* renamed from: b */
        public final int f16455b;

        /* renamed from: c */
        public final boolean f16456c;

        public C4648a(int i, int i2, boolean z) {
            this.f16454a = i;
            this.f16455b = i2;
            this.f16456c = z;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* renamed from: e.j.a.a.w0.s$b */
    /* loaded from: classes.dex */
    public static final class C4649b {

        /* renamed from: a */
        public final int f16457a;

        /* renamed from: b */
        public final int f16458b;

        /* renamed from: c */
        public final int f16459c;

        /* renamed from: d */
        public final int f16460d;

        /* renamed from: e */
        public final int f16461e;

        /* renamed from: f */
        public final int f16462f;

        /* renamed from: g */
        public final float f16463g;

        /* renamed from: h */
        public final boolean f16464h;

        /* renamed from: i */
        public final boolean f16465i;

        /* renamed from: j */
        public final int f16466j;

        /* renamed from: k */
        public final int f16467k;

        /* renamed from: l */
        public final int f16468l;

        /* renamed from: m */
        public final boolean f16469m;

        public C4649b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.f16457a = i;
            this.f16458b = i2;
            this.f16459c = i3;
            this.f16460d = i4;
            this.f16461e = i5;
            this.f16462f = i6;
            this.f16463g = f;
            this.f16464h = z;
            this.f16465i = z2;
            this.f16466j = i7;
            this.f16467k = i8;
            this.f16468l = i9;
            this.f16469m = z3;
        }
    }

    /* renamed from: a */
    public static void m6159a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < position) {
                int i4 = byteBuffer.get(i) & Constants.UNKNOWN;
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
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    /* renamed from: b */
    public static int m6154b(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: c */
    public static int m6152c(byte[] bArr, int i) {
        int i2;
        synchronized (f16452c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m6157a(bArr, i3, i);
                    if (i3 < i) {
                        if (f16453d.length <= i4) {
                            f16453d = Arrays.copyOf(f16453d, f16453d.length * 2);
                        }
                        i4++;
                        f16453d[i4] = i3;
                        i3 += 3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = f16453d[i7] - i6;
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

    /* renamed from: b */
    public static C4648a m6153b(byte[] bArr, int i, int i2) {
        ParsableNalUnitBitArray wVar = new ParsableNalUnitBitArray(bArr, i, i2);
        wVar.m6084d(8);
        int f = wVar.m6082f();
        int f2 = wVar.m6082f();
        wVar.m6081g();
        return new C4648a(f, f2, wVar.m6087c());
    }

    /* renamed from: a */
    public static boolean m6160a(String str, byte b) {
        if (!"video/avc".equals(str) || (b & 31) != 6) {
            return "video/hevc".equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: a */
    public static int m6158a(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0097, code lost:
        r8 = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m6156a(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        Assertions.m6341b(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr != null) {
            if (zArr[0]) {
                m6155a(zArr);
                return i - 3;
            } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
                m6155a(zArr);
                return i - 2;
            } else if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
                m6155a(zArr);
                return i - 1;
            }
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            if ((bArr[i5] & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                    if (zArr != null) {
                        m6155a(zArr);
                    }
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        if (zArr != null) {
            boolean z2 = i3 > 2 ? false : false;
            zArr[0] = z2;
            zArr[1] = i3 <= 1 ? !(!zArr[2] || bArr[i4] != 0) : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
            if (bArr[i4] == 0) {
                z = true;
            }
            zArr[2] = z;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean, int] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4649b m6151c(byte[] bArr, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        ?? c;
        int b;
        int i5;
        int i6;
        ParsableNalUnitBitArray wVar = new ParsableNalUnitBitArray(bArr, i, i2);
        wVar.m6084d(8);
        int b2 = wVar.m6088b(8);
        int b3 = wVar.m6088b(8);
        int b4 = wVar.m6088b(8);
        int f = wVar.m6082f();
        int i7 = 1;
        if (b2 == 100 || b2 == 110 || b2 == 122 || b2 == 244 || b2 == 44 || b2 == 83 || b2 == 86 || b2 == 118 || b2 == 128 || b2 == 138) {
            i3 = wVar.m6082f();
            z = i3 == 3 ? wVar.m6087c() : false;
            wVar.m6082f();
            wVar.m6082f();
            wVar.m6081g();
            if (wVar.m6087c()) {
                int i8 = i3 != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (wVar.m6087c()) {
                        m6161a(wVar, i9 < 6 ? 16 : 64);
                    }
                    i9++;
                }
            }
        } else {
            i3 = 1;
            z = false;
        }
        int f2 = wVar.m6082f() + 4;
        int f3 = wVar.m6082f();
        if (f3 == 0) {
            i4 = wVar.m6082f() + 4;
        } else if (f3 == 1) {
            boolean c2 = wVar.m6087c();
            wVar.m6083e();
            wVar.m6083e();
            long f4 = wVar.m6082f();
            for (int i10 = 0; i10 < f4; i10++) {
                wVar.m6082f();
            }
            z2 = c2;
            i4 = 0;
            wVar.m6082f();
            wVar.m6081g();
            int f5 = wVar.m6082f() + 1;
            c = wVar.m6087c();
            int f6 = (2 - (c == true ? 1 : 0)) * (wVar.m6082f() + 1);
            if (c == 0) {
                wVar.m6081g();
            }
            wVar.m6081g();
            int i11 = f5 * 16;
            int i12 = f6 * 16;
            if (wVar.m6087c()) {
                int f7 = wVar.m6082f();
                int f8 = wVar.m6082f();
                int f9 = wVar.m6082f();
                int f10 = wVar.m6082f();
                if (i3 == 0) {
                    i5 = 2 - c;
                    i6 = 1;
                } else {
                    i6 = i3 == 3 ? 1 : 2;
                    if (i3 == 1) {
                        i7 = 2;
                    }
                    i5 = i7 * (2 - c);
                }
                i11 -= (f7 + f8) * i6;
                i12 -= (f9 + f10) * i5;
            }
            float f11 = 1.0f;
            if (wVar.m6087c() && wVar.m6087c()) {
                b = wVar.m6088b(8);
                if (b != 255) {
                    int b5 = wVar.m6088b(16);
                    int b6 = wVar.m6088b(16);
                    if (!(b5 == 0 || b6 == 0)) {
                        f11 = b5 / b6;
                    }
                } else {
                    float[] fArr = f16451b;
                    if (b < fArr.length) {
                        f11 = fArr[b];
                    } else {
                        C4646o.m6182d("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + b);
                    }
                }
                return new C4649b(b2, b3, b4, f, i11, i12, f11, z, c, f2, f3, i4, z2);
            }
            f11 = 1.0f;
            return new C4649b(b2, b3, b4, f, i11, i12, f11, z, c, f2, f3, i4, z2);
        } else {
            i4 = 0;
        }
        z2 = false;
        wVar.m6082f();
        wVar.m6081g();
        int f52 = wVar.m6082f() + 1;
        c = wVar.m6087c();
        int f62 = (2 - (c == true ? 1 : 0)) * (wVar.m6082f() + 1);
        if (c == 0) {
        }
        wVar.m6081g();
        int i112 = f52 * 16;
        int i122 = f62 * 16;
        if (wVar.m6087c()) {
        }
        float f112 = 1.0f;
        if (wVar.m6087c()) {
            b = wVar.m6088b(8);
            if (b != 255) {
            }
            return new C4649b(b2, b3, b4, f, i112, i122, f112, z, c, f2, f3, i4, z2);
        }
        f112 = 1.0f;
        return new C4649b(b2, b3, b4, f, i112, i122, f112, z, c, f2, f3, i4, z2);
    }

    /* renamed from: a */
    public static void m6155a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: a */
    public static int m6157a(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static void m6161a(ParsableNalUnitBitArray wVar, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((wVar.m6083e() + i3) + 256) % 256;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }
}
