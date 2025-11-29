package defpackage;

import android.support.v8.renderscript.ScriptIntrinsicBLAS;
import com.google.zxing.WriterException;
import com.google.zxing.common.a;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* compiled from: MatrixUtil.java */
/* renamed from: ng  reason: default package */
/* loaded from: classes.dex */
final class ng {
    private static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] b = {new int[]{0, 0, 0, 0, 0, 0, 0, 0}};
    private static final int[][] c = {new int[]{0}, new int[]{0}, new int[]{0}, new int[]{0}, new int[]{0}, new int[]{0}, new int[]{0}};
    private static final int[][] d = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    private static final int[][] e = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, ScriptIntrinsicBLAS.RIGHT, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, ScriptIntrinsicBLAS.UNIT, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, ScriptIntrinsicBLAS.RIGHT, 170}};
    private static final int[][] f = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static int a(int i) {
        int i2 = 0;
        while (i != 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    static void a(kg kgVar) {
        kgVar.a((byte) -1);
    }

    private static void b(kg kgVar) throws WriterException {
        if (kgVar.a(8, kgVar.b() - 8) != 0) {
            kgVar.a(8, kgVar.b() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    private static boolean b(int i) {
        return i == -1;
    }

    static void c(int i, kg kgVar) throws WriterException {
        if (i >= 7) {
            a aVar = new a();
            a(i, aVar);
            int i2 = 0;
            int i3 = 17;
            while (i2 < 6) {
                int i4 = i3;
                for (int i5 = 0; i5 < 3; i5++) {
                    boolean a2 = aVar.a(i4);
                    i4--;
                    kgVar.a(i2, (kgVar.b() - 11) + i5, a2);
                    kgVar.a((kgVar.b() - 11) + i5, i2, a2);
                }
                i2++;
                i3 = i4;
            }
        }
    }

    private static boolean c(int i) {
        return i == -1 || i == 0 || i == 1;
    }

    private static void d(kg kgVar) throws WriterException {
        int i = 8;
        while (i < kgVar.c() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (c(kgVar.a(i, 6))) {
                if (b(kgVar.a(i, 6))) {
                    kgVar.a(i, 6, i3);
                }
                if (c(kgVar.a(6, i))) {
                    if (b(kgVar.a(6, i))) {
                        kgVar.a(6, i, i3);
                    }
                    i = i2;
                } else {
                    throw new WriterException();
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(a aVar, ErrorCorrectionLevel errorCorrectionLevel, int i, int i2, kg kgVar) throws WriterException {
        a(kgVar);
        a(i, kgVar);
        a(errorCorrectionLevel, i2, kgVar);
        c(i, kgVar);
        a(aVar, i2, kgVar);
    }

    private static void b(int i, int i2, kg kgVar) throws WriterException {
        int[][] iArr = d;
        if (iArr[0].length == 5 && iArr.length == 5) {
            for (int i3 = 0; i3 < 5; i3++) {
                for (int i4 = 0; i4 < 5; i4++) {
                    int i5 = i + i4;
                    int i6 = i2 + i3;
                    if (b(kgVar.a(i5, i6))) {
                        kgVar.a(i5, i6, d[i3][i4]);
                    } else {
                        throw new WriterException();
                    }
                }
            }
            return;
        }
        throw new WriterException("Bad position adjustment");
    }

    private static void c(int i, int i2, kg kgVar) throws WriterException {
        int[][] iArr = a;
        if (iArr[0].length == 7 && iArr.length == 7) {
            for (int i3 = 0; i3 < 7; i3++) {
                for (int i4 = 0; i4 < 7; i4++) {
                    int i5 = i + i4;
                    int i6 = i2 + i3;
                    if (b(kgVar.a(i5, i6))) {
                        kgVar.a(i5, i6, a[i3][i4]);
                    } else {
                        throw new WriterException();
                    }
                }
            }
            return;
        }
        throw new WriterException("Bad position detection pattern");
    }

    static void a(int i, kg kgVar) throws WriterException {
        c(kgVar);
        b(kgVar);
        b(i, kgVar);
        d(kgVar);
    }

    private static void b(int i, kg kgVar) throws WriterException {
        if (i >= 2) {
            int i2 = i - 1;
            int[][] iArr = e;
            int[] iArr2 = iArr[i2];
            int length = iArr[i2].length;
            for (int i3 = 0; i3 < length; i3++) {
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = iArr2[i3];
                    int i6 = iArr2[i4];
                    if (!(i6 == -1 || i5 == -1 || !b(kgVar.a(i6, i5)))) {
                        b(i6 - 2, i5 - 2, kgVar);
                    }
                }
            }
        }
    }

    static void a(ErrorCorrectionLevel errorCorrectionLevel, int i, kg kgVar) throws WriterException {
        a aVar = new a();
        a(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.a(); i2++) {
            boolean a2 = aVar.a((aVar.a() - 1) - i2);
            int[][] iArr = f;
            kgVar.a(iArr[i2][0], iArr[i2][1], a2);
            if (i2 < 8) {
                kgVar.a((kgVar.c() - i2) - 1, 8, a2);
            } else {
                kgVar.a(8, (kgVar.b() - 7) + (i2 - 8), a2);
            }
        }
    }

    private static void c(kg kgVar) throws WriterException {
        int length = a[0].length;
        c(0, 0, kgVar);
        c(kgVar.c() - length, 0, kgVar);
        c(0, kgVar.c() - length, kgVar);
        int length2 = b[0].length;
        int i = length2 - 1;
        a(0, i, kgVar);
        a(kgVar.c() - length2, i, kgVar);
        a(0, kgVar.c() - length2, kgVar);
        int length3 = c.length;
        d(length3, 0, kgVar);
        d((kgVar.b() - length3) - 1, 0, kgVar);
        d(length3, kgVar.b() - length3, kgVar);
    }

    private static void d(int i, int i2, kg kgVar) throws WriterException {
        int[][] iArr = c;
        if (iArr[0].length == 1 && iArr.length == 7) {
            for (int i3 = 0; i3 < 7; i3++) {
                int i4 = i2 + i3;
                if (b(kgVar.a(i, i4))) {
                    kgVar.a(i, i4, c[i3][0]);
                } else {
                    throw new WriterException();
                }
            }
            return;
        }
        throw new WriterException("Bad vertical separation pattern");
    }

    static void a(a aVar, int i, kg kgVar) throws WriterException {
        boolean z;
        int c2 = kgVar.c() - 1;
        int b2 = kgVar.b() - 1;
        int i2 = 0;
        int i3 = -1;
        while (c2 > 0) {
            if (c2 == 6) {
                c2--;
            }
            while (b2 >= 0 && b2 < kgVar.b()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = c2 - i5;
                    if (b(kgVar.a(i6, b2))) {
                        if (i4 < aVar.a()) {
                            z = aVar.a(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && mg.a(i, i6, b2)) {
                            z = !z;
                        }
                        kgVar.a(i6, b2, z);
                    }
                }
                b2 += i3;
                i2 = i4;
            }
            i3 = -i3;
            b2 += i3;
            c2 -= 2;
        }
        if (i2 != aVar.a()) {
            throw new WriterException("Not all bits consumed: " + i2 + '/' + aVar.a());
        }
    }

    static int a(int i, int i2) {
        int a2 = a(i2);
        int i3 = i << (a2 - 1);
        while (a(i3) >= a2) {
            i3 ^= i2 << (a(i3) - a2);
        }
        return i3;
    }

    static void a(ErrorCorrectionLevel errorCorrectionLevel, int i, a aVar) throws WriterException {
        if (og.h(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.a(bits, 5);
            aVar.a(a(bits, 1335), 10);
            a aVar2 = new a();
            aVar2.a(21522, 15);
            aVar.b(aVar2);
            if (aVar.a() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.a());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    static void a(int i, a aVar) throws WriterException {
        aVar.a(i, 6);
        aVar.a(a(i, 7973), 12);
        if (aVar.a() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.a());
        }
    }

    private static void a(int i, int i2, kg kgVar) throws WriterException {
        int[][] iArr = b;
        if (iArr[0].length == 8 && iArr.length == 1) {
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = i + i3;
                if (b(kgVar.a(i4, i2))) {
                    kgVar.a(i4, i2, b[0][i3]);
                } else {
                    throw new WriterException();
                }
            }
            return;
        }
        throw new WriterException("Bad horizontal separation pattern");
    }
}
