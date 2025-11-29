package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* renamed from: com.google.zxing.oned.j */
/* loaded from: classes4.dex */
public final class C7127j extends AbstractC7169x {

    /* renamed from: a */
    private final int[] f23473a = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: a */
    public int mo46359a(C7057a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f23473a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m46826a();
        int i = iArr[1];
        int i2 = 0;
        while (i2 < 4 && i < a) {
            sb.append((char) (m46364a(aVar, iArr2, i, f23599e) + 48));
            int i3 = i;
            for (int i4 : iArr2) {
                i3 += i4;
            }
            i2++;
            i = i3;
        }
        int i5 = m46366a(aVar, i, true, f23597c)[1];
        int i6 = 0;
        while (i6 < 4 && i5 < a) {
            sb.append((char) (m46364a(aVar, iArr2, i5, f23599e) + 48));
            int i7 = i5;
            for (int i8 : iArr2) {
                i7 += i8;
            }
            i6++;
            i5 = i7;
        }
        return i5;
    }

    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: b */
    BarcodeFormat mo46356b() {
        return BarcodeFormat.EAN_8;
    }
}
