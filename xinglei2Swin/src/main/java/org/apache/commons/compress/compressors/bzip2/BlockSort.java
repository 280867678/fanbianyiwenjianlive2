package org.apache.commons.compress.compressors.bzip2;

import java.util.BitSet;

class BlockSort {
    private static final int CLEARMASK = -2097153;
    private static final int DEPTH_THRESH = 10;
    private static final int FALLBACK_QSORT_SMALL_THRESH = 10;
    private static final int FALLBACK_QSORT_STACK_SIZE = 100;
    private static final int[] INCS = new int[]{1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
    private static final int QSORT_STACK_SIZE = 1000;
    private static final int SETMASK = 2097152;
    private static final int SMALL_THRESH = 20;
    private static final int STACK_SIZE = 1000;
    private static final int WORK_FACTOR = 30;
    private int[] eclass;
    private boolean firstAttempt;
    private final int[] ftab = new int[65537];
    private final boolean[] mainSort_bigDone = new boolean[256];
    private final int[] mainSort_copy = new int[256];
    private final int[] mainSort_runningOrder = new int[256];
    private final char[] quadrant;
    private final int[] stack_dd = new int[1000];
    private final int[] stack_hh = new int[1000];
    private final int[] stack_ll = new int[1000];
    private int workDone;
    private int workLimit;

    private int fmin(int i, int i2) {
        return i < i2 ? i : i2;
    }

    private static byte med3(byte b, byte b2, byte b3) {
        if (b < b2) {
            if (b2 >= b3) {
                return b < b3 ? b3 : b;
            }
        } else if (b2 <= b3) {
            if (b <= b3) {
                return b;
            }
        }
        return b2;
    }

    BlockSort(Data data) {
        this.quadrant = data.sfmap;
    }

    void blockSort(Data data, int i) {
        this.workLimit = i * 30;
        int i2 = 0;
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
        while (i2 <= i) {
            if (iArr[i2] == 0) {
                data.origPtr = i2;
                return;
            }
            i2++;
        }
    }

    final void fallbackSort(Data data, int i) {
        byte[] bArr = data.block;
        int i2 = i + 1;
        int i3 = 0;
        bArr[0] = bArr[i2];
        fallbackSort(data.fmap, bArr, i2);
        for (int i4 = 0; i4 < i2; i4++) {
            int[] iArr = data.fmap;
            iArr[i4] = iArr[i4] - 1;
        }
        while (i3 < i2) {
            int[] iArr2 = data.fmap;
            if (iArr2[i3] == -1) {
                iArr2[i3] = i;
                return;
            }
            i3++;
        }
    }

    private void fallbackSimpleSort(int[] iArr, int[] iArr2, int i, int i2) {
        if (i != i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i2 - i > 3) {
                for (i3 = i2 - 4; i3 >= i; i3--) {
                    i4 = iArr[i3];
                    i5 = iArr2[i4];
                    i6 = i3 + 4;
                    while (i6 <= i2 && i5 > iArr2[iArr[i6]]) {
                        iArr[i6 - 4] = iArr[i6];
                        i6 += 4;
                    }
                    iArr[i6 - 4] = i4;
                }
            }
            for (i3 = i2 - 1; i3 >= i; i3--) {
                i4 = iArr[i3];
                i5 = iArr2[i4];
                i6 = i3 + 1;
                while (i6 <= i2 && i5 > iArr2[iArr[i6]]) {
                    iArr[i6 - 1] = iArr[i6];
                    i6++;
                }
                iArr[i6 - 1] = i4;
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
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i3 = 0;
        fpush(0, i, i2);
        long j = 0;
        int i4 = 1;
        long j2 = 0;
        int i5 = 1;
        while (i5 > 0) {
            i5--;
            int[] fpop = fpop(i5);
            int i6 = fpop[i3];
            int i7 = fpop[i4];
            if (i7 - i6 < 10) {
                fallbackSimpleSort(iArr3, iArr4, i6, i7);
            } else {
                int i8;
                int i9;
                int i10;
                j2 = ((j2 * 7621) + 1) % 32768;
                long j3 = j2 % 3;
                if (j3 == j) {
                    i8 = iArr4[iArr3[i6]];
                } else if (j3 == 1) {
                    i8 = iArr4[iArr3[(i6 + i7) >>> i4]];
                } else {
                    i8 = iArr4[iArr3[i7]];
                }
                long j4 = (long) i8;
                int i11 = i7;
                int i12 = i11;
                i3 = i6;
                int i13 = i3;
                while (true) {
                    if (i13 <= i11) {
                        int i14 = iArr4[iArr3[i13]] - ((int) j4);
                        if (i14 == 0) {
                            fswap(iArr3, i13, i3);
                            i3++;
                            i13++;
                        } else if (i14 <= 0) {
                            i13++;
                        }
                    }
                    i9 = i12;
                    while (i13 <= i11) {
                        i10 = iArr4[iArr3[i11]] - ((int) j4);
                        if (i10 == 0) {
                            fswap(iArr3, i11, i9);
                            i9--;
                        } else if (i10 < 0) {
                            break;
                        }
                        i11--;
                    }
                    if (i13 > i11) {
                        break;
                    }
                    fswap(iArr3, i13, i11);
                    i13++;
                    i11--;
                    i12 = i9;
                }
                if (i9 >= i3) {
                    i10 = fmin(i3 - i6, i13 - i3);
                    fvswap(iArr3, i6, i13 - i10, i10);
                    i10 = i7 - i9;
                    i9 -= i11;
                    i10 = fmin(i10, i9);
                    fvswap(iArr3, i11 + 1, (i7 - i10) + 1, i10);
                    i13 = ((i13 + i6) - i3) - 1;
                    i3 = (i7 - i9) + 1;
                    if (i13 - i6 > i7 - i3) {
                        i9 = i5 + 1;
                        fpush(i5, i6, i13);
                        i10 = i9 + 1;
                        fpush(i9, i3, i7);
                        i5 = i10;
                    } else {
                        i9 = i5 + 1;
                        fpush(i5, i3, i7);
                        i3 = i9 + 1;
                        fpush(i9, i6, i13);
                        i5 = i3;
                    }
                }
                i3 = 0;
                j = 0;
                i4 = 1;
            }
        }
    }

    private int[] getEclass() {
        int[] iArr = this.eclass;
        if (iArr != null) {
            return iArr;
        }
        iArr = new int[(this.quadrant.length / 2)];
        this.eclass = iArr;
        return iArr;
    }

    final void fallbackSort(int[] iArr, byte[] bArr, int i) {
        int i2;
        int[] iArr2 = new int[257];
        int[] eclass = getEclass();
        for (i2 = 0; i2 < i; i2++) {
            eclass[i2] = 0;
        }
        for (i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            iArr2[i3] = iArr2[i3] + 1;
        }
        for (i2 = 1; i2 < 257; i2++) {
            iArr2[i2] = iArr2[i2] + iArr2[i2 - 1];
        }
        for (int i4 = 0; i4 < i; i4++) {
            i2 = bArr[i4] & 255;
            i3 = iArr2[i2] - 1;
            iArr2[i2] = i3;
            iArr[i3] = i4;
        }
        BitSet bitSet = new BitSet(i + 64);
        for (bArr = null; bArr < 256; bArr++) {
            bitSet.set(iArr2[bArr]);
        }
        for (bArr = null; bArr < 32; bArr++) {
            int i5 = (bArr * 2) + i;
            bitSet.set(i5);
            bitSet.clear(i5 + 1);
        }
        bArr = 1;
        do {
            i2 = 0;
            for (i5 = 0; i5 < i; i5++) {
                if (bitSet.get(i5)) {
                    i2 = i5;
                }
                i3 = iArr[i5] - bArr;
                if (i3 < 0) {
                    i3 += i;
                }
                eclass[i3] = i2;
            }
            i2 = -1;
            i3 = 0;
            while (true) {
                i2 = bitSet.nextClearBit(i2 + 1);
                int i6 = i2 - 1;
                if (i6 >= i) {
                    break;
                }
                i2 = bitSet.nextSetBit(i2 + 1) - 1;
                if (i2 >= i) {
                    break;
                } else if (i2 > i6) {
                    i3 += (i2 - i6) + 1;
                    fallbackQSort3(iArr, eclass, i6, i2);
                    int i7 = -1;
                    while (i6 <= i2) {
                        int i8 = eclass[iArr[i6]];
                        if (i7 != i8) {
                            bitSet.set(i6);
                            i7 = i8;
                        }
                        i6++;
                    }
                }
            }
            bArr *= 2;
            if (bArr > i) {
                return;
            }
        } while (i3 != 0);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.Data r30, int r31, int r32, int r33, int r34) {
        /*
        r29 = this;
        r0 = r29;
        r1 = r30;
        r2 = r32;
        r3 = r2 - r31;
        r4 = 1;
        r3 = r3 + r4;
        r6 = 2;
        if (r3 >= r6) goto L_0x001a;
    L_0x000d:
        r1 = r0.firstAttempt;
        if (r1 == 0) goto L_0x0018;
    L_0x0011:
        r1 = r0.workDone;
        r2 = r0.workLimit;
        if (r1 <= r2) goto L_0x0018;
    L_0x0017:
        goto L_0x0019;
    L_0x0018:
        r4 = 0;
    L_0x0019:
        return r4;
    L_0x001a:
        r6 = 0;
    L_0x001b:
        r7 = INCS;
        r7 = r7[r6];
        if (r7 >= r3) goto L_0x0024;
    L_0x0021:
        r6 = r6 + 1;
        goto L_0x001b;
    L_0x0024:
        r3 = r1.fmap;
        r7 = r0.quadrant;
        r1 = r1.block;
        r8 = r34 + 1;
        r9 = r0.firstAttempt;
        r10 = r0.workLimit;
        r11 = r0.workDone;
    L_0x0032:
        r6 = r6 + -1;
        if (r6 < 0) goto L_0x01f4;
    L_0x0036:
        r12 = INCS;
        r12 = r12[r6];
        r13 = r31 + r12;
        r14 = r13 + -1;
    L_0x003e:
        if (r13 > r2) goto L_0x01f0;
    L_0x0040:
        r15 = 3;
    L_0x0041:
        if (r13 > r2) goto L_0x01da;
    L_0x0043:
        r15 = r15 + -1;
        if (r15 < 0) goto L_0x01da;
    L_0x0047:
        r16 = r3[r13];
        r17 = r16 + r33;
        r20 = r11;
        r18 = r13;
        r11 = 0;
        r19 = 0;
    L_0x0052:
        if (r11 == 0) goto L_0x0066;
    L_0x0054:
        r3[r18] = r19;
        r4 = r18 - r12;
        r18 = r4;
        if (r4 > r14) goto L_0x0067;
    L_0x005c:
        r24 = r6;
    L_0x005e:
        r27 = r12;
        r28 = r14;
    L_0x0062:
        r11 = r20;
        goto L_0x01cd;
    L_0x0066:
        r11 = 1;
    L_0x0067:
        r4 = r18 - r12;
        r4 = r3[r4];
        r21 = r4 + r33;
        r22 = r21 + 1;
        r5 = r1[r22];
        r23 = r17 + 1;
        r30 = r4;
        r4 = r1[r23];
        if (r5 != r4) goto L_0x01ae;
    L_0x0079:
        r4 = r21 + 2;
        r5 = r1[r4];
        r22 = r17 + 2;
        r24 = r6;
        r6 = r1[r22];
        if (r5 != r6) goto L_0x019d;
    L_0x0085:
        r4 = r21 + 3;
        r5 = r1[r4];
        r6 = r17 + 3;
        r25 = r11;
        r11 = r1[r6];
        if (r5 != r11) goto L_0x018e;
    L_0x0091:
        r4 = r21 + 4;
        r5 = r1[r4];
        r6 = r17 + 4;
        r11 = r1[r6];
        if (r5 != r11) goto L_0x017f;
    L_0x009b:
        r4 = r21 + 5;
        r5 = r1[r4];
        r6 = r17 + 5;
        r11 = r1[r6];
        if (r5 != r11) goto L_0x0170;
    L_0x00a5:
        r21 = r21 + 6;
        r4 = r1[r21];
        r5 = r17 + 6;
        r6 = r1[r5];
        if (r4 != r6) goto L_0x0161;
    L_0x00af:
        r4 = r34;
    L_0x00b1:
        if (r4 <= 0) goto L_0x005e;
    L_0x00b3:
        r4 = r4 + -4;
        r6 = r21 + 1;
        r11 = r1[r6];
        r22 = r5 + 1;
        r23 = r4;
        r4 = r1[r22];
        if (r11 != r4) goto L_0x0151;
    L_0x00c1:
        r4 = r7[r21];
        r11 = r7[r5];
        if (r4 != r11) goto L_0x0146;
    L_0x00c7:
        r4 = r21 + 2;
        r11 = r1[r4];
        r26 = r5 + 2;
        r27 = r12;
        r12 = r1[r26];
        if (r11 != r12) goto L_0x0139;
    L_0x00d3:
        r11 = r7[r6];
        r12 = r7[r22];
        if (r11 != r12) goto L_0x0130;
    L_0x00d9:
        r6 = r21 + 3;
        r11 = r1[r6];
        r12 = r5 + 3;
        r28 = r14;
        r14 = r1[r12];
        if (r11 != r14) goto L_0x0125;
    L_0x00e5:
        r11 = r7[r4];
        r14 = r7[r26];
        if (r11 != r14) goto L_0x011e;
    L_0x00eb:
        r4 = r21 + 4;
        r11 = r1[r4];
        r5 = r5 + 4;
        r14 = r1[r5];
        if (r11 != r14) goto L_0x0113;
    L_0x00f5:
        r11 = r7[r6];
        r14 = r7[r12];
        if (r11 != r14) goto L_0x010c;
    L_0x00fb:
        if (r4 < r8) goto L_0x00fe;
    L_0x00fd:
        r4 = r4 - r8;
    L_0x00fe:
        r21 = r4;
        if (r5 < r8) goto L_0x0103;
    L_0x0102:
        r5 = r5 - r8;
    L_0x0103:
        r20 = r20 + 1;
        r4 = r23;
        r12 = r27;
        r14 = r28;
        goto L_0x00b1;
    L_0x010c:
        r4 = r7[r6];
        r5 = r7[r12];
        if (r4 <= r5) goto L_0x0062;
    L_0x0112:
        goto L_0x015f;
    L_0x0113:
        r4 = r1[r4];
        r4 = r4 & 255;
        r5 = r1[r5];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x011d:
        goto L_0x015f;
    L_0x011e:
        r4 = r7[r4];
        r5 = r7[r26];
        if (r4 <= r5) goto L_0x0062;
    L_0x0124:
        goto L_0x015f;
    L_0x0125:
        r4 = r1[r6];
        r4 = r4 & 255;
        r5 = r1[r12];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x012f:
        goto L_0x015f;
    L_0x0130:
        r28 = r14;
        r4 = r7[r6];
        r5 = r7[r22];
        if (r4 <= r5) goto L_0x0062;
    L_0x0138:
        goto L_0x015f;
    L_0x0139:
        r28 = r14;
        r4 = r1[r4];
        r4 = r4 & 255;
        r5 = r1[r26];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x0145:
        goto L_0x015f;
    L_0x0146:
        r27 = r12;
        r28 = r14;
        r4 = r7[r21];
        r5 = r7[r5];
        if (r4 <= r5) goto L_0x0062;
    L_0x0150:
        goto L_0x015f;
    L_0x0151:
        r27 = r12;
        r28 = r14;
        r4 = r1[r6];
        r4 = r4 & 255;
        r5 = r1[r22];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x015f:
        goto L_0x01c0;
    L_0x0161:
        r27 = r12;
        r28 = r14;
        r4 = r1[r21];
        r4 = r4 & 255;
        r5 = r1[r5];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x016f:
        goto L_0x01c0;
    L_0x0170:
        r27 = r12;
        r28 = r14;
        r4 = r1[r4];
        r4 = r4 & 255;
        r5 = r1[r6];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x017e:
        goto L_0x01c0;
    L_0x017f:
        r27 = r12;
        r28 = r14;
        r4 = r1[r4];
        r4 = r4 & 255;
        r5 = r1[r6];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x018d:
        goto L_0x01c0;
    L_0x018e:
        r27 = r12;
        r28 = r14;
        r4 = r1[r4];
        r4 = r4 & 255;
        r5 = r1[r6];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x019c:
        goto L_0x01c0;
    L_0x019d:
        r25 = r11;
        r27 = r12;
        r28 = r14;
        r4 = r1[r4];
        r4 = r4 & 255;
        r5 = r1[r22];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x01ad:
        goto L_0x01c0;
    L_0x01ae:
        r24 = r6;
        r25 = r11;
        r27 = r12;
        r28 = r14;
        r4 = r1[r22];
        r4 = r4 & 255;
        r5 = r1[r23];
        r5 = r5 & 255;
        if (r4 <= r5) goto L_0x0062;
    L_0x01c0:
        r19 = r30;
        r6 = r24;
        r11 = r25;
        r12 = r27;
        r14 = r28;
        r4 = 1;
        goto L_0x0052;
    L_0x01cd:
        r3[r18] = r16;
        r13 = r13 + 1;
        r6 = r24;
        r12 = r27;
        r14 = r28;
        r4 = 1;
        goto L_0x0041;
    L_0x01da:
        r24 = r6;
        r27 = r12;
        r28 = r14;
        if (r9 == 0) goto L_0x01e7;
    L_0x01e2:
        if (r13 > r2) goto L_0x01e7;
    L_0x01e4:
        if (r11 <= r10) goto L_0x01e7;
    L_0x01e6:
        goto L_0x01f4;
    L_0x01e7:
        r6 = r24;
        r12 = r27;
        r14 = r28;
        r4 = 1;
        goto L_0x003e;
    L_0x01f0:
        r24 = r6;
        goto L_0x0032;
    L_0x01f4:
        r0.workDone = r11;
        if (r9 == 0) goto L_0x01fd;
    L_0x01f8:
        if (r11 <= r10) goto L_0x01fd;
    L_0x01fa:
        r19 = 1;
        goto L_0x01ff;
    L_0x01fd:
        r19 = 0;
    L_0x01ff:
        return r19;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.compressors.bzip2.BlockSort.mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data, int, int, int, int):boolean");
    }

    private static void vswap(int[] iArr, int i, int i2, int i3) {
        i3 += i;
        while (i < i3) {
            int i4 = iArr[i];
            int i5 = i + 1;
            iArr[i] = iArr[i2];
            i = i2 + 1;
            iArr[i2] = i4;
            i2 = i;
            i = i5;
        }
    }

    private void mainQSort3(Data data, int i, int i2, int i3, int i4) {
        Data data2 = data;
        int[] iArr = this.stack_ll;
        int[] iArr2 = this.stack_hh;
        int[] iArr3 = this.stack_dd;
        int[] iArr4 = data2.fmap;
        byte[] bArr = data2.block;
        iArr[0] = i;
        iArr2[0] = i2;
        iArr3[0] = i3;
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int i7 = i6 - 1;
            if (i7 >= 0) {
                BlockSort blockSort;
                int i8 = iArr[i7];
                int i9 = iArr2[i7];
                int i10 = iArr3[i7];
                if (i9 - i8 >= 20) {
                    if (i10 <= 10) {
                        int i11;
                        int i12;
                        i6 = i10 + 1;
                        int med3 = med3(bArr[iArr4[i8] + i6], bArr[iArr4[i9] + i6], bArr[iArr4[(i8 + i9) >>> i5] + i6]) & 255;
                        int i13 = i8;
                        i5 = i13;
                        int i14 = i9;
                        int i15 = i14;
                        while (true) {
                            if (i13 <= i14) {
                                i11 = (bArr[iArr4[i13] + i6] & 255) - med3;
                                if (i11 == 0) {
                                    i11 = iArr4[i13];
                                    int i16 = i13 + 1;
                                    iArr4[i13] = iArr4[i5];
                                    i13 = i5 + 1;
                                    iArr4[i5] = i11;
                                    i5 = i13;
                                    i13 = i16;
                                } else if (i11 < 0) {
                                    i13++;
                                }
                                blockSort = this;
                            }
                            i11 = i15;
                            while (i13 <= i14) {
                                i12 = (bArr[iArr4[i14] + i6] & 255) - med3;
                                if (i12 != 0) {
                                    if (i12 <= 0) {
                                        break;
                                    }
                                    i14--;
                                } else {
                                    i12 = iArr4[i14];
                                    i15 = i14 - 1;
                                    iArr4[i14] = iArr4[i11];
                                    i14 = i11 - 1;
                                    iArr4[i11] = i12;
                                    i11 = i14;
                                    i14 = i15;
                                }
                                data2 = data;
                            }
                            if (i13 > i14) {
                                break;
                            }
                            i12 = iArr4[i13];
                            i15 = i13 + 1;
                            iArr4[i13] = iArr4[i14];
                            i13 = i14 - 1;
                            iArr4[i14] = i12;
                            data2 = data;
                            i14 = i13;
                            i13 = i15;
                            i15 = i11;
                            blockSort = this;
                        }
                        if (i11 < i5) {
                            iArr[i7] = i8;
                            iArr2[i7] = i9;
                            iArr3[i7] = i6;
                            i6 = i7 + 1;
                            i5 = 1;
                            blockSort = this;
                            data2 = data;
                        } else {
                            med3 = i5 - i8;
                            i12 = i13 - i5;
                            if (med3 >= i12) {
                                med3 = i12;
                            }
                            vswap(iArr4, i8, i13 - med3, med3);
                            med3 = i9 - i11;
                            i11 -= i14;
                            if (med3 >= i11) {
                                med3 = i11;
                            }
                            vswap(iArr4, i13, (i9 - med3) + 1, med3);
                            i13 = ((i13 + i8) - i5) - 1;
                            med3 = (i9 - i11) + 1;
                            iArr[i7] = i8;
                            iArr2[i7] = i13;
                            iArr3[i7] = i10;
                            i7++;
                            iArr[i7] = i13 + 1;
                            iArr2[i7] = med3 - 1;
                            iArr3[i7] = i6;
                            i7++;
                            iArr[i7] = med3;
                            iArr2[i7] = i9;
                            iArr3[i7] = i10;
                            i7++;
                            i6 = i7;
                            i5 = 1;
                            blockSort = this;
                            data2 = data;
                        }
                    }
                }
                if (mainSimpleSort(data, i8, i9, i10, i4)) {
                    return;
                }
                i6 = i7;
                i5 = 1;
                blockSort = this;
                data2 = data;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    final void mainSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.Data r30, int r31) {
        /*
        r29 = this;
        r6 = r29;
        r7 = r30;
        r8 = r31;
        r9 = r6.mainSort_runningOrder;
        r10 = r6.mainSort_copy;
        r11 = r6.mainSort_bigDone;
        r12 = r6.ftab;
        r13 = r7.block;
        r14 = r7.fmap;
        r15 = r6.quadrant;
        r5 = r6.workLimit;
        r4 = r6.firstAttempt;
        r0 = 65537; // 0x10001 float:9.1837E-41 double:3.23796E-319;
    L_0x001b:
        r0 = r0 + -1;
        r16 = 0;
        if (r0 < 0) goto L_0x0024;
    L_0x0021:
        r12[r0] = r16;
        goto L_0x001b;
    L_0x0024:
        r0 = 0;
    L_0x0025:
        r3 = 20;
        r2 = 1;
        if (r0 >= r3) goto L_0x003a;
    L_0x002a:
        r1 = r8 + r0;
        r1 = r1 + 2;
        r3 = r8 + 1;
        r3 = r0 % r3;
        r3 = r3 + r2;
        r2 = r13[r3];
        r13[r1] = r2;
        r0 = r0 + 1;
        goto L_0x0025;
    L_0x003a:
        r0 = r8 + 20;
        r0 = r0 + r2;
    L_0x003d:
        r0 = r0 + -1;
        if (r0 < 0) goto L_0x0044;
    L_0x0041:
        r15[r0] = r16;
        goto L_0x003d;
    L_0x0044:
        r0 = r8 + 1;
        r1 = r13[r0];
        r13[r16] = r1;
        r1 = r13[r16];
        r17 = r4;
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r1 = r1 & r4;
        r18 = r1;
        r1 = 0;
    L_0x0054:
        if (r1 > r8) goto L_0x006a;
    L_0x0056:
        r1 = r1 + 1;
        r3 = r13[r1];
        r3 = r3 & r4;
        r18 = r18 << 8;
        r18 = r18 + r3;
        r20 = r12[r18];
        r20 = r20 + 1;
        r12[r18] = r20;
        r18 = r3;
        r3 = 20;
        goto L_0x0054;
    L_0x006a:
        r1 = 1;
    L_0x006b:
        r3 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r1 > r3) goto L_0x007c;
    L_0x006f:
        r3 = r12[r1];
        r18 = r1 + -1;
        r18 = r12[r18];
        r3 = r3 + r18;
        r12[r1] = r3;
        r1 = r1 + 1;
        goto L_0x006b;
    L_0x007c:
        r1 = r13[r2];
        r1 = r1 & r4;
        r3 = r1;
        r1 = 0;
    L_0x0081:
        if (r1 >= r8) goto L_0x009a;
    L_0x0083:
        r18 = r1 + 2;
        r2 = r13[r18];
        r2 = r2 & r4;
        r3 = r3 << 8;
        r3 = r3 + r2;
        r18 = r12[r3];
        r20 = 1;
        r18 = r18 + -1;
        r12[r3] = r18;
        r14[r18] = r1;
        r1 = r1 + 1;
        r3 = r2;
        r2 = 1;
        goto L_0x0081;
    L_0x009a:
        r20 = 1;
        r0 = r13[r0];
        r0 = r0 & r4;
        r0 = r0 << 8;
        r1 = r13[r20];
        r1 = r1 & r4;
        r0 = r0 + r1;
        r1 = r12[r0];
        r1 = r1 + -1;
        r12[r0] = r1;
        r14[r1] = r8;
        r18 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        r0 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
    L_0x00b1:
        r0 = r0 + -1;
        if (r0 < 0) goto L_0x00ba;
    L_0x00b5:
        r11[r0] = r16;
        r9[r0] = r0;
        goto L_0x00b1;
    L_0x00ba:
        r0 = 364; // 0x16c float:5.1E-43 double:1.8E-321;
    L_0x00bc:
        r1 = 1;
        if (r0 == r1) goto L_0x0105;
    L_0x00bf:
        r0 = r0 / 3;
        r1 = r0;
    L_0x00c2:
        if (r1 > r4) goto L_0x00bc;
    L_0x00c4:
        r2 = r9[r1];
        r3 = r2 + 1;
        r3 = r3 << 8;
        r3 = r12[r3];
        r21 = r2 << 8;
        r21 = r12[r21];
        r3 = r3 - r21;
        r4 = r0 + -1;
        r22 = r1 - r0;
        r22 = r9[r22];
        r23 = r1;
    L_0x00da:
        r24 = r22 + 1;
        r24 = r24 << 8;
        r24 = r12[r24];
        r25 = r22 << 8;
        r25 = r12[r25];
        r26 = r5;
        r5 = r24 - r25;
        if (r5 <= r3) goto L_0x00fa;
    L_0x00ea:
        r9[r23] = r22;
        r5 = r23 - r0;
        if (r5 > r4) goto L_0x00f1;
    L_0x00f0:
        goto L_0x00fc;
    L_0x00f1:
        r22 = r5 - r0;
        r22 = r9[r22];
        r23 = r5;
        r5 = r26;
        goto L_0x00da;
    L_0x00fa:
        r5 = r23;
    L_0x00fc:
        r9[r5] = r2;
        r1 = r1 + 1;
        r5 = r26;
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        goto L_0x00c2;
    L_0x0105:
        r26 = r5;
        r5 = 0;
    L_0x0108:
        if (r5 > r4) goto L_0x0221;
    L_0x010a:
        r21 = r9[r5];
        r3 = 0;
    L_0x010d:
        r2 = 2097152; // 0x200000 float:2.938736E-39 double:1.0361308E-317;
        r0 = -2097153; // 0xffffffffffdfffff float:NaN double:NaN;
        if (r3 > r4) goto L_0x017c;
    L_0x0114:
        r1 = r21 << 8;
        r22 = r1 + r3;
        r23 = r12[r22];
        r1 = r23 & r2;
        if (r1 == r2) goto L_0x0167;
    L_0x011e:
        r1 = r23 & r0;
        r24 = r22 + 1;
        r24 = r12[r24];
        r0 = r24 & r0;
        r20 = 1;
        r0 = r0 + -1;
        if (r0 <= r1) goto L_0x0157;
    L_0x012c:
        r24 = 2;
        r25 = r0;
        r0 = r29;
        r27 = r1;
        r1 = r30;
        r20 = 2097152; // 0x200000 float:2.938736E-39 double:1.0361308E-317;
        r28 = 1;
        r2 = r27;
        r19 = r3;
        r7 = 20;
        r3 = r25;
        r7 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r4 = r24;
        r7 = r26;
        r26 = r9;
        r9 = r5;
        r5 = r31;
        r0.mainQSort3(r1, r2, r3, r4, r5);
        if (r17 == 0) goto L_0x0162;
    L_0x0152:
        r0 = r6.workDone;
        if (r0 <= r7) goto L_0x0162;
    L_0x0156:
        return;
    L_0x0157:
        r19 = r3;
        r7 = r26;
        r20 = 2097152; // 0x200000 float:2.938736E-39 double:1.0361308E-317;
        r28 = 1;
        r26 = r9;
        r9 = r5;
    L_0x0162:
        r0 = r23 | r20;
        r12[r22] = r0;
        goto L_0x0170;
    L_0x0167:
        r19 = r3;
        r7 = r26;
        r28 = 1;
        r26 = r9;
        r9 = r5;
    L_0x0170:
        r3 = r19 + 1;
        r5 = r9;
        r9 = r26;
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r26 = r7;
        r7 = r30;
        goto L_0x010d;
    L_0x017c:
        r7 = r26;
        r20 = 2097152; // 0x200000 float:2.938736E-39 double:1.0361308E-317;
        r28 = 1;
        r26 = r9;
        r9 = r5;
        r1 = 0;
    L_0x0186:
        r2 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        if (r1 > r2) goto L_0x0196;
    L_0x018a:
        r2 = r1 << 8;
        r2 = r2 + r21;
        r2 = r12[r2];
        r2 = r2 & r0;
        r10[r1] = r2;
        r1 = r1 + 1;
        goto L_0x0186;
    L_0x0196:
        r1 = r21 << 8;
        r2 = r12[r1];
        r2 = r2 & r0;
        r3 = r21 + 1;
        r3 = r3 << 8;
        r4 = r12[r3];
        r4 = r4 & r0;
    L_0x01a2:
        if (r2 >= r4) goto L_0x01c9;
    L_0x01a4:
        r5 = r14[r2];
        r0 = r13[r5];
        r22 = r4;
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r0 = r0 & r4;
        r4 = r11[r0];
        if (r4 != 0) goto L_0x01c1;
    L_0x01b1:
        r4 = r10[r0];
        if (r5 != 0) goto L_0x01b7;
    L_0x01b5:
        r5 = r8;
        goto L_0x01b9;
    L_0x01b7:
        r5 = r5 + -1;
    L_0x01b9:
        r14[r4] = r5;
        r4 = r10[r0];
        r4 = r4 + 1;
        r10[r0] = r4;
    L_0x01c1:
        r2 = r2 + 1;
        r4 = r22;
        r0 = -2097153; // 0xffffffffffdfffff float:NaN double:NaN;
        goto L_0x01a2;
    L_0x01c9:
        r0 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
    L_0x01cb:
        r0 = r0 + -1;
        if (r0 < 0) goto L_0x01da;
    L_0x01cf:
        r2 = r0 << 8;
        r2 = r2 + r21;
        r4 = r12[r2];
        r4 = r4 | r20;
        r12[r2] = r4;
        goto L_0x01cb;
    L_0x01da:
        r11[r21] = r28;
        r0 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        if (r9 >= r0) goto L_0x0213;
    L_0x01e0:
        r1 = r12[r1];
        r2 = -2097153; // 0xffffffffffdfffff float:NaN double:NaN;
        r1 = r1 & r2;
        r3 = r12[r3];
        r2 = r2 & r3;
        r2 = r2 - r1;
        r3 = 0;
    L_0x01eb:
        r4 = r2 >> r3;
        r5 = 65534; // 0xfffe float:9.1833E-41 double:3.2378E-319;
        if (r4 <= r5) goto L_0x01f5;
    L_0x01f2:
        r3 = r3 + 1;
        goto L_0x01eb;
    L_0x01f5:
        r4 = 0;
    L_0x01f6:
        if (r4 >= r2) goto L_0x0213;
    L_0x01f8:
        r5 = r1 + r4;
        r5 = r14[r5];
        r0 = r4 >> r3;
        r0 = (char) r0;
        r15[r5] = r0;
        r19 = r1;
        r1 = 20;
        if (r5 >= r1) goto L_0x020c;
    L_0x0207:
        r5 = r5 + r8;
        r5 = r5 + 1;
        r15[r5] = r0;
    L_0x020c:
        r4 = r4 + 1;
        r1 = r19;
        r0 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        goto L_0x01f6;
    L_0x0213:
        r1 = 20;
        r5 = r9 + 1;
        r9 = r26;
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r26 = r7;
        r7 = r30;
        goto L_0x0108;
    L_0x0221:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data, int):void");
    }
}
