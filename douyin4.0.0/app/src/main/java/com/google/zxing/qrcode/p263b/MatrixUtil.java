package com.google.zxing.qrcode.p263b;

import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.qrcode.decoder.C4675h;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* renamed from: com.google.zxing.qrcode.b.e */
/* loaded from: classes2.dex */
final class MatrixUtil {

    /* renamed from: a */
    private static final int[][] f26484a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f26485b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f26486c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, TsExtractor.f16806n, -1}, new int[]{6, 30, 56, 82, 108, TsExtractor.f16812t, -1}, new int[]{6, 34, 60, 86, 112, TsExtractor.f16805m, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, TsExtractor.f16805m, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f26487d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: e */
    private static final int f26488e = 7973;

    /* renamed from: f */
    private static final int f26489f = 1335;

    /* renamed from: g */
    private static final int f26490g = 21522;

    /* renamed from: b */
    private static boolean m14936b(int i) {
        return i == -1;
    }

    private MatrixUtil() {
    }

    /* renamed from: a */
    static void m14941a(ByteMatrix bVar) {
        bVar.m14985a((byte) -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14942a(BitArray aVar, ErrorCorrectionLevel errorCorrectionLevel, C4675h hVar, int i, ByteMatrix bVar) throws WriterException {
        m14941a(bVar);
        m14937a(hVar, bVar);
        m14939a(errorCorrectionLevel, i, bVar);
        m14933b(hVar, bVar);
        m14943a(aVar, i, bVar);
    }

    /* renamed from: a */
    static void m14937a(C4675h hVar, ByteMatrix bVar) throws WriterException {
        m14928d(bVar);
        m14931c(bVar);
        m14930c(hVar, bVar);
        m14934b(bVar);
    }

    /* renamed from: a */
    static void m14939a(ErrorCorrectionLevel errorCorrectionLevel, int i, ByteMatrix bVar) throws WriterException {
        BitArray aVar = new BitArray();
        m14940a(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.m15722a(); i2++) {
            boolean a = aVar.m15721a((aVar.m15722a() - 1) - i2);
            int[] iArr = f26487d[i2];
            bVar.m14981a(iArr[0], iArr[1], a);
            if (i2 < 8) {
                bVar.m14981a((bVar.m14980b() - i2) - 1, 8, a);
            } else {
                bVar.m14981a(8, (bVar.m14986a() - 7) + (i2 - 8), a);
            }
        }
    }

    /* renamed from: b */
    static void m14933b(C4675h hVar, ByteMatrix bVar) throws WriterException {
        if (hVar.m14883a() >= 7) {
            BitArray aVar = new BitArray();
            m14938a(hVar, aVar);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                for (int i3 = 0; i3 < 3; i3++) {
                    boolean a = aVar.m15721a(i2);
                    i2--;
                    bVar.m14981a(i, (bVar.m14986a() - 11) + i3, a);
                    bVar.m14981a((bVar.m14986a() - 11) + i3, i, a);
                }
                i++;
                i2 = i2;
            }
        }
    }

    /* renamed from: a */
    static void m14943a(BitArray aVar, int i, ByteMatrix bVar) throws WriterException {
        boolean z;
        int b = bVar.m14980b() - 1;
        int a = bVar.m14986a() - 1;
        int i2 = 0;
        int i3 = -1;
        while (b > 0) {
            if (b == 6) {
                b--;
            }
            while (a >= 0 && a < bVar.m14986a()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = b - i5;
                    if (m14936b(bVar.m14984a(i6, a))) {
                        if (i4 < aVar.m15722a()) {
                            z = aVar.m15721a(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && MaskUtil.m14954a(i, i6, a)) {
                            z = !z;
                        }
                        bVar.m14981a(i6, a, z);
                    }
                }
                a += i3;
                i2 = i4;
            }
            i3 = -i3;
            a += i3;
            b -= 2;
        }
        if (i2 != aVar.m15722a()) {
            throw new WriterException("Not all bits consumed: " + i2 + '/' + aVar.m15722a());
        }
    }

    /* renamed from: a */
    static int m14946a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: a */
    static int m14945a(int i, int i2) {
        if (i2 != 0) {
            int a = m14946a(i2);
            int i3 = i << (a - 1);
            while (m14946a(i3) >= a) {
                i3 ^= i2 << (m14946a(i3) - a);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    static void m14940a(ErrorCorrectionLevel errorCorrectionLevel, int i, BitArray aVar) throws WriterException {
        if (QRCode.m14920b(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.m15709c(bits, 5);
            aVar.m15709c(m14945a(bits, (int) f26489f), 10);
            BitArray aVar2 = new BitArray();
            aVar2.m15709c(f26490g, 15);
            aVar.m15712b(aVar2);
            if (aVar.m15722a() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.m15722a());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    static void m14938a(C4675h hVar, BitArray aVar) throws WriterException {
        aVar.m15709c(hVar.m14883a(), 6);
        aVar.m15709c(m14945a(hVar.m14883a(), (int) f26488e), 12);
        if (aVar.m15722a() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.m15722a());
        }
    }

    /* renamed from: b */
    private static void m14934b(ByteMatrix bVar) {
        int i = 8;
        while (i < bVar.m14980b() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m14936b(bVar.m14984a(i, 6))) {
                bVar.m14982a(i, 6, i3);
            }
            if (m14936b(bVar.m14984a(6, i))) {
                bVar.m14982a(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: c */
    private static void m14931c(ByteMatrix bVar) throws WriterException {
        if (bVar.m14984a(8, bVar.m14986a() - 8) != 0) {
            bVar.m14982a(8, bVar.m14986a() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: a */
    private static void m14944a(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m14936b(bVar.m14984a(i4, i2))) {
                bVar.m14982a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: b */
    private static void m14935b(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m14936b(bVar.m14984a(i, i4))) {
                bVar.m14982a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    private static void m14932c(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f26485b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.m14982a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m14929d(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f26484a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.m14982a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m14928d(ByteMatrix bVar) throws WriterException {
        int length = f26484a[0].length;
        m14929d(0, 0, bVar);
        m14929d(bVar.m14980b() - length, 0, bVar);
        m14929d(0, bVar.m14980b() - length, bVar);
        m14944a(0, 7, bVar);
        m14944a(bVar.m14980b() - 8, 7, bVar);
        m14944a(0, bVar.m14980b() - 8, bVar);
        m14935b(7, 0, bVar);
        m14935b((bVar.m14986a() - 7) - 1, 0, bVar);
        m14935b(7, bVar.m14986a() - 7, bVar);
    }

    /* renamed from: c */
    private static void m14930c(C4675h hVar, ByteMatrix bVar) {
        if (hVar.m14883a() >= 2) {
            int[] iArr = f26486c[hVar.m14883a() - 1];
            for (int i : iArr) {
                if (i >= 0) {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && m14936b(bVar.m14984a(i2, i))) {
                            m14932c(i2 - 2, i - 2, bVar);
                        }
                    }
                }
            }
        }
    }
}
