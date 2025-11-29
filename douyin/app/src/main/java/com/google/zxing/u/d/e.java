package com.google.zxing.u.d;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.zxing.WriterException;
import com.google.zxing.common.a;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.h;

/* compiled from: MatrixUtil.java */
/* loaded from: classes2.dex */
final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final int[][] f7731a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b  reason: collision with root package name */
    private static final int[][] f7732b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c  reason: collision with root package name */
    private static final int[][] f7733c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, TsExtractor.z, -1}, new int[]{6, 30, 56, 82, 108, TsExtractor.F, -1}, new int[]{6, 34, 60, 86, 112, TsExtractor.y, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, TsExtractor.y, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d  reason: collision with root package name */
    private static final int[][] f7734d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    private static final int e = 7973;
    private static final int f = 1335;
    private static final int g = 21522;

    private e() {
    }

    static void a(b bVar) {
        bVar.a((byte) -1);
    }

    private static void b(b bVar) throws WriterException {
        if (bVar.a(8, bVar.b() - 8) != 0) {
            bVar.a(8, bVar.b() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    private static boolean b(int i) {
        return i == -1;
    }

    static void c(h hVar, b bVar) throws WriterException {
        if (hVar.e() >= 7) {
            a aVar = new a();
            a(hVar, aVar);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                for (int i3 = 0; i3 < 3; i3++) {
                    boolean b2 = aVar.b(i2);
                    i2--;
                    bVar.a(i, (bVar.b() - 11) + i3, b2);
                    bVar.a((bVar.b() - 11) + i3, i, b2);
                }
                i++;
                i2 = i2;
            }
        }
    }

    private static void d(b bVar) {
        int i = 8;
        while (i < bVar.c() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (b(bVar.a(i, 6))) {
                bVar.a(i, 6, i3);
            }
            if (b(bVar.a(6, i))) {
                bVar.a(6, i, i3);
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(a aVar, ErrorCorrectionLevel errorCorrectionLevel, h hVar, int i, b bVar) throws WriterException {
        a(bVar);
        a(hVar, bVar);
        a(errorCorrectionLevel, i, bVar);
        c(hVar, bVar);
        a(aVar, i, bVar);
    }

    private static void b(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f7732b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    private static void b(h hVar, b bVar) {
        if (hVar.e() >= 2) {
            int[] iArr = f7733c[hVar.e() - 1];
            for (int i : iArr) {
                if (i >= 0) {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && b(bVar.a(i2, i))) {
                            b(i2 - 2, i - 2, bVar);
                        }
                    }
                }
            }
        }
    }

    static void a(h hVar, b bVar) throws WriterException {
        c(bVar);
        b(bVar);
        b(hVar, bVar);
        d(bVar);
    }

    private static void c(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f7731a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    private static void d(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (b(bVar.a(i, i4))) {
                bVar.a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    private static void c(b bVar) throws WriterException {
        int length = f7731a[0].length;
        c(0, 0, bVar);
        c(bVar.c() - length, 0, bVar);
        c(0, bVar.c() - length, bVar);
        a(0, 7, bVar);
        a(bVar.c() - 8, 7, bVar);
        a(0, bVar.c() - 8, bVar);
        d(7, 0, bVar);
        d((bVar.b() - 7) - 1, 0, bVar);
        d(7, bVar.b() - 7, bVar);
    }

    static void a(ErrorCorrectionLevel errorCorrectionLevel, int i, b bVar) throws WriterException {
        a aVar = new a();
        a(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.e(); i2++) {
            boolean b2 = aVar.b((aVar.e() - 1) - i2);
            int[] iArr = f7734d[i2];
            bVar.a(iArr[0], iArr[1], b2);
            if (i2 < 8) {
                bVar.a((bVar.c() - i2) - 1, 8, b2);
            } else {
                bVar.a(8, (bVar.b() - 7) + (i2 - 8), b2);
            }
        }
    }

    static void a(a aVar, int i, b bVar) throws WriterException {
        boolean z;
        int c2 = bVar.c() - 1;
        int b2 = bVar.b() - 1;
        int i2 = 0;
        int i3 = -1;
        while (c2 > 0) {
            if (c2 == 6) {
                c2--;
            }
            while (b2 >= 0 && b2 < bVar.b()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = c2 - i5;
                    if (b(bVar.a(i6, b2))) {
                        if (i4 < aVar.e()) {
                            z = aVar.b(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && d.a(i, i6, b2)) {
                            z = !z;
                        }
                        bVar.a(i6, b2, z);
                    }
                }
                b2 += i3;
                i2 = i4;
            }
            i3 = -i3;
            b2 += i3;
            c2 -= 2;
        }
        if (i2 != aVar.e()) {
            throw new WriterException("Not all bits consumed: " + i2 + '/' + aVar.e());
        }
    }

    static int a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    static int a(int i, int i2) {
        if (i2 != 0) {
            int a2 = a(i2);
            int i3 = i << (a2 - 1);
            while (a(i3) >= a2) {
                i3 ^= i2 << (a(i3) - a2);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    static void a(ErrorCorrectionLevel errorCorrectionLevel, int i, a aVar) throws WriterException {
        if (f.b(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.a(bits, 5);
            aVar.a(a(bits, (int) f), 10);
            a aVar2 = new a();
            aVar2.a(g, 15);
            aVar.b(aVar2);
            if (aVar.e() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.e());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    static void a(h hVar, a aVar) throws WriterException {
        aVar.a(hVar.e(), 6);
        aVar.a(a(hVar.e(), (int) e), 12);
        if (aVar.e() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.e());
        }
    }

    private static void a(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (b(bVar.a(i4, i2))) {
                bVar.a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
