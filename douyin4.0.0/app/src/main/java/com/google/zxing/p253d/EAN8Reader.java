package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.k */
/* loaded from: classes2.dex */
public final class EAN8Reader extends UPCEANReader {

    /* renamed from: a */
    private final int[] f26125a = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: a */
    public int mo15422a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f26125a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int a = aVar.m15722a();
        int i = iArr[1];
        int i2 = 0;
        while (i2 < 4 && i < a) {
            sb.append((char) (m15423a(aVar, iArr2, i, f26160e) + 48));
            int i3 = i;
            for (int i4 : iArr2) {
                i3 += i4;
            }
            i2++;
            i = i3;
        }
        int i5 = m15425a(aVar, i, true, f26158c)[1];
        int i6 = 0;
        while (i6 < 4 && i5 < a) {
            sb.append((char) (m15423a(aVar, iArr2, i5, f26160e) + 48));
            int i7 = i5;
            for (int i8 : iArr2) {
                i7 += i8;
            }
            i6++;
            i5 = i7;
        }
        return i5;
    }

    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: b */
    BarcodeFormat mo15419b() {
        return BarcodeFormat.EAN_8;
    }
}
