package com.google.zxing.qrcode.p227a;

import com.fasterxml.jackson.core.C4781d;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7057a;
import com.google.zxing.qrcode.decoder.C7222g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.qrcode.a.e */
/* loaded from: classes4.dex */
public final class C7204e {

    /* renamed from: a */
    private static final int[][] f23782a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f23783b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f23784c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, Opcodes.LONG_TO_INT, Opcodes.DIV_LONG}, new int[]{6, 32, 58, 84, 110, Opcodes.FLOAT_TO_LONG, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    private static final int[][] f23785d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: e */
    private static final int f23786e = 7973;

    /* renamed from: f */
    private static final int f23787f = 1335;

    /* renamed from: g */
    private static final int f23788g = 21522;

    /* renamed from: b */
    private static boolean m46092b(int i) {
        return i == -1;
    }

    private C7204e() {
    }

    /* renamed from: a */
    static void m46097a(C7200b bVar) {
        bVar.m46141a((byte) -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m46098a(C7057a aVar, ErrorCorrectionLevel errorCorrectionLevel, C7222g gVar, int i, C7200b bVar) throws WriterException {
        m46097a(bVar);
        m46093a(gVar, bVar);
        m46095a(errorCorrectionLevel, i, bVar);
        m46089b(gVar, bVar);
        m46099a(aVar, i, bVar);
    }

    /* renamed from: a */
    static void m46093a(C7222g gVar, C7200b bVar) throws WriterException {
        m46084d(bVar);
        m46087c(bVar);
        m46086c(gVar, bVar);
        m46090b(bVar);
    }

    /* renamed from: a */
    static void m46095a(ErrorCorrectionLevel errorCorrectionLevel, int i, C7200b bVar) throws WriterException {
        C7057a aVar = new C7057a();
        m46096a(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.m46826a(); i2++) {
            boolean a = aVar.m46825a((aVar.m46826a() - 1) - i2);
            int[] iArr = f23785d[i2];
            bVar.m46137a(iArr[0], iArr[1], a);
            if (i2 < 8) {
                bVar.m46137a((bVar.m46136b() - i2) - 1, 8, a);
            } else {
                bVar.m46137a(8, (bVar.m46142a() - 7) + (i2 - 8), a);
            }
        }
    }

    /* renamed from: b */
    static void m46089b(C7222g gVar, C7200b bVar) throws WriterException {
        if (gVar.m46038a() >= 7) {
            C7057a aVar = new C7057a();
            m46094a(gVar, aVar);
            int i = 0;
            int i2 = 17;
            while (i < 6) {
                int i3 = i2;
                for (int i4 = 0; i4 < 3; i4++) {
                    boolean a = aVar.m46825a(i3);
                    i3--;
                    bVar.m46137a(i, (bVar.m46142a() - 11) + i4, a);
                    bVar.m46137a((bVar.m46142a() - 11) + i4, i, a);
                }
                i++;
                i2 = i3;
            }
        }
    }

    /* renamed from: a */
    static void m46099a(C7057a aVar, int i, C7200b bVar) throws WriterException {
        boolean z;
        int b = bVar.m46136b() - 1;
        int a = bVar.m46142a() - 1;
        int i2 = 0;
        int i3 = -1;
        while (b > 0) {
            if (b == 6) {
                b--;
            }
            while (a >= 0 && a < bVar.m46142a()) {
                int i4 = i2;
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = b - i5;
                    if (m46092b(bVar.m46140a(i6, a))) {
                        if (i4 < aVar.m46826a()) {
                            z = aVar.m46825a(i4);
                            i4++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && C7203d.m46110a(i, i6, a)) {
                            z = !z;
                        }
                        bVar.m46137a(i6, a, z);
                    }
                }
                a += i3;
                i2 = i4;
            }
            i3 = -i3;
            a += i3;
            b -= 2;
        }
        if (i2 != aVar.m46826a()) {
            throw new WriterException("Not all bits consumed: " + i2 + C4781d.f14060a + aVar.m46826a());
        }
    }

    /* renamed from: a */
    static int m46102a(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: a */
    static int m46101a(int i, int i2) {
        if (i2 != 0) {
            int a = m46102a(i2);
            int i3 = i << (a - 1);
            while (m46102a(i3) >= a) {
                i3 ^= i2 << (m46102a(i3) - a);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    static void m46096a(ErrorCorrectionLevel errorCorrectionLevel, int i, C7057a aVar) throws WriterException {
        if (C7205f.m46076b(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.m46813c(bits, 5);
            aVar.m46813c(m46101a(bits, (int) f23787f), 10);
            C7057a aVar2 = new C7057a();
            aVar2.m46813c(f23788g, 15);
            aVar.m46816b(aVar2);
            if (aVar.m46826a() != 15) {
                throw new WriterException("should not happen but we got: " + aVar.m46826a());
            }
            return;
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    static void m46094a(C7222g gVar, C7057a aVar) throws WriterException {
        aVar.m46813c(gVar.m46038a(), 6);
        aVar.m46813c(m46101a(gVar.m46038a(), (int) f23786e), 12);
        if (aVar.m46826a() != 18) {
            throw new WriterException("should not happen but we got: " + aVar.m46826a());
        }
    }

    /* renamed from: b */
    private static void m46090b(C7200b bVar) {
        int i = 8;
        while (i < bVar.m46136b() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (m46092b(bVar.m46140a(i, 6))) {
                bVar.m46138a(i, 6, i3);
            }
            if (m46092b(bVar.m46140a(6, i))) {
                bVar.m46138a(6, i, i3);
            }
            i = i2;
        }
    }

    /* renamed from: c */
    private static void m46087c(C7200b bVar) throws WriterException {
        if (bVar.m46140a(8, bVar.m46142a() - 8) != 0) {
            bVar.m46138a(8, bVar.m46142a() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: a */
    private static void m46100a(int i, int i2, C7200b bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (m46092b(bVar.m46140a(i4, i2))) {
                bVar.m46138a(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: b */
    private static void m46091b(int i, int i2, C7200b bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (m46092b(bVar.m46140a(i, i4))) {
                bVar.m46138a(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    private static void m46088c(int i, int i2, C7200b bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = f23783b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.m46138a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m46085d(int i, int i2, C7200b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = f23782a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.m46138a(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* renamed from: d */
    private static void m46084d(C7200b bVar) throws WriterException {
        int length = f23782a[0].length;
        m46085d(0, 0, bVar);
        m46085d(bVar.m46136b() - length, 0, bVar);
        m46085d(0, bVar.m46136b() - length, bVar);
        m46100a(0, 7, bVar);
        m46100a(bVar.m46136b() - 8, 7, bVar);
        m46100a(0, bVar.m46136b() - 8, bVar);
        m46091b(7, 0, bVar);
        m46091b((bVar.m46142a() - 7) - 1, 0, bVar);
        m46091b(7, bVar.m46142a() - 7, bVar);
    }

    /* renamed from: c */
    private static void m46086c(C7222g gVar, C7200b bVar) {
        if (gVar.m46038a() >= 2) {
            int[] iArr = f23784c[gVar.m46038a() - 1];
            for (int i : iArr) {
                if (i >= 0) {
                    for (int i2 : iArr) {
                        if (i2 >= 0 && m46092b(bVar.m46140a(i2, i))) {
                            m46088c(i2 - 2, i - 2, bVar);
                        }
                    }
                }
            }
        }
    }
}
