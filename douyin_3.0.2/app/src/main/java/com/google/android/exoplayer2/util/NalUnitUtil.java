package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.o */
/* loaded from: classes.dex */
public final class NalUnitUtil {

    /* renamed from: b */
    public static final int f18457b = 255;

    /* renamed from: d */
    private static final String f18459d = "NalUnitUtil";

    /* renamed from: e */
    private static final int f18460e = 6;

    /* renamed from: f */
    private static final int f18461f = 7;

    /* renamed from: g */
    private static final int f18462g = 39;

    /* renamed from: a */
    public static final byte[] f18456a = {0, 0, 0, 1};

    /* renamed from: c */
    public static final float[] f18458c = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: h */
    private static final Object f18463h = new Object();

    /* renamed from: i */
    private static int[] f18464i = new int[10];

    /* compiled from: NalUnitUtil.java */
    /* renamed from: com.google.android.exoplayer2.util.o$b */
    /* loaded from: classes.dex */
    public static final class C2499b {

        /* renamed from: a */
        public final int f18468a;

        /* renamed from: b */
        public final int f18469b;

        /* renamed from: c */
        public final int f18470c;

        /* renamed from: d */
        public final float f18471d;

        /* renamed from: e */
        public final boolean f18472e;

        /* renamed from: f */
        public final boolean f18473f;

        /* renamed from: g */
        public final int f18474g;

        /* renamed from: h */
        public final int f18475h;

        /* renamed from: i */
        public final int f18476i;

        /* renamed from: j */
        public final boolean f18477j;

        public C2499b(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.f18468a = i;
            this.f18469b = i2;
            this.f18470c = i3;
            this.f18471d = f;
            this.f18472e = z;
            this.f18473f = z2;
            this.f18474g = i4;
            this.f18475h = i5;
            this.f18476i = i6;
            this.f18477j = z3;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* renamed from: com.google.android.exoplayer2.util.o$a */
    /* loaded from: classes.dex */
    public static final class C2498a {

        /* renamed from: a */
        public final int f18465a;

        /* renamed from: b */
        public final int f18466b;

        /* renamed from: c */
        public final boolean f18467c;

        public C2498a(int i, int i2, boolean z) {
            this.f18465a = i;
            this.f18466b = i2;
            this.f18467c = z;
        }
    }

    /* renamed from: a */
    public static int m20231a(byte[] bArr, int i) {
        int i2;
        synchronized (f18463h) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m20224c(bArr, i3, i);
                    if (i3 < i) {
                        if (f18464i.length <= i4) {
                            f18464i = Arrays.copyOf(f18464i, f18464i.length * 2);
                        }
                        i4++;
                        f18464i[i4] = i3;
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
                int i8 = f18464i[i7] - i6;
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

    /* renamed from: a */
    public static void m20232a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < position) {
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
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    /* renamed from: a */
    public static boolean m20233a(String str, byte b) {
        if (!MimeTypes.f18434h.equals(str) || (b & 31) != 6) {
            return MimeTypes.f18435i.equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: b */
    public static int m20227b(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: c */
    public static int m20225c(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [int, boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.NalUnitUtil.C2499b m20230a(byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.NalUnitUtil.m20230a(byte[], int, int):com.google.android.exoplayer2.util.o$b");
    }

    /* renamed from: b */
    public static C2498a m20226b(byte[] bArr, int i, int i2) {
        ParsableNalUnitBitArray rVar = new ParsableNalUnitBitArray(bArr, i, i2);
        rVar.m20162a(8);
        int d = rVar.m20156d();
        int d2 = rVar.m20156d();
        rVar.m20163a();
        return new C2498a(d, d2, rVar.m20160b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0097, code lost:
        r8 = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m20229a(byte[] r7, int r8, int r9, boolean[] r10) {
        /*
            Method dump skipped, instructions count: 188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.NalUnitUtil.m20229a(byte[], int, int, boolean[]):int");
    }

    /* renamed from: a */
    public static void m20228a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: c */
    private static int m20224c(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    private static void m20234a(ParsableNalUnitBitArray rVar, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((rVar.m20154e() + i3) + 256) % 256;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }

    private NalUnitUtil() {
    }
}
