package tencent.p031ab;

import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.statistics.UMErrorCode;
import tencent.p583s1.outline;
import tencent.p716wa.WriterException;
import tencent.p747xa.BitArray;
import tencent.p809za.ErrorCorrectionLevel;
import tencent.p809za.Version;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.ab.d */
/* loaded from: classes.dex */
public final class MatrixUtil {

    /* renamed from: a */
    public static final int[][] f5448a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    public static final int[][] f5449b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    public static final int[][] f5450c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, IjkMediaMeta.FF_PROFILE_H264_HIGH_422, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, UMErrorCode.E_UM_BE_DEFLATE_FAILED, 138, -1}, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, RecyclerView.AbstractC0155d0.FLAG_IGNORE, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 142, 170}};

    /* renamed from: d */
    public static final int[][] f5451d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: a */
    public static void m9894a(BitArray aVar, ErrorCorrectionLevel aVar2, Version cVar, int i, ByteMatrix bVar) {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        for (int i7 = 0; i7 < bVar.f5446c; i7++) {
            for (int i8 = 0; i8 < bVar.f5445b; i8++) {
                bVar.f5444a[i7][i8] = -1;
            }
        }
        int length = f5448a[0].length;
        m9891d(0, 0, bVar);
        m9891d(bVar.f5445b - length, 0, bVar);
        m9891d(0, bVar.f5445b - length, bVar);
        m9892c(0, 7, bVar);
        m9892c(bVar.f5445b - 8, 7, bVar);
        m9892c(0, bVar.f5445b - 8, bVar);
        m9890e(7, 0, bVar);
        m9890e((bVar.f5446c - 7) - 1, 0, bVar);
        m9890e(7, bVar.f5446c - 7, bVar);
        if (bVar.m9900a(8, bVar.f5446c - 8) != 0) {
            bVar.m9898c(8, bVar.f5446c - 8, 1);
            int i9 = cVar.f27430a;
            int i10 = 5;
            if (i9 >= 2) {
                int i11 = i9 - 1;
                int[][] iArr = f5450c;
                int[] iArr2 = iArr[i11];
                int length2 = iArr[i11].length;
                int i12 = -1;
                int i13 = 0;
                while (i6 < length2) {
                    int i14 = i10;
                    int i15 = i12;
                    int i16 = i13;
                    while (i13 < length2) {
                        int i17 = iArr2[i6];
                        int i18 = iArr2[i13];
                        if (!(i18 == i15 || i17 == i15 || !m9888g(bVar.m9900a(i18, i17)))) {
                            int i19 = i18 - 2;
                            int i20 = i17 - 2;
                            int i21 = i16;
                            while (i16 < i14) {
                                while (i21 < i14) {
                                    bVar.m9898c(i19 + i21, i20 + i16, f5449b[i16][i21]);
                                    i21++;
                                    i14 = 5;
                                }
                                i16++;
                                i21 = 0;
                                i14 = 5;
                            }
                        }
                        i13++;
                        i16 = 0;
                        i15 = -1;
                        i14 = 5;
                    }
                    i6++;
                    i13 = 0;
                    i12 = -1;
                    i10 = 5;
                }
            }
            int i22 = 8;
            while (i22 < bVar.f5445b - 8) {
                int i23 = i22 + 1;
                int i24 = i23 % 2;
                if (m9888g(bVar.m9900a(i22, 6))) {
                    bVar.m9898c(i22, 6, i24);
                }
                if (m9888g(bVar.m9900a(6, i22))) {
                    bVar.m9898c(6, i22, i24);
                }
                i22 = i23;
            }
            BitArray aVar3 = new BitArray();
            if (i >= 0 && i < 8) {
                int a = (aVar2.m111a() << 3) | i;
                aVar3.m1253c(a, 5);
                aVar3.m1253c(m9893b(a, 1335), 10);
                BitArray aVar4 = new BitArray();
                aVar4.m1253c(21522, 15);
                if (aVar3.f25354a.length == aVar4.f25354a.length) {
                    int i25 = 0;
                    while (true) {
                        int[] iArr3 = aVar3.f25354a;
                        if (i25 >= iArr3.length) {
                            break;
                        }
                        iArr3[i25] = iArr3[i25] ^ aVar4.f25354a[i25];
                        i25++;
                    }
                    if (aVar3.f25355b == 15) {
                        int i26 = 0;
                        while (true) {
                            int i27 = aVar3.f25355b;
                            if (i26 >= i27) {
                                break;
                            }
                            boolean e = aVar3.m1251e((i27 - 1) - i26);
                            int[][] iArr4 = f5451d;
                            bVar.m9897d(iArr4[i26][0], iArr4[i26][1], e);
                            if (i26 < 8) {
                                bVar.m9897d((bVar.f5445b - i26) - 1, 8, e);
                            } else {
                                bVar.m9897d(8, (i26 - 8) + (bVar.f5446c - 7), e);
                            }
                            i26++;
                        }
                        int i28 = cVar.f27430a;
                        if (i28 >= 7) {
                            BitArray aVar5 = new BitArray();
                            aVar5.m1253c(i28, 6);
                            aVar5.m1253c(m9893b(cVar.f27430a, 7973), 12);
                            if (aVar5.f25355b == 18) {
                                int i29 = 17;
                                for (int i30 = 0; i30 < 6; i30++) {
                                    for (int i31 = 0; i31 < 3; i31++) {
                                        boolean e2 = aVar5.m1251e(i29);
                                        i29--;
                                        bVar.m9897d(i30, (bVar.f5446c - 11) + i31, e2);
                                        bVar.m9897d((bVar.f5446c - 11) + i31, i30, e2);
                                    }
                                }
                            } else {
                                StringBuilder T = outline.m3646T("should not happen but we got: ");
                                T.append(aVar5.f25355b);
                                throw new WriterException(T.toString());
                            }
                        }
                        int i32 = bVar.f5445b - 1;
                        int i33 = bVar.f5446c - 1;
                        int i34 = -1;
                        int i35 = 0;
                        while (i32 > 0) {
                            if (i32 == 6) {
                                i32--;
                            }
                            while (i33 >= 0 && i33 < bVar.f5446c) {
                                for (int i36 = 0; i36 < 2; i36++) {
                                    int i37 = i32 - i36;
                                    if (m9888g(bVar.m9900a(i37, i33))) {
                                        if (i35 < aVar.f25355b) {
                                            z = aVar.m1251e(i35);
                                            i35++;
                                        } else {
                                            z = false;
                                        }
                                        if (i != -1) {
                                            switch (i) {
                                                case 0:
                                                    z2 = true;
                                                    i3 = i33 + i37;
                                                    i2 = i3 & 1;
                                                    break;
                                                case 1:
                                                    z2 = true;
                                                    i3 = i33;
                                                    i2 = i3 & 1;
                                                    break;
                                                case 2:
                                                    z2 = true;
                                                    i2 = i37 % 3;
                                                    break;
                                                case 3:
                                                    z2 = true;
                                                    i2 = (i33 + i37) % 3;
                                                    break;
                                                case 4:
                                                    i3 = (i33 / 2) + (i37 / 3);
                                                    z2 = true;
                                                    i2 = i3 & 1;
                                                    break;
                                                case 5:
                                                    int i38 = i33 * i37;
                                                    i2 = (i38 % 3) + (i38 & 1);
                                                    z2 = true;
                                                    break;
                                                case 6:
                                                    int i39 = i33 * i37;
                                                    i4 = i39 & 1;
                                                    i5 = i39 % 3;
                                                    i3 = i5 + i4;
                                                    z2 = true;
                                                    i2 = i3 & 1;
                                                    break;
                                                case 7:
                                                    i5 = (i33 * i37) % 3;
                                                    i4 = (i33 + i37) & 1;
                                                    i3 = i5 + i4;
                                                    z2 = true;
                                                    i2 = i3 & 1;
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException(outline.m3595w("Invalid mask pattern: ", i));
                                            }
                                            if (i2 != 0) {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                z = !z;
                                            }
                                        }
                                        bVar.m9897d(i37, i33, z);
                                    }
                                }
                                i33 += i34;
                            }
                            i34 = -i34;
                            i33 += i34;
                            i32 -= 2;
                        }
                        if (i35 != aVar.f25355b) {
                            throw new WriterException("Not all bits consumed: " + i35 + '/' + aVar.f25355b);
                        }
                        return;
                    }
                    StringBuilder T2 = outline.m3646T("should not happen but we got: ");
                    T2.append(aVar3.f25355b);
                    throw new WriterException(T2.toString());
                }
                throw new IllegalArgumentException("Sizes don't match");
            }
            throw new WriterException("Invalid mask pattern");
        }
        throw new WriterException();
    }

    /* renamed from: b */
    public static int m9893b(int i, int i2) {
        if (i2 != 0) {
            int f = m9889f(i2);
            int i3 = i << (f - 1);
            while (m9889f(i3) >= f) {
                i3 ^= i2 << (m9889f(i3) - f);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: c */
    public static void m9892c(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m9888g(bVar.m9900a(i4, i2))) {
                bVar.m9898c(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: d */
    public static void m9891d(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.m9898c(i + i4, i2 + i3, f5448a[i3][i4]);
            }
        }
    }

    /* renamed from: e */
    public static void m9890e(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m9888g(bVar.f5444a[i4][i])) {
                bVar.f5444a[i4][i] = (byte) 0;
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: f */
    public static int m9889f(int i) {
        int i2 = 0;
        while (i != 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    /* renamed from: g */
    public static boolean m9888g(int i) {
        return i == -1;
    }
}
