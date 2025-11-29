package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.i */
/* loaded from: classes2.dex */
public final class EAN13Reader extends UPCEANReader {

    /* renamed from: a */
    static final int[] f26122a = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: g */
    private final int[] f26123g = new int[4];

    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: a */
    protected int mo15422a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f26123g;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m15722a();
        int i = iArr[1];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 6 && i < a) {
            int a2 = m15423a(aVar, iArr2, i, f26161f);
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
        m15458a(sb, i3);
        int i6 = m15425a(aVar, i, true, f26158c)[1];
        int i7 = 0;
        while (i7 < 6 && i6 < a) {
            sb.append((char) (m15423a(aVar, iArr2, i6, f26160e) + 48));
            int i8 = i6;
            for (int i9 : iArr2) {
                i8 += i9;
            }
            i7++;
            i6 = i8;
        }
        return i6;
    }

    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: b */
    BarcodeFormat mo15419b() {
        return BarcodeFormat.EAN_13;
    }

    /* renamed from: a */
    private static void m15458a(StringBuilder sb, int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f26122a[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
