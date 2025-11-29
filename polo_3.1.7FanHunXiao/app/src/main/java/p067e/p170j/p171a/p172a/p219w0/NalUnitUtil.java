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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m6156a(byte[] r7, int r8, int r9, boolean[] r10) {
        /*
            Method dump skipped, instructions count: 188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p219w0.NalUnitUtil.m6156a(byte[], int, int, boolean[]):int");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p067e.p170j.p171a.p172a.p219w0.NalUnitUtil.C4649b m6151c(byte[] r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p219w0.NalUnitUtil.m6151c(byte[], int, int):e.j.a.a.w0.s$b");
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
