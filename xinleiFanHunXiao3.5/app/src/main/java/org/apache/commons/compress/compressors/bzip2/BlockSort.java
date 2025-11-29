package org.apache.commons.compress.compressors.bzip2;

import java.util.BitSet;
import kotlin.UByte;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes12.dex */
public class BlockSort {
    private static final int CLEARMASK = -2097153;
    private static final int DEPTH_THRESH = 10;
    private static final int FALLBACK_QSORT_SMALL_THRESH = 10;
    private static final int FALLBACK_QSORT_STACK_SIZE = 100;
    private static final int[] INCS = {1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
    private static final int QSORT_STACK_SIZE = 1000;
    private static final int SETMASK = 2097152;
    private static final int SMALL_THRESH = 20;
    private static final int STACK_SIZE = 1000;
    private static final int WORK_FACTOR = 30;
    private int[] eclass;
    private boolean firstAttempt;
    private final char[] quadrant;
    private int workDone;
    private int workLimit;
    private final int[] stack_ll = new int[1000];
    private final int[] stack_hh = new int[1000];
    private final int[] stack_dd = new int[1000];
    private final int[] mainSort_runningOrder = new int[256];
    private final int[] mainSort_copy = new int[256];
    private final boolean[] mainSort_bigDone = new boolean[256];
    private final int[] ftab = new int[65537];

    private int fmin(int i, int i2) {
        return i < i2 ? i : i2;
    }

    private static byte med3(byte b, byte b2, byte b3) {
        if (b < b2) {
            if (b2 >= b3) {
                if (b >= b3) {
                    return b;
                }
                return b3;
            }
            return b2;
        }
        if (b2 <= b3) {
            if (b <= b3) {
                return b;
            }
            return b3;
        }
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BlockSort(BZip2CompressorOutputStream.Data data) {
        this.quadrant = data.sfmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void blockSort(BZip2CompressorOutputStream.Data data, int i) {
        this.workLimit = i * 30;
        this.workDone = 0;
        this.firstAttempt = true;
        if (i + 1 < 10000) {
            fallbackSort(data, i);
        } else {
            mainSort(data, i);
            if (this.firstAttempt && this.workDone > this.workLimit) {
                fallbackSort(data, i);
            }
        }
        int[] iArr = data.fmap;
        data.origPtr = -1;
        for (int i2 = 0; i2 <= i; i2++) {
            if (iArr[i2] == 0) {
                data.origPtr = i2;
                return;
            }
        }
    }

    final void fallbackSort(BZip2CompressorOutputStream.Data data, int i) {
        byte[] bArr = data.block;
        int i2 = i + 1;
        bArr[0] = bArr[i2];
        fallbackSort(data.fmap, bArr, i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = data.fmap;
            iArr[i3] = iArr[i3] - 1;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int[] iArr2 = data.fmap;
            if (iArr2[i4] == -1) {
                iArr2[i4] = i;
                return;
            }
        }
    }

    private void fallbackSimpleSort(int[] iArr, int[] iArr2, int i, int i2) {
        if (i != i2) {
            if (i2 - i > 3) {
                for (int i3 = i2 - 4; i3 >= i; i3--) {
                    int i4 = iArr[i3];
                    int i5 = iArr2[i4];
                    int i6 = i3 + 4;
                    while (i6 <= i2 && i5 > iArr2[iArr[i6]]) {
                        iArr[i6 - 4] = iArr[i6];
                        i6 += 4;
                    }
                    iArr[i6 - 4] = i4;
                }
            }
            for (int i7 = i2 - 1; i7 >= i; i7--) {
                int i8 = iArr[i7];
                int i9 = iArr2[i8];
                int i10 = i7 + 1;
                while (i10 <= i2 && i9 > iArr2[iArr[i10]]) {
                    iArr[i10 - 1] = iArr[i10];
                    i10++;
                }
                iArr[i10 - 1] = i8;
            }
        }
    }

    private void fswap(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    private void fvswap(int[] iArr, int i, int i2, int i3) {
        while (i3 > 0) {
            fswap(iArr, i, i2);
            i++;
            i2++;
            i3--;
        }
    }

    private void fpush(int i, int i2, int i3) {
        this.stack_ll[i] = i2;
        this.stack_hh[i] = i3;
    }

    private int[] fpop(int i) {
        return new int[]{this.stack_ll[i], this.stack_hh[i]};
    }

    private void fallbackQSort3(int[] iArr, int[] iArr2, int i, int i2) {
        int i3;
        int i4;
        char c = 0;
        fpush(0, i, i2);
        long j = 0;
        int i5 = 1;
        long j2 = 0;
        int i6 = 1;
        while (i6 > 0) {
            i6--;
            int[] fpop = fpop(i6);
            int i7 = fpop[c];
            int i8 = fpop[i5];
            if (i8 - i7 < 10) {
                fallbackSimpleSort(iArr, iArr2, i7, i8);
            } else {
                j2 = ((j2 * 7621) + 1) % 32768;
                long j3 = j2 % 3;
                if (j3 == j) {
                    i3 = iArr2[iArr[i7]];
                } else if (j3 == 1) {
                    i3 = iArr2[iArr[(i7 + i8) >>> i5]];
                } else {
                    i3 = iArr2[iArr[i8]];
                }
                long j4 = i3;
                int i9 = i8;
                int i10 = i9;
                int i11 = i7;
                int i12 = i11;
                while (true) {
                    if (i12 <= i9) {
                        int i13 = iArr2[iArr[i12]] - ((int) j4);
                        if (i13 == 0) {
                            fswap(iArr, i12, i11);
                            i11++;
                            i12++;
                        } else if (i13 <= 0) {
                            i12++;
                        }
                    }
                    i4 = i10;
                    while (i12 <= i9) {
                        int i14 = iArr2[iArr[i9]] - ((int) j4);
                        if (i14 == 0) {
                            fswap(iArr, i9, i4);
                            i4--;
                        } else if (i14 < 0) {
                            break;
                        }
                        i9--;
                    }
                    if (i12 > i9) {
                        break;
                    }
                    fswap(iArr, i12, i9);
                    i12++;
                    i9--;
                    i10 = i4;
                }
                if (i4 >= i11) {
                    int fmin = fmin(i11 - i7, i12 - i11);
                    fvswap(iArr, i7, i12 - fmin, fmin);
                    int i15 = i8 - i4;
                    int i16 = i4 - i9;
                    int fmin2 = fmin(i15, i16);
                    fvswap(iArr, i9 + 1, (i8 - fmin2) + 1, fmin2);
                    int i17 = ((i12 + i7) - i11) - 1;
                    int i18 = (i8 - i16) + 1;
                    if (i17 - i7 > i8 - i18) {
                        int i19 = i6 + 1;
                        fpush(i6, i7, i17);
                        i6 = i19 + 1;
                        fpush(i19, i18, i8);
                    } else {
                        int i20 = i6 + 1;
                        fpush(i6, i18, i8);
                        i6 = i20 + 1;
                        fpush(i20, i7, i17);
                    }
                }
                c = 0;
                j = 0;
                i5 = 1;
            }
        }
    }

    private int[] getEclass() {
        int[] iArr = this.eclass;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[this.quadrant.length / 2];
        this.eclass = iArr2;
        return iArr2;
    }

    final void fallbackSort(int[] iArr, byte[] bArr, int i) {
        int i2;
        int[] iArr2 = new int[257];
        int[] eclass = getEclass();
        for (int i3 = 0; i3 < i; i3++) {
            eclass[i3] = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = bArr[i4] & UByte.MAX_VALUE;
            iArr2[i5] = iArr2[i5] + 1;
        }
        for (int i6 = 1; i6 < 257; i6++) {
            iArr2[i6] = iArr2[i6] + iArr2[i6 - 1];
        }
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = bArr[i7] & UByte.MAX_VALUE;
            int i9 = iArr2[i8] - 1;
            iArr2[i8] = i9;
            iArr[i9] = i7;
        }
        BitSet bitSet = new BitSet(i + 64);
        for (int i10 = 0; i10 < 256; i10++) {
            bitSet.set(iArr2[i10]);
        }
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = (i11 * 2) + i;
            bitSet.set(i12);
            bitSet.clear(i12 + 1);
        }
        int i13 = 1;
        do {
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                if (bitSet.get(i15)) {
                    i14 = i15;
                }
                int i16 = iArr[i15] - i13;
                if (i16 < 0) {
                    i16 += i;
                }
                eclass[i16] = i14;
            }
            int i17 = -1;
            i2 = 0;
            while (true) {
                int nextClearBit = bitSet.nextClearBit(i17 + 1);
                int i18 = nextClearBit - 1;
                if (i18 < i && (i17 = bitSet.nextSetBit(nextClearBit + 1) - 1) < i) {
                    if (i17 > i18) {
                        i2 += (i17 - i18) + 1;
                        fallbackQSort3(iArr, eclass, i18, i17);
                        int i19 = -1;
                        while (i18 <= i17) {
                            int i20 = eclass[iArr[i18]];
                            if (i19 != i20) {
                                bitSet.set(i18);
                                i19 = i20;
                            }
                            i18++;
                        }
                    }
                }
            }
            i13 *= 2;
            if (i13 > i) {
                return;
            }
        } while (i2 != 0);
    }

    private boolean mainSimpleSort(BZip2CompressorOutputStream.Data data, int i, int i2, int i3, int i4) {
        int i5 = (i2 - i) + 1;
        if (i5 < 2) {
            return this.firstAttempt && this.workDone > this.workLimit;
        }
        int i6 = 0;
        while (INCS[i6] < i5) {
            i6++;
        }
        int[] iArr = data.fmap;
        char[] cArr = this.quadrant;
        byte[] bArr = data.block;
        int i7 = i4 + 1;
        boolean z = this.firstAttempt;
        int i8 = this.workLimit;
        int i9 = this.workDone;
        loop1: while (true) {
            i6--;
            if (i6 < 0) {
                break;
            }
            int i10 = INCS[i6];
            int i11 = i + i10;
            int i12 = i11 - 1;
            while (i11 <= i2) {
                int i13 = 3;
                while (i11 <= i2) {
                    i13--;
                    if (i13 < 0) {
                        break;
                    }
                    int i14 = iArr[i11];
                    int i15 = i14 + i3;
                    i9 = i9;
                    int i16 = i11;
                    boolean z2 = false;
                    int i17 = 0;
                    while (true) {
                        if (z2) {
                            iArr[i16] = i17;
                            int i18 = i16 - i10;
                            i16 = i18;
                            if (i18 <= i12) {
                                i6 = i6;
                                break;
                            }
                        } else {
                            z2 = true;
                        }
                        int i19 = iArr[i16 - i10];
                        int i20 = i19 + i3;
                        int i21 = i20 + 1;
                        int i22 = i15 + 1;
                        if (bArr[i21] != bArr[i22]) {
                            i6 = i6;
                            z2 = z2;
                            i10 = i10;
                            i12 = i12;
                            if ((bArr[i21] & UByte.MAX_VALUE) <= (bArr[i22] & UByte.MAX_VALUE)) {
                                break;
                            }
                            i17 = i19;
                        } else {
                            int i23 = i20 + 2;
                            int i24 = i15 + 2;
                            i6 = i6;
                            if (bArr[i23] != bArr[i24]) {
                                z2 = z2;
                                i10 = i10;
                                i12 = i12;
                                if ((bArr[i23] & UByte.MAX_VALUE) <= (bArr[i24] & UByte.MAX_VALUE)) {
                                    break;
                                }
                                i17 = i19;
                            } else {
                                int i25 = i20 + 3;
                                int i26 = i15 + 3;
                                z2 = z2;
                                if (bArr[i25] != bArr[i26]) {
                                    i10 = i10;
                                    i12 = i12;
                                    if ((bArr[i25] & UByte.MAX_VALUE) <= (bArr[i26] & UByte.MAX_VALUE)) {
                                        break;
                                    }
                                    i17 = i19;
                                } else {
                                    int i27 = i20 + 4;
                                    int i28 = i15 + 4;
                                    if (bArr[i27] != bArr[i28]) {
                                        i10 = i10;
                                        i12 = i12;
                                        if ((bArr[i27] & UByte.MAX_VALUE) <= (bArr[i28] & UByte.MAX_VALUE)) {
                                            break;
                                        }
                                        i17 = i19;
                                    } else {
                                        int i29 = i20 + 5;
                                        int i30 = i15 + 5;
                                        if (bArr[i29] != bArr[i30]) {
                                            i10 = i10;
                                            i12 = i12;
                                            if ((bArr[i29] & UByte.MAX_VALUE) <= (bArr[i30] & UByte.MAX_VALUE)) {
                                                break;
                                            }
                                            i17 = i19;
                                        } else {
                                            int i31 = i20 + 6;
                                            int i32 = i15 + 6;
                                            if (bArr[i31] != bArr[i32]) {
                                                i10 = i10;
                                                i12 = i12;
                                                if ((bArr[i31] & UByte.MAX_VALUE) <= (bArr[i32] & UByte.MAX_VALUE)) {
                                                    break;
                                                }
                                                i17 = i19;
                                            } else {
                                                int i33 = i4;
                                                while (i33 > 0) {
                                                    i33 -= 4;
                                                    int i34 = i31 + 1;
                                                    int i35 = i32 + 1;
                                                    if (bArr[i34] == bArr[i35]) {
                                                        if (cArr[i31] != cArr[i32]) {
                                                            i10 = i10;
                                                            i12 = i12;
                                                            if (cArr[i31] <= cArr[i32]) {
                                                                break;
                                                            }
                                                            i17 = i19;
                                                        } else {
                                                            int i36 = i31 + 2;
                                                            int i37 = i32 + 2;
                                                            i10 = i10;
                                                            if (bArr[i36] == bArr[i37]) {
                                                                if (cArr[i34] != cArr[i35]) {
                                                                    i12 = i12;
                                                                    if (cArr[i34] <= cArr[i35]) {
                                                                        break;
                                                                    }
                                                                    i17 = i19;
                                                                } else {
                                                                    int i38 = i31 + 3;
                                                                    int i39 = i32 + 3;
                                                                    i12 = i12;
                                                                    if (bArr[i38] != bArr[i39]) {
                                                                        if ((bArr[i38] & UByte.MAX_VALUE) <= (bArr[i39] & UByte.MAX_VALUE)) {
                                                                            break;
                                                                        }
                                                                        i17 = i19;
                                                                    } else if (cArr[i36] != cArr[i37]) {
                                                                        if (cArr[i36] <= cArr[i37]) {
                                                                            break;
                                                                        }
                                                                        i17 = i19;
                                                                    } else {
                                                                        i31 += 4;
                                                                        i32 += 4;
                                                                        if (bArr[i31] != bArr[i32]) {
                                                                            if ((bArr[i31] & UByte.MAX_VALUE) <= (bArr[i32] & UByte.MAX_VALUE)) {
                                                                                break;
                                                                            }
                                                                            i17 = i19;
                                                                        } else if (cArr[i38] != cArr[i39]) {
                                                                            if (cArr[i38] <= cArr[i39]) {
                                                                                break;
                                                                            }
                                                                            i17 = i19;
                                                                        } else {
                                                                            if (i31 >= i7) {
                                                                                i31 -= i7;
                                                                            }
                                                                            if (i32 >= i7) {
                                                                                i32 -= i7;
                                                                            }
                                                                            i9++;
                                                                            i10 = i10;
                                                                            i12 = i12;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                i12 = i12;
                                                                if ((bArr[i36] & UByte.MAX_VALUE) <= (bArr[i37] & UByte.MAX_VALUE)) {
                                                                    break;
                                                                }
                                                                i17 = i19;
                                                            }
                                                        }
                                                    } else {
                                                        i10 = i10;
                                                        i12 = i12;
                                                        if ((bArr[i34] & UByte.MAX_VALUE) <= (bArr[i35] & UByte.MAX_VALUE)) {
                                                            break;
                                                        }
                                                        i17 = i19;
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    iArr[i16] = i14;
                    i11++;
                }
                if (z && i11 <= i2 && i9 > i8) {
                    break loop1;
                }
                i6 = i6;
                i10 = i10;
                i12 = i12;
            }
        }
        this.workDone = i9;
        return z && i9 > i8;
    }

    private static void vswap(int[] iArr, int i, int i2, int i3) {
        int i4 = i3 + i;
        while (i < i4) {
            int i5 = iArr[i];
            i++;
            iArr[i] = iArr[i2];
            i2++;
            iArr[i2] = i5;
        }
    }

    private void mainQSort3(BZip2CompressorOutputStream.Data data, int i, int i2, int i3, int i4) {
        int i5;
        int[] iArr = this.stack_ll;
        int[] iArr2 = this.stack_hh;
        int[] iArr3 = this.stack_dd;
        int[] iArr4 = data.fmap;
        byte[] bArr = data.block;
        iArr[0] = i;
        iArr2[0] = i2;
        iArr3[0] = i3;
        int i6 = 1;
        int i7 = 1;
        while (true) {
            i7--;
            if (i7 >= 0) {
                int i8 = iArr[i7];
                int i9 = iArr2[i7];
                int i10 = iArr3[i7];
                if (i9 - i8 >= 20 && i10 <= 10) {
                    int i11 = i10 + 1;
                    int med3 = med3(bArr[iArr4[i8] + i11], bArr[iArr4[i9] + i11], bArr[iArr4[(i8 + i9) >>> i6] + i11]) & UByte.MAX_VALUE;
                    int i12 = i8;
                    int i13 = i12;
                    int i14 = i9;
                    int i15 = i14;
                    while (true) {
                        if (i12 <= i14) {
                            int i16 = (bArr[iArr4[i12] + i11] & UByte.MAX_VALUE) - med3;
                            if (i16 == 0) {
                                int i17 = iArr4[i12];
                                i12++;
                                iArr4[i12] = iArr4[i13];
                                i13++;
                                iArr4[i13] = i17;
                            } else if (i16 < 0) {
                                i12++;
                            }
                        }
                        i5 = i15;
                        while (i12 <= i14) {
                            int i18 = (bArr[iArr4[i14] + i11] & UByte.MAX_VALUE) - med3;
                            if (i18 != 0) {
                                if (i18 <= 0) {
                                    break;
                                }
                                i14--;
                            } else {
                                int i19 = iArr4[i14];
                                i14--;
                                iArr4[i14] = iArr4[i5];
                                i5--;
                                iArr4[i5] = i19;
                            }
                        }
                        if (i12 > i14) {
                            break;
                        }
                        int i20 = iArr4[i12];
                        i12++;
                        iArr4[i12] = iArr4[i14];
                        i14--;
                        iArr4[i14] = i20;
                        i15 = i5;
                    }
                    if (i5 < i13) {
                        iArr[i7] = i8;
                        iArr2[i7] = i9;
                        iArr3[i7] = i11;
                        i7++;
                        i6 = 1;
                    } else {
                        int i21 = i13 - i8;
                        int i22 = i12 - i13;
                        if (i21 >= i22) {
                            i21 = i22;
                        }
                        vswap(iArr4, i8, i12 - i21, i21);
                        int i23 = i9 - i5;
                        int i24 = i5 - i14;
                        if (i23 >= i24) {
                            i23 = i24;
                        }
                        vswap(iArr4, i12, (i9 - i23) + 1, i23);
                        int i25 = ((i12 + i8) - i13) - 1;
                        int i26 = (i9 - i24) + 1;
                        iArr[i7] = i8;
                        iArr2[i7] = i25;
                        iArr3[i7] = i10;
                        int i27 = i7 + 1;
                        iArr[i27] = i25 + 1;
                        iArr2[i27] = i26 - 1;
                        iArr3[i27] = i11;
                        int i28 = i27 + 1;
                        iArr[i28] = i26;
                        iArr2[i28] = i9;
                        iArr3[i28] = i10;
                        i7 = i28 + 1;
                    }
                } else if (mainSimpleSort(data, i8, i9, i10, i4)) {
                    return;
                }
                i6 = 1;
            } else {
                return;
            }
        }
    }

    final void mainSort(BZip2CompressorOutputStream.Data data, int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr = this.mainSort_runningOrder;
        int[] iArr2 = this.mainSort_copy;
        boolean[] zArr = this.mainSort_bigDone;
        int[] iArr3 = this.ftab;
        byte[] bArr = data.block;
        int[] iArr4 = data.fmap;
        char[] cArr = this.quadrant;
        int i5 = this.workLimit;
        boolean z = this.firstAttempt;
        int i6 = 65537;
        while (true) {
            i6--;
            if (i6 < 0) {
                break;
            }
            iArr3[i6] = 0;
        }
        for (int i7 = 0; i7 < 20; i7++) {
            bArr[i + i7 + 2] = bArr[(i7 % (i + 1)) + 1];
        }
        int i8 = i + 20 + 1;
        while (true) {
            i8--;
            if (i8 < 0) {
                break;
            }
            cArr[i8] = 0;
        }
        int i9 = i + 1;
        bArr[0] = bArr[i9];
        int i10 = 255;
        int i11 = bArr[0] & UByte.MAX_VALUE;
        int i12 = 0;
        while (i12 <= i) {
            i12++;
            int i13 = bArr[i12] & UByte.MAX_VALUE;
            int i14 = (i11 << 8) + i13;
            iArr3[i14] = iArr3[i14] + 1;
            i11 = i13;
        }
        for (int i15 = 1; i15 <= 65536; i15++) {
            iArr3[i15] = iArr3[i15] + iArr3[i15 - 1];
        }
        int i16 = bArr[1] & UByte.MAX_VALUE;
        int i17 = 0;
        while (i17 < i) {
            int i18 = bArr[i17 + 2] & UByte.MAX_VALUE;
            int i19 = (i16 << 8) + i18;
            int i20 = iArr3[i19] - 1;
            iArr3[i19] = i20;
            iArr4[i20] = i17;
            i17++;
            i16 = i18;
        }
        int i21 = ((bArr[i9] & UByte.MAX_VALUE) << 8) + (bArr[1] & UByte.MAX_VALUE);
        int i22 = iArr3[i21] - 1;
        iArr3[i21] = i22;
        iArr4[i22] = i;
        int i23 = 256;
        while (true) {
            i23--;
            if (i23 < 0) {
                break;
            }
            zArr[i23] = false;
            iArr[i23] = i23;
        }
        int i24 = 364;
        while (i24 != 1) {
            i24 /= 3;
            int i25 = i24;
            while (i25 <= i10) {
                int i26 = iArr[i25];
                int i27 = iArr3[(i26 + 1) << 8] - iArr3[i26 << 8];
                int i28 = i24 - 1;
                int i29 = iArr[i25 - i24];
                int i30 = i25;
                while (true) {
                    if (iArr3[(i29 + 1) << 8] - iArr3[i29 << 8] <= i27) {
                        i4 = i30;
                        break;
                    }
                    iArr[i30] = i29;
                    i4 = i30 - i24;
                    if (i4 <= i28) {
                        break;
                    }
                    i29 = iArr[i4 - i24];
                    i30 = i4;
                    i5 = i5;
                }
                iArr[i4] = i26;
                i25++;
                i5 = i5;
                i10 = 255;
            }
        }
        int i31 = i5;
        int i32 = 0;
        while (i32 <= i10) {
            int i33 = iArr[i32];
            int i34 = 0;
            while (i34 <= i10) {
                int i35 = (i33 << 8) + i34;
                int i36 = iArr3[i35];
                if ((i36 & 2097152) != 2097152) {
                    int i37 = i36 & CLEARMASK;
                    int i38 = (iArr3[i35 + 1] & CLEARMASK) - 1;
                    if (i38 > i37) {
                        i3 = 2097152;
                        i2 = i34;
                        i31 = i31;
                        iArr = iArr;
                        i32 = i32;
                        mainQSort3(data, i37, i38, 2, i);
                        if (z && this.workDone > i31) {
                            return;
                        }
                    } else {
                        i2 = i34;
                        i31 = i31;
                        i3 = 2097152;
                        iArr = iArr;
                        i32 = i32;
                    }
                    iArr3[i35] = i36 | i3;
                } else {
                    i2 = i34;
                    i31 = i31;
                    iArr = iArr;
                    i32 = i32;
                }
                i34 = i2 + 1;
                i10 = 255;
            }
            for (int i39 = 0; i39 <= 255; i39++) {
                iArr2[i39] = iArr3[(i39 << 8) + i33] & CLEARMASK;
            }
            int i40 = i33 << 8;
            int i41 = iArr3[i40] & CLEARMASK;
            int i42 = (i33 + 1) << 8;
            for (int i43 = iArr3[i42] & CLEARMASK; i41 < i43; i43 = i43) {
                int i44 = iArr4[i41];
                int i45 = bArr[i44] & UByte.MAX_VALUE;
                if (!zArr[i45]) {
                    iArr4[iArr2[i45]] = i44 == 0 ? i : i44 - 1;
                    iArr2[i45] = iArr2[i45] + 1;
                }
                i41++;
            }
            int i46 = 256;
            while (true) {
                i46--;
                if (i46 < 0) {
                    break;
                }
                int i47 = (i46 << 8) + i33;
                iArr3[i47] = iArr3[i47] | 2097152;
            }
            zArr[i33] = true;
            if (i32 < 255) {
                int i48 = iArr3[i40] & CLEARMASK;
                int i49 = (CLEARMASK & iArr3[i42]) - i48;
                int i50 = 0;
                while ((i49 >> i50) > 65534) {
                    i50++;
                }
                int i51 = 0;
                while (i51 < i49) {
                    int i52 = iArr4[i48 + i51];
                    char c = (char) (i51 >> i50);
                    cArr[i52] = c;
                    if (i52 < 20) {
                        cArr[i52 + i + 1] = c;
                    }
                    i51++;
                    i48 = i48;
                }
            }
            i32++;
            iArr = iArr;
            i10 = 255;
            i31 = i31;
        }
    }
}
