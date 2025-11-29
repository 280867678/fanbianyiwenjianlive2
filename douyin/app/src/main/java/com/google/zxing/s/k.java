package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;

/* compiled from: EAN8Reader.java */
/* loaded from: classes2.dex */
public final class k extends y {
    private final int[] k = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.s.y
    public int a(a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.k;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int e = aVar.e();
        int i = iArr[1];
        int i2 = 0;
        while (i2 < 4 && i < e) {
            sb.append((char) (y.a(aVar, iArr2, i, y.i) + 48));
            int i3 = i;
            for (int i4 : iArr2) {
                i3 += i4;
            }
            i2++;
            i = i3;
        }
        int i5 = y.a(aVar, i, true, y.g)[1];
        int i6 = 0;
        while (i6 < 4 && i5 < e) {
            sb.append((char) (y.a(aVar, iArr2, i5, y.i) + 48));
            int i7 = i5;
            for (int i8 : iArr2) {
                i7 += i8;
            }
            i6++;
            i5 = i7;
        }
        return i5;
    }

    @Override // com.google.zxing.s.y
    BarcodeFormat b() {
        return BarcodeFormat.EAN_8;
    }
}
