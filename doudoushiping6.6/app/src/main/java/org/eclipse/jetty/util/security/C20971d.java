package org.eclipse.jetty.util.security;

import com.one.cucumber.entity.event.WatchPreEvent;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.PrintStream;
import java.lang.reflect.Array;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: org.eclipse.jetty.util.security.d */
/* loaded from: classes.dex */
public class C20971d {

    /* renamed from: a */
    private static final byte[] f65364a = {AbstractC20557o.f63714a, 50, 42, 34, 26, 18, 10, 2, 60, 52, 44, 36, 28, WatchPreEvent.NO_CHIOCE, 12, 4, 62, 54, 46, 38, WatchPreEvent.CHIOCE, 22, C16075n.f50005l, 6, 64, 56, 48, 40, AbstractC20557o.f63715b, 24, C16075n.f50007n, 8, 57, 49, 41, 33, 25, 17, 9, 1, AbstractC20557o.f63719f, 51, 43, 35, 27, 19, 11, 3, 61, 53, 45, 37, 29, 21, 13, 5, 63, 55, 47, 39, 31, 23, C16075n.f50006m, 7};

    /* renamed from: b */
    private static final byte[] f65365b = {AbstractC20557o.f63715b, 1, 2, 3, 4, 5, 4, 5, 6, 7, 8, 9, 8, 9, 10, 11, 12, 13, 12, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 17, C16075n.f50007n, 17, 18, 19, WatchPreEvent.NO_CHIOCE, 21, WatchPreEvent.NO_CHIOCE, 21, 22, 23, 24, 25, 24, 25, 26, 27, 28, 29, 28, 29, WatchPreEvent.CHIOCE, 31, AbstractC20557o.f63715b, 1};

    /* renamed from: c */
    private static final byte[] f65366c = {57, 49, 41, 33, 25, 17, 9, 1, AbstractC20557o.f63714a, 50, 42, 34, 26, 18, 10, 2, AbstractC20557o.f63719f, 51, 43, 35, 27, 19, 11, 3, 60, 52, 44, 36, 63, 55, 47, 39, 31, 23, C16075n.f50006m, 7, 62, 54, 46, 38, WatchPreEvent.CHIOCE, 22, C16075n.f50005l, 6, 61, 53, 45, 37, 29, 21, 13, 5, 28, WatchPreEvent.NO_CHIOCE, 12, 4};

    /* renamed from: d */
    private static final byte[] f65367d = {1, 1, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 1};

    /* renamed from: e */
    private static final byte[] f65368e = {9, 18, C16075n.f50005l, 17, 11, 24, 1, 5, 22, 25, 3, 28, C16075n.f50006m, 6, 21, 10, 35, 38, 23, 19, 12, 4, 26, 8, 43, 54, C16075n.f50007n, 7, 27, WatchPreEvent.NO_CHIOCE, 13, 2, 0, 0, 41, 52, 31, 37, 47, 55, 0, 0, WatchPreEvent.CHIOCE, 40, 51, 45, 33, 48, 0, 0, 44, 49, 39, 56, 34, 53, 0, 0, 46, 42, 50, 36, 29, AbstractC20557o.f63715b};

    /* renamed from: f */
    private static final byte[][] f65369f = {new byte[]{C16075n.f50005l, 4, 13, 1, 2, C16075n.f50006m, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7, 0, C16075n.f50006m, 7, 4, C16075n.f50005l, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8, 4, 1, C16075n.f50005l, 8, 13, 6, 2, 11, C16075n.f50006m, 12, 9, 7, 3, 10, 5, 0, C16075n.f50006m, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, C16075n.f50005l, 10, 0, 6, 13}, new byte[]{C16075n.f50006m, 1, 8, C16075n.f50005l, 6, 11, 3, 4, 9, 7, 2, 13, 12, 0, 5, 10, 3, 13, 4, 7, C16075n.f50006m, 2, 8, C16075n.f50005l, 12, 0, 1, 10, 6, 9, 11, 5, 0, C16075n.f50005l, 7, 11, 10, 4, 13, 1, 5, 8, 12, 6, 9, 3, 2, C16075n.f50006m, 13, 8, 10, 1, 3, C16075n.f50006m, 4, 2, 11, 6, 7, 12, 0, 5, C16075n.f50005l, 9}, new byte[]{10, 0, 9, C16075n.f50005l, 6, 3, C16075n.f50006m, 5, 1, 13, 12, 7, 11, 4, 2, 8, 13, 7, 0, 9, 3, 4, 6, 10, 2, 8, 5, C16075n.f50005l, 12, 11, C16075n.f50006m, 1, 13, 6, 4, 9, 8, C16075n.f50006m, 3, 0, 11, 1, 2, 12, 5, 10, C16075n.f50005l, 7, 1, 10, 13, 0, 6, 9, 8, 7, 4, C16075n.f50006m, C16075n.f50005l, 3, 11, 5, 2, 12}, new byte[]{7, 13, C16075n.f50005l, 3, 0, 6, 9, 10, 1, 2, 8, 5, 11, 12, 4, C16075n.f50006m, 13, 8, 11, 5, 6, C16075n.f50006m, 0, 3, 4, 7, 2, 12, 1, 10, C16075n.f50005l, 9, 10, 6, 9, 0, 12, 11, 7, 13, C16075n.f50006m, 1, 3, C16075n.f50005l, 5, 2, 8, 4, 3, C16075n.f50006m, 0, 6, 10, 1, 13, 8, 9, 4, 5, 11, 12, 7, 2, C16075n.f50005l}, new byte[]{2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, C16075n.f50006m, 13, 0, C16075n.f50005l, 9, C16075n.f50005l, 11, 2, 12, 4, 7, 13, 1, 5, 0, C16075n.f50006m, 10, 3, 9, 8, 6, 4, 2, 1, 11, 10, 13, 7, 8, C16075n.f50006m, 9, 12, 5, 6, 3, 0, C16075n.f50005l, 11, 8, 12, 7, 1, C16075n.f50005l, 2, 13, 6, C16075n.f50006m, 0, 9, 10, 4, 5, 3}, new byte[]{12, 1, 10, C16075n.f50006m, 9, 2, 6, 8, 0, 13, 3, 4, C16075n.f50005l, 7, 5, 11, 10, C16075n.f50006m, 4, 2, 7, 12, 9, 5, 6, 1, 13, C16075n.f50005l, 0, 11, 3, 8, 9, C16075n.f50005l, C16075n.f50006m, 5, 2, 8, 12, 3, 7, 0, 4, 10, 1, 13, 11, 6, 4, 3, 2, 12, 9, 5, C16075n.f50006m, 10, 11, C16075n.f50005l, 1, 7, 6, 0, 8, 13}, new byte[]{4, 11, 2, C16075n.f50005l, C16075n.f50006m, 0, 8, 13, 3, 12, 9, 7, 5, 10, 6, 1, 13, 0, 11, 7, 4, 9, 1, 10, C16075n.f50005l, 3, 5, 12, 2, C16075n.f50006m, 8, 6, 1, 4, 11, 13, 12, 3, 7, C16075n.f50005l, 10, C16075n.f50006m, 6, 8, 0, 5, 9, 2, 6, 11, 13, 8, 1, 4, 10, 7, 9, 5, 0, C16075n.f50006m, C16075n.f50005l, 2, 3, 12}, new byte[]{13, 2, 8, 4, 6, C16075n.f50006m, 11, 1, 10, 9, 3, C16075n.f50005l, 5, 0, 12, 7, 1, C16075n.f50006m, 13, 8, 10, 3, 7, 4, 12, 5, 6, 11, 0, C16075n.f50005l, 9, 2, 7, 11, 4, 1, 9, 12, C16075n.f50005l, 2, 0, 6, 10, 13, C16075n.f50006m, 3, 5, 8, 2, 1, C16075n.f50005l, 7, 4, 10, 8, 13, C16075n.f50006m, 12, 9, 0, 3, 5, 6, 11}};

    /* renamed from: g */
    private static final byte[] f65370g = {C16075n.f50007n, 7, WatchPreEvent.NO_CHIOCE, 21, 29, 12, 28, 17, 1, C16075n.f50006m, 23, 26, 5, 18, 31, 10, 2, 8, 24, C16075n.f50005l, AbstractC20557o.f63715b, 27, 3, 9, 19, 13, WatchPreEvent.CHIOCE, 6, 22, 11, 4, 25};

    /* renamed from: h */
    private static final byte[] f65371h = {1, 2, 3, 4, 17, 18, 19, WatchPreEvent.NO_CHIOCE, 5, 6, 7, 8, 21, 22, 23, 24, 9, 10, 11, 12, 25, 26, 27, 28, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 29, WatchPreEvent.CHIOCE, 31, AbstractC20557o.f63715b, 33, 34, 35, 36, 49, 50, 51, 52, 37, 38, 39, 40, 53, 54, 55, 56, 41, 42, 43, 44, 57, AbstractC20557o.f63714a, AbstractC20557o.f63719f, 60, 45, 46, 47, 48, 61, 62, 63, 64};

    /* renamed from: i */
    private static final byte[] f65372i = {46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: j */
    private static final byte[] f65373j = new byte[128];

    /* renamed from: k */
    private static final long[][] f65374k = (long[][]) Array.newInstance(long.class, 16, 16);

    /* renamed from: l */
    private static final long[][][] f65375l = (long[][][]) Array.newInstance(long.class, 2, 16, 16);

    /* renamed from: m */
    private static final long[][] f65376m = (long[][]) Array.newInstance(long.class, 8, 16);

    /* renamed from: n */
    private static final long[][] f65377n = (long[][]) Array.newInstance(long.class, 8, 64);

    /* renamed from: o */
    private static final long[][] f65378o = (long[][]) Array.newInstance(long.class, 16, 16);

    /* renamed from: a */
    private static int m2989a(int i) {
        return ((i >> 16) & 252) | ((i << 26) & (-67108864)) | ((i << 12) & 16515072) | ((i >> 2) & 64512);
    }

    /* renamed from: a */
    private static long m2987a(long j) {
        return ((j >> 16) & 1082331758844L) | ((j << 26) & (-288230371923853312L)) | ((j << 12) & 70931694147600384L) | ((j >> 2) & 277076930264064L);
    }

    static {
        int i = 64;
        int i2 = 2;
        int i3 = 3;
        byte[] bArr = new byte[64];
        byte[] bArr2 = new byte[64];
        for (int i4 = 0; i4 < 64; i4++) {
            f65373j[f65372i[i4]] = (byte) i4;
        }
        for (int i5 = 0; i5 < 64; i5++) {
            bArr[i5] = 0;
        }
        for (int i6 = 0; i6 < 64; i6++) {
            byte b = f65368e[i6];
            if (b != 0) {
                byte[] bArr3 = f65367d;
                int i7 = b + (bArr3[0] - 1);
                if (i7 % 28 < bArr3[0]) {
                    i7 -= 28;
                }
                int i8 = f65366c[i7];
                if (i8 > 0) {
                    int i9 = i8 - 1;
                    i8 = ((i9 | 7) - (i9 & 7)) + 1;
                }
                bArr[i6] = (byte) i8;
            }
        }
        m2982a(f65374k, bArr, 8);
        for (int i10 = 0; i10 < 2; i10++) {
            for (int i11 = 0; i11 < 64; i11++) {
                bArr2[i11] = 0;
                bArr[i11] = 0;
            }
            for (int i12 = 0; i12 < 64; i12++) {
                byte b2 = f65368e[i12];
                if (b2 != 0) {
                    bArr2[b2 - 1] = (byte) (i12 + 1);
                }
            }
            for (int i13 = 0; i13 < 64; i13++) {
                byte b3 = f65368e[i13];
                if (b3 != 0) {
                    int i14 = b3 + i10;
                    if (i14 % 28 <= i10) {
                        i14 -= 28;
                    }
                    bArr[i13] = bArr2[i14];
                }
            }
            m2982a(f65375l[i10], bArr, 8);
        }
        for (int i15 = 0; i15 < 8; i15++) {
            int i16 = 0;
            while (i16 < 8) {
                int i17 = i16 < 2 ? 0 : f65364a[f65365b[((i15 * 6) + i16) - 2] - 1];
                if (i17 > 32) {
                    i17 -= 32;
                } else if (i17 > 0) {
                    i17--;
                }
                if (i17 > 0) {
                    int i18 = i17 - 1;
                    i17 = ((i18 | 7) - (i18 & 7)) + 1;
                }
                bArr[(i15 * 8) + i16] = (byte) i17;
                i16++;
            }
        }
        m2982a(f65376m, bArr, 8);
        int i19 = 0;
        while (i19 < 64) {
            int i20 = f65364a[f65371h[i19] - 1];
            if (i20 > 0) {
                int i21 = i20 - 1;
                i20 = ((i21 | 7) - (i21 & 7)) + 1;
            }
            i19++;
            bArr[i20 - 1] = (byte) i19;
        }
        m2982a(f65378o, bArr, 8);
        for (int i22 = 0; i22 < 48; i22++) {
            bArr[i22] = f65370g[f65365b[i22] - 1];
        }
        int i23 = 0;
        while (i23 < 8) {
            int i24 = 0;
            while (i24 < i) {
                byte b4 = f65369f[i23][(((i24 >> 0) & 1) << 5) | (((i24 >> 1) & 1) << i3) | (((i24 >> 2) & 1) << i2) | (((i24 >> 3) & 1) << 1) | (((i24 >> 4) & 1) << 0) | (((i24 >> 5) & 1) << 4)];
                int i25 = (((b4 >> 0) & 1) << i3) | (((b4 >> 3) & 1) << 0) | (((b4 >> 2) & 1) << 1) | (((b4 >> 1) & 1) << i2);
                for (int i26 = 0; i26 < 32; i26++) {
                    bArr2[i26] = 0;
                }
                for (int i27 = 0; i27 < 4; i27++) {
                    bArr2[(i23 * 4) + i27] = (byte) ((i25 >> i27) & 1);
                }
                long j = 0;
                int i28 = 24;
                while (true) {
                    i28--;
                    if (i28 >= 0) {
                        j = bArr2[bArr[i28 + 24] - 1] | (bArr2[bArr[i28] - 1] << 32) | (j << 1);
                    }
                }
                f65377n[i23][i24] = m2987a(j);
                i24++;
                i = 64;
                i2 = 2;
                i3 = 3;
            }
            i23++;
            i = 64;
            i2 = 2;
            i3 = 3;
        }
    }

    private C20971d() {
    }

    /* renamed from: a */
    private static long m2985a(long j, long[][] jArr) {
        long j2 = 0;
        long j3 = j;
        int i = 8;
        while (true) {
            i--;
            if (i < 0) {
                return j2;
            }
            int i2 = (int) (255 & j3);
            j3 >>= 8;
            int i3 = i << 1;
            j2 = j2 | jArr[i3][i2 & 15] | jArr[i3 + 1][i2 >> 4];
        }
    }

    /* renamed from: a */
    private static long m2988a(int i, long[][] jArr) {
        long j = 0;
        int i2 = i;
        int i3 = 4;
        while (true) {
            i3--;
            if (i3 < 0) {
                return j;
            }
            int i4 = i2 & 255;
            i2 >>= 8;
            int i5 = i3 << 1;
            j = j | jArr[i5][i4 & 15] | jArr[i5 + 1][i4 >> 4];
        }
    }

    /* renamed from: b */
    private static long[] m2981b(long j) {
        long a = m2985a(j, f65374k);
        long[] jArr = new long[16];
        jArr[0] = a & (-217020518463700993L);
        long j2 = a;
        for (int i = 1; i < 16; i++) {
            jArr[i] = j2;
            j2 = m2985a(j2, f65375l[f65367d[i] - 1]);
            jArr[i] = j2 & (-217020518463700993L);
        }
        return jArr;
    }

    /* renamed from: a */
    private static long m2986a(long j, int i, int i2, long[] jArr) {
        int a = m2989a(i);
        long j2 = j & 6148914691236517205L;
        int i3 = 1;
        long j3 = (j & (-6148914694099828736L)) | ((j >> 1) & 1431655765);
        char c = ' ';
        long j4 = 4294967295L;
        long a2 = m2988a((int) (((((j2 << 32) | (j2 << 1)) & (-4294967296L)) | ((j3 | (j3 >> 32)) & 4294967295L)) >> 32), f65376m);
        long a3 = m2988a((int) (a2 & (-1)), f65376m);
        long j5 = a2;
        int i4 = i2;
        while (true) {
            i4--;
            if (i4 < 0) {
                return m2985a(((((j5 >> 35) & 252645135) | (((j5 & (-1)) << 1) & 4042322160L)) << 32) | (252645135 & (a3 >> 35)) | ((((-1) & a3) << 1) & 4042322160L), f65378o);
            }
            char c2 = 0;
            long j6 = a3;
            long j7 = j5;
            int i5 = 0;
            while (i5 < 8) {
                int i6 = i5 << 1;
                long j8 = a;
                long j9 = ((j6 >> c) ^ j6) & j8 & j4;
                long j10 = ((j9 | (j9 << c)) ^ j6) ^ jArr[i6];
                long[][] jArr2 = f65377n;
                j7 ^= ((((((jArr2[i3][(int) ((j10 >> 50) & 63)] ^ jArr2[c2][(int) ((j10 >> 58) & 63)]) ^ jArr2[2][(int) ((j10 >> 42) & 63)]) ^ jArr2[3][(int) ((j10 >> 34) & 63)]) ^ jArr2[4][(int) ((j10 >> 26) & 63)]) ^ jArr2[5][(int) ((j10 >> 18) & 63)]) ^ jArr2[6][(int) ((j10 >> 10) & 63)]) ^ jArr2[7][(int) ((j10 >> 2) & 63)];
                long j11 = ((j7 >> 32) ^ j7) & j8 & 4294967295L;
                long j12 = jArr[i6 + i3] ^ ((j11 | (j11 << 32)) ^ j7);
                j6 ^= jArr2[7][(int) ((j12 >> 2) & 63)] ^ ((((((jArr2[i3][(int) ((j12 >> 50) & 63)] ^ jArr2[0][(int) ((j12 >> 58) & 63)]) ^ jArr2[2][(int) ((j12 >> 42) & 63)]) ^ jArr2[3][(int) ((j12 >> 34) & 63)]) ^ jArr2[4][(int) ((j12 >> 26) & 63)]) ^ jArr2[5][(int) ((j12 >> 18) & 63)]) ^ jArr2[6][(int) ((j12 >> 10) & 63)]);
                i5++;
                c2 = 0;
                i3 = 1;
                j4 = 4294967295L;
                c = ' ';
            }
            long j13 = j7 ^ j6;
            long j14 = j6 ^ j13;
            j5 = j13 ^ j14;
            a3 = j14;
            i3 = 1;
            j4 = 4294967295L;
            c = ' ';
        }
    }

    /* renamed from: a */
    private static void m2982a(long[][] jArr, byte[] bArr, int i) {
        for (int i2 = 0; i2 < i * 8; i2++) {
            int i3 = bArr[i2] - 1;
            if (i3 >= 0) {
                int i4 = i3 >> 2;
                int i5 = 1 << (i3 & 3);
                for (int i6 = 0; i6 < 16; i6++) {
                    int i7 = (i2 & 7) + ((7 - (i2 >> 3)) << 3);
                    if ((i6 & i5) != 0) {
                        long[] jArr2 = jArr[i4];
                        jArr2[i6] = jArr2[i6] | (1 << i7);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static String m2984a(String str, String str2) {
        byte[] bArr = new byte[13];
        if (str == null || str2 == null) {
            return "*";
        }
        int length = str.length();
        long j = 0;
        int i = 0;
        while (i < 8) {
            j = (j << 8) | (i < length ? str.charAt(i) * 2 : 0);
            i++;
        }
        long[] b = m2981b(j);
        int i2 = 2;
        int i3 = 0;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            char charAt = i2 < str2.length() ? str2.charAt(i2) : '.';
            bArr[i2] = (byte) charAt;
            i3 = (i3 << 6) | (f65373j[charAt] & 255);
        }
        long a = m2986a(0L, i3, 25, b);
        int i4 = 12;
        bArr[12] = f65372i[(((int) a) << 2) & 63];
        char c = 4;
        while (true) {
            a >>= c;
            i4--;
            if (i4 < 2) {
                return new String(bArr, 0, 13);
            }
            bArr[i4] = f65372i[((int) a) & 63];
            c = 6;
        }
    }

    /* renamed from: a */
    public static void m2983a(String[] strArr) {
        if (strArr.length != 2) {
            System.err.println("Usage - java org.eclipse.util.UnixCrypt <key> <salt>");
            System.exit(1);
        }
        PrintStream printStream = System.err;
        printStream.println("Crypt=" + m2984a(strArr[0], strArr[1]));
    }
}
