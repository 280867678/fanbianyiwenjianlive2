package com.tencent.tinker.bsdiff;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes5.dex */
public class BSDiff {
    private static final byte[] MAGIC_BYTES = {77, 105, 99, 114, 111, 77, 115, 103};

    private static void split(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        int i4;
        if (i2 < 16) {
            int i5 = i;
            while (true) {
                int i6 = i + i2;
                if (i5 < i6) {
                    int i7 = iArr2[iArr[i5] + i3];
                    int i8 = 1;
                    int i9 = 1;
                    while (true) {
                        int i10 = i5 + i8;
                        if (i10 >= i6) {
                            break;
                        }
                        if (iArr2[iArr[i10] + i3] < i7) {
                            i7 = iArr2[iArr[i10] + i3];
                            i9 = 0;
                        }
                        if (iArr2[iArr[i10] + i3] == i7) {
                            int i11 = i5 + i9;
                            int i12 = iArr[i11];
                            iArr[i11] = iArr[i10];
                            iArr[i10] = i12;
                            i9++;
                        }
                        i8++;
                    }
                    for (int i13 = 0; i13 < i9; i13++) {
                        iArr2[iArr[i5 + i13]] = (i5 + i9) - 1;
                    }
                    if (i9 == 1) {
                        iArr[i5] = -1;
                    }
                    i5 += i9;
                } else {
                    return;
                }
            }
        } else {
            int i14 = iArr2[iArr[(i2 / 2) + i] + i3];
            int i15 = i;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                i4 = i + i2;
                if (i15 >= i4) {
                    break;
                }
                if (iArr2[iArr[i15] + i3] < i14) {
                    i16++;
                }
                if (iArr2[iArr[i15] + i3] == i14) {
                    i17++;
                }
                i15++;
            }
            int i18 = i16 + i;
            int i19 = i17 + i18;
            int i20 = i;
            int i21 = 0;
            int i22 = 0;
            while (i20 < i18) {
                if (iArr2[iArr[i20] + i3] < i14) {
                    i20++;
                } else if (iArr2[iArr[i20] + i3] == i14) {
                    int i23 = iArr[i20];
                    int i24 = i18 + i21;
                    iArr[i20] = iArr[i24];
                    iArr[i24] = i23;
                    i21++;
                } else {
                    int i25 = iArr[i20];
                    int i26 = i19 + i22;
                    iArr[i20] = iArr[i26];
                    iArr[i26] = i25;
                    i22++;
                }
            }
            while (true) {
                int i27 = i18 + i21;
                if (i27 >= i19) {
                    break;
                } else if (iArr2[iArr[i27] + i3] == i14) {
                    i21++;
                } else {
                    int i28 = iArr[i27];
                    int i29 = i19 + i22;
                    iArr[i27] = iArr[i29];
                    iArr[i29] = i28;
                    i22++;
                }
            }
            if (i18 > i) {
                split(iArr, iArr2, i, i18 - i, i3);
            }
            for (int i30 = 0; i30 < i19 - i18; i30++) {
                iArr2[iArr[i18 + i30]] = i19 - 1;
            }
            if (i18 == i19 - 1) {
                iArr[i18] = -1;
            }
            if (i4 > i19) {
                split(iArr, iArr2, i19, i4 - i19, i3);
            }
        }
    }

    private static void qsufsort(int[] iArr, int[] iArr2, byte[] bArr, int i) {
        int i2;
        int i3;
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = 255 & bArr[i4];
            iArr3[i5] = iArr3[i5] + 1;
        }
        for (int i6 = 1; i6 < 256; i6++) {
            iArr3[i6] = iArr3[i6] + iArr3[i6 - 1];
        }
        for (int i7 = 255; i7 > 0; i7--) {
            iArr3[i7] = iArr3[i7 - 1];
        }
        iArr3[0] = 0;
        for (int i8 = 0; i8 < i; i8++) {
            int i9 = bArr[i8] & 255;
            int i10 = iArr3[i9] + 1;
            iArr3[i9] = i10;
            iArr[i10] = i8;
        }
        iArr[0] = i;
        for (int i11 = 0; i11 < i; i11++) {
            iArr2[i11] = iArr3[bArr[i11] & 255];
        }
        iArr2[i] = 0;
        for (int i12 = 1; i12 < 256; i12++) {
            if (iArr3[i12] == iArr3[i12 - 1] + 1) {
                iArr[iArr3[i12]] = -1;
            }
        }
        iArr[0] = -1;
        int i13 = 1;
        while (true) {
            i2 = i + 1;
            if (iArr[0] != (-i2)) {
                int i14 = 0;
                while (true) {
                    i3 = 0;
                    while (i14 < i2) {
                        if (iArr[i14] < 0) {
                            i3 -= iArr[i14];
                            i14 -= iArr[i14];
                        } else {
                            if (i3 != 0) {
                                iArr[i14 - i3] = -i3;
                            }
                            int i15 = (iArr2[iArr[i14]] + 1) - i14;
                            split(iArr, iArr2, i14, i15, i13);
                            i14 += i15;
                        }
                    }
                    break;
                }
                if (i3 != 0) {
                    iArr[i14 - i3] = -i3;
                }
                i13 += i13;
            }
        }
        for (int i16 = 0; i16 < i2; i16++) {
            iArr[iArr2[i16]] = i16;
        }
    }

    private static int search(int[] iArr, byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, int i5, IntByRef intByRef) {
        int i6 = i5 - i4;
        if (i6 < 2) {
            int matchlen = matchlen(bArr, i, iArr[i4], bArr2, i2, i3);
            int matchlen2 = matchlen(bArr, i, iArr[i5], bArr2, i2, i3);
            if (matchlen > matchlen2) {
                intByRef.value = iArr[i4];
                return matchlen;
            }
            intByRef.value = iArr[i5];
            return matchlen2;
        }
        int i7 = i4 + (i6 / 2);
        if (memcmp(bArr, i, iArr[i7], bArr2, i2, i3) < 0) {
            return search(iArr, bArr, i, bArr2, i2, i3, i7, i5, intByRef);
        }
        return search(iArr, bArr, i, bArr2, i2, i3, i4, i7, intByRef);
    }

    private static int matchlen(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int min = Math.min(i - i2, i3 - i4);
        for (int i5 = 0; i5 < min; i5++) {
            if (bArr[i2 + i5] != bArr2[i4 + i5]) {
                return i5;
            }
        }
        return min;
    }

    private static int memcmp(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i - i2;
        int i6 = i3 - i4;
        if (i5 > i6) {
            i5 = i6;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = i7 + i2;
            int i9 = i7 + i4;
            if (bArr[i8] != bArr2[i9]) {
                return bArr[i8] < bArr2[i9] ? -1 : 1;
            }
        }
        return 0;
    }

    public static void bsdiff(File file, File file2, File file3) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        try {
            fileOutputStream.write(bsdiff(bufferedInputStream, (int) file.length(), bufferedInputStream2, (int) file2.length()));
        } finally {
            fileOutputStream.close();
        }
    }

    public static byte[] bsdiff(InputStream inputStream, int i, InputStream inputStream2, int i2) throws IOException {
        byte[] bArr = new byte[i];
        BSUtil.readFromStream(inputStream, bArr, 0, i);
        inputStream.close();
        byte[] bArr2 = new byte[i2];
        BSUtil.readFromStream(inputStream2, bArr2, 0, i2);
        inputStream2.close();
        return bsdiff(bArr, i, bArr2, i2);
    }

    public static byte[] bsdiff(byte[] bArr, int i, byte[] bArr2, int i2) throws IOException {
        int i3;
        IntByRef intByRef;
        DataOutputStream dataOutputStream;
        GZIPOutputStream gZIPOutputStream;
        long j;
        DataOutputStream dataOutputStream2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = i;
        int i13 = i12 + 1;
        int[] iArr = new int[i13];
        qsufsort(iArr, new int[i13], bArr, i12);
        byte[] bArr3 = new byte[i2];
        byte[] bArr4 = new byte[i2];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream3 = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream3.write(MAGIC_BYTES);
        dataOutputStream3.writeLong(-1L);
        dataOutputStream3.writeLong(-1L);
        long j2 = i2;
        dataOutputStream3.writeLong(j2);
        dataOutputStream3.flush();
        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(dataOutputStream3);
        DataOutputStream dataOutputStream4 = new DataOutputStream(gZIPOutputStream2);
        IntByRef intByRef2 = new IntByRef();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (i14 < i2) {
            int i21 = i14 + i17;
            int i22 = i21;
            int i23 = i17;
            int i24 = 0;
            while (true) {
                if (i21 >= i2) {
                    i3 = i15;
                    intByRef = intByRef2;
                    dataOutputStream = dataOutputStream4;
                    gZIPOutputStream = gZIPOutputStream2;
                    j = j2;
                    dataOutputStream2 = dataOutputStream3;
                    i4 = i21;
                    i5 = i24;
                    i6 = i23;
                    break;
                }
                int i25 = i21;
                i3 = i15;
                intByRef = intByRef2;
                dataOutputStream = dataOutputStream4;
                gZIPOutputStream = gZIPOutputStream2;
                j = j2;
                dataOutputStream2 = dataOutputStream3;
                i6 = search(iArr, bArr, i, bArr2, i2, i25, 0, i, intByRef);
                i5 = i24;
                int i26 = i22;
                i4 = i25;
                while (i26 < i4 + i6) {
                    int i27 = i26 + i18;
                    if (i27 < i12 && bArr[i27] == bArr2[i26]) {
                        i5++;
                    }
                    i26++;
                }
                if ((i6 == i5 && i6 != 0) || i6 > i5 + 8) {
                    break;
                }
                int i28 = i4 + i18;
                if (i28 < i12 && bArr[i28] == bArr2[i4]) {
                    i5--;
                }
                i24 = i5;
                i21 = i4 + 1;
                i23 = i6;
                i22 = i26;
                i15 = i3;
                intByRef2 = intByRef;
                dataOutputStream4 = dataOutputStream;
                gZIPOutputStream2 = gZIPOutputStream;
                j2 = j;
                dataOutputStream3 = dataOutputStream2;
            }
            if (i6 != i5 || i4 == i2) {
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                while (true) {
                    int i33 = i19 + i29;
                    if (i33 >= i4 || (i11 = i20 + i29) >= i12) {
                        break;
                    }
                    if (bArr[i11] == bArr2[i33]) {
                        i30++;
                    }
                    i29++;
                    if ((i30 * 2) - i29 > (i31 * 2) - i32) {
                        i32 = i29;
                        i31 = i30;
                    }
                }
                if (i4 < i2) {
                    i7 = 0;
                    int i34 = 0;
                    int i35 = 0;
                    for (int i36 = 1; i4 >= i19 + i36 && intByRef.value >= i36; i36++) {
                        if (bArr[intByRef.value - i36] == bArr2[i4 - i36]) {
                            i34++;
                        }
                        if ((i34 * 2) - i36 > (i35 * 2) - i7) {
                            i7 = i36;
                            i35 = i34;
                        }
                    }
                } else {
                    i7 = 0;
                }
                int i37 = i19 + i32;
                int i38 = i4 - i7;
                if (i37 > i38) {
                    int i39 = i37 - i38;
                    i8 = i6;
                    int i40 = 0;
                    int i41 = 0;
                    int i42 = 0;
                    int i43 = 0;
                    while (i41 < i39) {
                        i37 = i37;
                        if (bArr2[(i37 - i39) + i41] == bArr[((i20 + i32) - i39) + i41]) {
                            i43++;
                        }
                        if (bArr2[i38 + i41] == bArr[(intByRef.value - i7) + i41]) {
                            i43--;
                        }
                        int i44 = i43;
                        if (i44 > i40) {
                            i42 = i41 + 1;
                            i40 = i44;
                        }
                        i41++;
                        i43 = i44;
                    }
                    i32 += i42 - i39;
                    i7 -= i42;
                } else {
                    i8 = i6;
                }
                for (int i45 = 0; i45 < i32; i45++) {
                    bArr3[i3 + i45] = (byte) (bArr2[i19 + i45] - bArr[i20 + i45]);
                }
                int i46 = i3;
                int i47 = 0;
                while (true) {
                    i9 = i4 - i7;
                    int i48 = i19 + i32;
                    i10 = i9 - i48;
                    if (i47 >= i10) {
                        break;
                    }
                    int i49 = i16;
                    bArr4[i49 + i47] = bArr2[i48 + i47];
                    i47++;
                    i16 = i49;
                }
                i15 = i46 + i32;
                i16 += i10;
                DataOutputStream dataOutputStream5 = dataOutputStream;
                dataOutputStream5.writeInt(i32);
                dataOutputStream5.writeInt(i10);
                dataOutputStream5.writeInt((intByRef.value - i7) - (i20 + i32));
                i20 = intByRef.value - i7;
                i18 = intByRef.value - i4;
                i12 = i;
                i19 = i9;
                dataOutputStream4 = dataOutputStream5;
                i17 = i8;
                intByRef2 = intByRef;
                gZIPOutputStream2 = gZIPOutputStream;
                j2 = j;
                dataOutputStream3 = dataOutputStream2;
                i14 = i4;
            } else {
                i17 = i6;
                i14 = i4;
                i15 = i3;
                intByRef2 = intByRef;
                dataOutputStream4 = dataOutputStream;
                gZIPOutputStream2 = gZIPOutputStream;
                j2 = j;
                dataOutputStream3 = dataOutputStream2;
            }
        }
        DataOutputStream dataOutputStream6 = dataOutputStream3;
        dataOutputStream4.flush();
        gZIPOutputStream2.finish();
        int size = dataOutputStream6.size() - 32;
        GZIPOutputStream gZIPOutputStream3 = new GZIPOutputStream(dataOutputStream6);
        gZIPOutputStream3.write(bArr3, 0, i15);
        gZIPOutputStream3.finish();
        gZIPOutputStream3.flush();
        GZIPOutputStream gZIPOutputStream4 = new GZIPOutputStream(dataOutputStream6);
        gZIPOutputStream4.write(bArr4, 0, i16);
        gZIPOutputStream4.finish();
        gZIPOutputStream4.flush();
        dataOutputStream6.close();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(32);
        DataOutputStream dataOutputStream7 = new DataOutputStream(byteArrayOutputStream2);
        dataOutputStream7.write(MAGIC_BYTES);
        dataOutputStream7.writeLong(size);
        dataOutputStream7.writeLong((dataOutputStream6.size() - size) - 32);
        dataOutputStream7.writeLong(j2);
        dataOutputStream7.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        System.arraycopy(byteArray2, 0, byteArray, 0, byteArray2.length);
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class IntByRef {
        private int value;

        private IntByRef() {
        }
    }
}
