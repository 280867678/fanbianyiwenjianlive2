package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Version;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public final class MatrixUtil {

    /* renamed from: a */
    public static final int[][] f28499a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    public static final int[][] f28500b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    public static final int[][] f28501c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, -1}, new int[]{6, 34, 62, 90, 118, TbsListener.ErrorCode.NEEDDOWNLOAD_7, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, TbsListener.ErrorCode.STARTDOWNLOAD_3}, new int[]{6, 26, 54, 82, 110, 138, TbsListener.ErrorCode.STARTDOWNLOAD_7}, new int[]{6, 30, 58, 86, 114, TbsListener.ErrorCode.NEEDDOWNLOAD_3, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE}};

    /* renamed from: d */
    public static final int[][] f28502d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: a */
    public static int m15015a(int i) {
        int i2 = 0;
        while (i != 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    /* renamed from: a */
    public static void m15006a(ByteMatrix byteMatrix) {
        byteMatrix.m15049a((byte) -1);
    }

    /* renamed from: b */
    public static void m15002b(ByteMatrix byteMatrix) throws WriterException {
        if (byteMatrix.m15048a(8, byteMatrix.m15044b() - 8) != 0) {
            byteMatrix.m15046a(8, byteMatrix.m15044b() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: b */
    public static boolean m15005b(int i) {
        return i == -1;
    }

    /* renamed from: c */
    public static void m15000c(Version version, ByteMatrix byteMatrix) throws WriterException {
        if (version.m15063e() >= 7) {
            BitArray bitArray = new BitArray();
            m15008a(version, bitArray);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                int i3 = i2;
                for (int i4 = 0; i4 < 3; i4++) {
                    boolean b = bitArray.m15131b(i3);
                    i3--;
                    byteMatrix.m15045a(i, (byteMatrix.m15044b() - 11) + i4, b);
                    byteMatrix.m15045a((byteMatrix.m15044b() - 11) + i4, i, b);
                }
                i++;
                i2 = i3;
            }
        }
    }

    /* renamed from: d */
    public static void m14997d(ByteMatrix byteMatrix) {
        int i = 8;
        while (i < byteMatrix.m15043c() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m15005b(byteMatrix.m15048a(i, 6))) {
                byteMatrix.m15046a(i, 6, i3);
            }
            if (m15005b(byteMatrix.m15048a(6, i))) {
                byteMatrix.m15046a(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: a */
    public static void m15011a(BitArray bitArray, ErrorCorrectionLevel errorCorrectionLevel, Version version, int i, ByteMatrix byteMatrix) throws WriterException {
        m15006a(byteMatrix);
        m15007a(version, byteMatrix);
        m15009a(errorCorrectionLevel, i, byteMatrix);
        m15000c(version, byteMatrix);
        m15012a(bitArray, i, byteMatrix);
    }

    /* renamed from: b */
    public static void m15004b(int i, int i2, ByteMatrix byteMatrix) {
        for (int i3 = 0; i3 < 5; i3++) {
            for (int i4 = 0; i4 < 5; i4++) {
                byteMatrix.m15046a(i + i4, i2 + i3, f28500b[i3][i4]);
            }
        }
    }

    /* renamed from: b */
    public static void m15003b(Version version, ByteMatrix byteMatrix) {
        if (version.m15063e() >= 2) {
            int e = version.m15063e() - 1;
            int[][] iArr = f28501c;
            int[] iArr2 = iArr[e];
            int length = iArr[e].length;
            for (int i = 0; i < length; i++) {
                for (int i2 = 0; i2 < length; i2++) {
                    int i3 = iArr2[i];
                    int i4 = iArr2[i2];
                    if (!(i4 == -1 || i3 == -1 || !m15005b(byteMatrix.m15048a(i4, i3)))) {
                        m15004b(i4 - 2, i3 - 2, byteMatrix);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m15007a(Version version, ByteMatrix byteMatrix) throws WriterException {
        m14999c(byteMatrix);
        m15002b(byteMatrix);
        m15003b(version, byteMatrix);
        m14997d(byteMatrix);
    }

    /* renamed from: c */
    public static void m15001c(int i, int i2, ByteMatrix byteMatrix) {
        for (int i3 = 0; i3 < 7; i3++) {
            for (int i4 = 0; i4 < 7; i4++) {
                byteMatrix.m15046a(i + i4, i2 + i3, f28499a[i3][i4]);
            }
        }
    }

    /* renamed from: d */
    public static void m14998d(int i, int i2, ByteMatrix byteMatrix) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m15005b(byteMatrix.m15048a(i, i4))) {
                byteMatrix.m15046a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    public static void m14999c(ByteMatrix byteMatrix) throws WriterException {
        int length = f28499a[0].length;
        m15001c(0, 0, byteMatrix);
        m15001c(byteMatrix.m15043c() - length, 0, byteMatrix);
        m15001c(0, byteMatrix.m15043c() - length, byteMatrix);
        m15013a(0, 7, byteMatrix);
        m15013a(byteMatrix.m15043c() - 8, 7, byteMatrix);
        m15013a(0, byteMatrix.m15043c() - 8, byteMatrix);
        m14998d(7, 0, byteMatrix);
        m14998d((byteMatrix.m15044b() - 7) - 1, 0, byteMatrix);
        m14998d(7, byteMatrix.m15044b() - 7, byteMatrix);
    }

    /* renamed from: a */
    public static void m15009a(ErrorCorrectionLevel errorCorrectionLevel, int i, ByteMatrix byteMatrix) throws WriterException {
        BitArray bitArray = new BitArray();
        m15010a(errorCorrectionLevel, i, bitArray);
        for (int i2 = 0; i2 < bitArray.m15137a(); i2++) {
            boolean b = bitArray.m15131b((bitArray.m15137a() - 1) - i2);
            int[][] iArr = f28502d;
            byteMatrix.m15045a(iArr[i2][0], iArr[i2][1], b);
            if (i2 < 8) {
                byteMatrix.m15045a((byteMatrix.m15043c() - i2) - 1, 8, b);
            } else {
                byteMatrix.m15045a(8, (byteMatrix.m15044b() - 7) + (i2 - 8), b);
            }
        }
    }

    /* renamed from: a */
    public static void m15012a(BitArray bitArray, int i, ByteMatrix byteMatrix) throws WriterException {
        boolean z;
        int c = byteMatrix.m15043c() - 1;
        int b = byteMatrix.m15044b() - 1;
        int i2 = 0;
        int i3 = -1;
        while (c > 0) {
            if (c == 6) {
                c--;
            }
            while (b >= 0 && b < byteMatrix.m15044b()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = c - i5;
                    if (m15005b(byteMatrix.m15048a(i6, b))) {
                        if (i4 < bitArray.m15137a()) {
                            z = bitArray.m15131b(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && MaskUtil.m15023a(i, i6, b)) {
                            z = !z;
                        }
                        byteMatrix.m15045a(i6, b, z);
                    }
                }
                b += i3;
                i2 = i4;
            }
            i3 = -i3;
            b += i3;
            c -= 2;
        }
        if (i2 != bitArray.m15137a()) {
            throw new WriterException("Not all bits consumed: " + i2 + '/' + bitArray.m15137a());
        }
    }

    /* renamed from: a */
    public static int m15014a(int i, int i2) {
        if (i2 != 0) {
            int a = m15015a(i2);
            int i3 = i << (a - 1);
            while (m15015a(i3) >= a) {
                i3 ^= i2 << (m15015a(i3) - a);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    public static void m15010a(ErrorCorrectionLevel errorCorrectionLevel, int i, BitArray bitArray) throws WriterException {
        if (QRCode.m14995a(i)) {
            int c = (errorCorrectionLevel.m15072c() << 3) | i;
            bitArray.m15135a(c, 5);
            bitArray.m15135a(m15014a(c, 1335), 10);
            BitArray bitArray2 = new BitArray();
            bitArray2.m15135a(21522, 15);
            bitArray.m15130b(bitArray2);
            if (bitArray.m15137a() != 15) {
                throw new WriterException("should not happen but we got: " + bitArray.m15137a());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    public static void m15008a(Version version, BitArray bitArray) throws WriterException {
        bitArray.m15135a(version.m15063e(), 6);
        bitArray.m15135a(m15014a(version.m15063e(), 7973), 12);
        if (bitArray.m15137a() != 18) {
            throw new WriterException("should not happen but we got: " + bitArray.m15137a());
        }
    }

    /* renamed from: a */
    public static void m15013a(int i, int i2, ByteMatrix byteMatrix) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m15005b(byteMatrix.m15048a(i4, i2))) {
                byteMatrix.m15046a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
