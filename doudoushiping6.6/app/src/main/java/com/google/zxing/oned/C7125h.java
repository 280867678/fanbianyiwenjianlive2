package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* renamed from: com.google.zxing.oned.h */
/* loaded from: classes4.dex */
public final class C7125h extends AbstractC7169x {

    /* renamed from: a */
    static final int[] f23470a = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: g */
    private final int[] f23471g = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: a */
    public int mo46359a(C7057a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f23471g;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m46826a();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 6 && i < a) {
            int a2 = m46364a(aVar, iArr2, i, f23600f);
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
        m46507a(sb, i3);
        int i6 = m46366a(aVar, i, true, f23597c)[1];
        int i7 = 0;
        while (i7 < 6 && i6 < a) {
            sb.append((char) (m46364a(aVar, iArr2, i6, f23599e) + 48));
            int i8 = i6;
            for (int i9 : iArr2) {
                i8 += i9;
            }
            i7++;
            i6 = i8;
        }
        return i6;
    }

    @Override // com.google.zxing.oned.AbstractC7169x
    /* renamed from: b */
    BarcodeFormat mo46356b() {
        return BarcodeFormat.EAN_13;
    }

    /* renamed from: a */
    private static void m46507a(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f23470a[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
