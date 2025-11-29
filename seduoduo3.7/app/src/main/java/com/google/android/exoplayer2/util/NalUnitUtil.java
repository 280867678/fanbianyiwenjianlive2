package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class NalUnitUtil {

    /* renamed from: a */
    public static final byte[] f19495a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f19496b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    public static final Object f19497c = new Object();

    /* renamed from: d */
    public static int[] f19498d = new int[10];

    /* loaded from: classes.dex */
    public static final class PpsData {

        /* renamed from: a */
        public final int f19499a;

        /* renamed from: b */
        public final int f19500b;

        /* renamed from: c */
        public final boolean f19501c;

        public PpsData(int i, int i2, boolean z) {
            this.f19499a = i;
            this.f19500b = i2;
            this.f19501c = z;
        }
    }

    /* loaded from: classes.dex */
    public static final class SpsData {

        /* renamed from: a */
        public final int f19502a;

        /* renamed from: b */
        public final int f19503b;

        /* renamed from: c */
        public final int f19504c;

        /* renamed from: d */
        public final int f19505d;

        /* renamed from: e */
        public final int f19506e;

        /* renamed from: f */
        public final int f19507f;

        /* renamed from: g */
        public final float f19508g;

        /* renamed from: h */
        public final boolean f19509h;

        /* renamed from: i */
        public final boolean f19510i;

        /* renamed from: j */
        public final int f19511j;

        /* renamed from: k */
        public final int f19512k;

        /* renamed from: l */
        public final int f19513l;

        /* renamed from: m */
        public final boolean f19514m;

        public SpsData(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.f19502a = i;
            this.f19503b = i2;
            this.f19504c = i3;
            this.f19505d = i4;
            this.f19506e = i5;
            this.f19507f = i6;
            this.f19508g = f;
            this.f19509h = z;
            this.f19510i = z2;
            this.f19511j = i7;
            this.f19512k = i8;
            this.f19513l = i9;
            this.f19514m = z3;
        }
    }

    /* renamed from: a */
    public static void m25560a(ByteBuffer byteBuffer) {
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

    /* renamed from: b */
    public static int m25555b(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* renamed from: c */
    public static int m25553c(byte[] bArr, int i) {
        int i2;
        synchronized (f19497c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    i3 = m25558a(bArr, i3, i);
                    if (i3 < i) {
                        if (f19498d.length <= i4) {
                            f19498d = Arrays.copyOf(f19498d, f19498d.length * 2);
                        }
                        i4++;
                        f19498d[i4] = i3;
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
                int i8 = f19498d[i7] - i6;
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
    public static PpsData m25554b(byte[] bArr, int i, int i2) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i, i2);
        parsableNalUnitBitArray.m25469d(8);
        int f = parsableNalUnitBitArray.m25467f();
        int f2 = parsableNalUnitBitArray.m25467f();
        parsableNalUnitBitArray.m25466g();
        return new PpsData(f, f2, parsableNalUnitBitArray.m25472c());
    }

    /* renamed from: a */
    public static boolean m25561a(@Nullable String str, byte b) {
        if (!"video/avc".equals(str) || (b & 31) != 6) {
            return "video/hevc".equals(str) && ((b & 126) >> 1) == 39;
        }
        return true;
    }

    /* renamed from: a */
    public static int m25559a(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    /* renamed from: a */
    public static int m25557a(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        Assertions.m25710b(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m25556a(zArr);
            return i - 3;
        } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m25556a(zArr);
            return i - 2;
        } else if (i3 <= 2 || !zArr[2] || bArr[i] != 0 || bArr[i + 1] != 1) {
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                if ((bArr[i5] & 254) == 0) {
                    int i6 = i5 - 2;
                    if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                        m25556a(zArr);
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
        } else {
            m25556a(zArr);
            return i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean, int] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.NalUnitUtil.SpsData m25552c(byte[] r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.NalUnitUtil.m25552c(byte[], int, int):com.google.android.exoplayer2.util.NalUnitUtil$SpsData");
    }

    /* renamed from: a */
    public static void m25556a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: a */
    public static int m25558a(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static void m25562a(ParsableNalUnitBitArray parsableNalUnitBitArray, int i) {
        int i2 = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i; i4++) {
            if (i2 != 0) {
                i2 = ((parsableNalUnitBitArray.m25468e() + i3) + 256) % 256;
            }
            if (i2 != 0) {
                i3 = i2;
            }
        }
    }
}
