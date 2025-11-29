package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* compiled from: EAN13Reader.java */
/* loaded from: classes2.dex */
public final class i extends y {
    static final int[] l = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    private final int[] k = new int[4];

    @Override // com.google.zxing.s.y
    protected int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int e = aVar.e();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 6 && i < e) {
            int a2 = y.a(aVar, iArr2, i, y.j);
            sb.append((char) ((a2 % 10) + 48));
            int i4 = i;
            for (int i5 : iArr2) {
                i4 += i5;
            }
            if (a2 >= 10) {
                i3 = (1 << (5 - i2)) | i3;
            }
            i2++;
            i = i4;
        }
        a(sb, i3);
        int i6 = y.a(aVar, i, true, y.g)[1];
        int i7 = 0;
        while (i7 < 6 && i6 < e) {
            sb.append((char) (y.a(aVar, iArr2, i6, y.i) + 48));
            int i8 = i6;
            for (int i9 : iArr2) {
                i8 += i9;
            }
            i7++;
            i6 = i8;
        }
        return i6;
    }

    @Override // com.google.zxing.s.y
    BarcodeFormat b() {
        return BarcodeFormat.EAN_13;
    }

    private static void a(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == l[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
