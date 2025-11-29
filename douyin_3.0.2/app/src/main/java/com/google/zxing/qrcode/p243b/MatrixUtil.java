package com.google.zxing.qrcode.p243b;

import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitArray;
import com.google.zxing.qrcode.decoder.C4312h;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* renamed from: com.google.zxing.qrcode.b.e */
/* loaded from: classes.dex */
final class MatrixUtil {

    /* renamed from: a */
    private static final int[][] f24458a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f24459b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f24460c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, TsExtractor.f14780n, -1}, new int[]{6, 30, 56, 82, 108, TsExtractor.f14786t, -1}, new int[]{6, 34, 60, 86, 112, TsExtractor.f14779m, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, TsExtractor.f14779m, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f24461d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: e */
    private static final int f24462e = 7973;

    /* renamed from: f */
    private static final int f24463f = 1335;

    /* renamed from: g */
    private static final int f24464g = 21522;

    /* renamed from: b */
    private static boolean m12351b(int i) {
        return i == -1;
    }

    private MatrixUtil() {
    }

    /* renamed from: a */
    static void m12356a(ByteMatrix bVar) {
        bVar.m12400a((byte) -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m12357a(BitArray aVar, ErrorCorrectionLevel errorCorrectionLevel, C4312h hVar, int i, ByteMatrix bVar) throws WriterException {
        m12356a(bVar);
        m12352a(hVar, bVar);
        m12354a(errorCorrectionLevel, i, bVar);
        m12348b(hVar, bVar);
        m12358a(aVar, i, bVar);
    }

    /* renamed from: a */
    static void m12352a(C4312h hVar, ByteMatrix bVar) throws WriterException {
        m12343d(bVar);
        m12346c(bVar);
        m12345c(hVar, bVar);
        m12349b(bVar);
    }

    /* renamed from: a */
    static void m12354a(ErrorCorrectionLevel errorCorrectionLevel, int i, ByteMatrix bVar) throws WriterException {
        BitArray aVar = new BitArray();
        m12355a(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.m13137a(); i2++) {
            boolean a = aVar.m13136a((aVar.m13137a() - 1) - i2);
            int[] iArr = f24461d[i2];
            bVar.m12396a(iArr[0], iArr[1], a);
            if (i2 < 8) {
                bVar.m12396a((bVar.m12395b() - i2) - 1, 8, a);
            } else {
                bVar.m12396a(8, (bVar.m12401a() - 7) + (i2 - 8), a);
            }
        }
    }

    /* renamed from: b */
    static void m12348b(C4312h hVar, ByteMatrix bVar) throws WriterException {
        if (hVar.m12298a() >= 7) {
            BitArray aVar = new BitArray();
            m12353a(hVar, aVar);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                for (int i3 = 0; i3 < 3; i3++) {
                    boolean a = aVar.m13136a(i2);
                    i2--;
                    bVar.m12396a(i, (bVar.m12401a() - 11) + i3, a);
                    bVar.m12396a((bVar.m12401a() - 11) + i3, i, a);
                }
                i++;
                i2 = i2;
            }
        }
    }

    /* renamed from: a */
    static void m12358a(BitArray aVar, int i, ByteMatrix bVar) throws WriterException {
        boolean z;
        int b = bVar.m12395b() - 1;
        int a = bVar.m12401a() - 1;
        int i2 = 0;
        int i3 = -1;
        while (b > 0) {
            if (b == 6) {
                b--;
            }
            while (a >= 0 && a < bVar.m12401a()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = b - i5;
                    if (m12351b(bVar.m12399a(i6, a))) {
                        if (i4 < aVar.m13137a()) {
                            z = aVar.m13136a(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && MaskUtil.m12369a(i, i6, a)) {
                            z = !z;
                        }
                        bVar.m12396a(i6, a, z);
                    }
                }
                a += i3;
                i2 = i4;
            }
            i3 = -i3;
            a += i3;
            b -= 2;
        }
        if (i2 != aVar.m13137a()) {
            throw new WriterException("Not all bits consumed: " + i2 + '/' + aVar.m13137a());
        }
    }

    /* renamed from: a */
    static int m12361a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: a */
    static int m12360a(int i, int i2) {
        if (i2 != 0) {
            int a = m12361a(i2);
            int i3 = i << (a - 1);
            while (m12361a(i3) >= a) {
                i3 ^= i2 << (m12361a(i3) - a);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    static void m12355a(ErrorCorrectionLevel errorCorrectionLevel, int i, BitArray aVar) throws WriterException {
        if (QRCode.m12335b(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.m13124c(bits, 5);
            aVar.m13124c(m12360a(bits, (int) f24463f), 10);
            BitArray aVar2 = new BitArray();
            aVar2.m13124c(f24464g, 15);
            aVar.m13127b(aVar2);
            if (aVar.m13137a() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.m13137a());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    static void m12353a(C4312h hVar, BitArray aVar) throws WriterException {
        aVar.m13124c(hVar.m12298a(), 6);
        aVar.m13124c(m12360a(hVar.m12298a(), (int) f24462e), 12);
        if (aVar.m13137a() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.m13137a());
        }
    }

    /* renamed from: b */
    private static void m12349b(ByteMatrix bVar) {
        int i = 8;
        while (i < bVar.m12395b() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m12351b(bVar.m12399a(i, 6))) {
                bVar.m12397a(i, 6, i3);
            }
            if (m12351b(bVar.m12399a(6, i))) {
                bVar.m12397a(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: c */
    private static void m12346c(ByteMatrix bVar) throws WriterException {
        if (bVar.m12399a(8, bVar.m12401a() - 8) != 0) {
            bVar.m12397a(8, bVar.m12401a() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: a */
    private static void m12359a(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m12351b(bVar.m12399a(i4, i2))) {
                bVar.m12397a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: b */
    private static void m12350b(int i, int i2, ByteMatrix bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m12351b(bVar.m12399a(i, i4))) {
                bVar.m12397a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    private static void m12347c(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f24459b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.m12397a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m12344d(int i, int i2, ByteMatrix bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f24458a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.m12397a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m12343d(ByteMatrix bVar) throws WriterException {
        int length = f24458a[0].length;
        m12344d(0, 0, bVar);
        m12344d(bVar.m12395b() - length, 0, bVar);
        m12344d(0, bVar.m12395b() - length, bVar);
        m12359a(0, 7, bVar);
        m12359a(bVar.m12395b() - 8, 7, bVar);
        m12359a(0, bVar.m12395b() - 8, bVar);
        m12350b(7, 0, bVar);
        m12350b((bVar.m12401a() - 7) - 1, 0, bVar);
        m12350b(7, bVar.m12401a() - 7, bVar);
    }

    /* renamed from: c */
    private static void m12345c(C4312h hVar, ByteMatrix bVar) {
        if (hVar.m12298a() >= 2) {
            int[] iArr = f24460c[hVar.m12298a() - 1];
            for (int i : iArr) {
                if (i >= 0) {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && m12351b(bVar.m12399a(i2, i))) {
                            m12347c(i2 - 2, i - 2, bVar);
                        }
                    }
                }
            }
        }
    }
}
