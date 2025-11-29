package com.google.zxing.datamatrix;

import com.google.zxing.AbstractC7116n;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7020c;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.C7061b;
import com.google.zxing.datamatrix.encoder.C7091e;
import com.google.zxing.datamatrix.encoder.C7095i;
import com.google.zxing.datamatrix.encoder.C7096j;
import com.google.zxing.datamatrix.encoder.C7097k;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.qrcode.p227a.C7200b;
import java.util.Map;

/* renamed from: com.google.zxing.datamatrix.b */
/* loaded from: classes4.dex */
public final class C7078b implements AbstractC7116n {
    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46071a(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return mo46070a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        C7020c cVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        } else {
            SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
            C7020c cVar2 = null;
            if (map != null) {
                SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                if (symbolShapeHint2 != null) {
                    symbolShapeHint = symbolShapeHint2;
                }
                cVar = (C7020c) map.get(EncodeHintType.MIN_SIZE);
                if (cVar == null) {
                    cVar = null;
                }
                C7020c cVar3 = (C7020c) map.get(EncodeHintType.MAX_SIZE);
                if (cVar3 != null) {
                    cVar2 = cVar3;
                }
            } else {
                cVar = null;
            }
            String a = C7096j.m46602a(str, symbolShapeHint, cVar, cVar2);
            C7097k a2 = C7097k.m46588a(a.length(), symbolShapeHint, cVar, cVar2, true);
            C7091e eVar = new C7091e(C7095i.m46608a(a, a2), a2.m46584b(), a2.m46582c());
            eVar.m46635d();
            return m46691a(eVar, a2, i, i2);
        }
    }

    /* renamed from: a */
    private static C7061b m46691a(C7091e eVar, C7097k kVar, int i, int i2) {
        int b = kVar.m46584b();
        int c = kVar.m46582c();
        C7200b bVar = new C7200b(kVar.m46580d(), kVar.m46579e());
        int i3 = 0;
        for (int i4 = 0; i4 < c; i4++) {
            if (i4 % kVar.f23361c == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.m46580d(); i6++) {
                    bVar.m46137a(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < b; i8++) {
                if (i8 % kVar.f23360b == 0) {
                    bVar.m46137a(i7, i3, true);
                    i7++;
                }
                bVar.m46137a(i7, i3, eVar.m46644a(i8, i4));
                i7++;
                if (i8 % kVar.f23360b == kVar.f23360b - 1) {
                    bVar.m46137a(i7, i3, i4 % 2 == 0);
                    i7++;
                }
            }
            i3++;
            if (i4 % kVar.f23361c == kVar.f23361c - 1) {
                int i9 = 0;
                for (int i10 = 0; i10 < kVar.m46580d(); i10++) {
                    bVar.m46137a(i9, i3, true);
                    i9++;
                }
                i3++;
            }
        }
        return m46690a(bVar, i, i2);
    }

    /* renamed from: a */
    private static C7061b m46690a(C7200b bVar, int i, int i2) {
        C7061b bVar2;
        int b = bVar.m46136b();
        int a = bVar.m46142a();
        int max = Math.max(i, b);
        int max2 = Math.max(i2, a);
        int min = Math.min(max / b, max2 / a);
        int i3 = (max - (b * min)) / 2;
        int i4 = (max2 - (a * min)) / 2;
        if (i2 < a || i < b) {
            bVar2 = new C7061b(b, a);
            i3 = 0;
            i4 = 0;
        } else {
            bVar2 = new C7061b(i, i2);
        }
        bVar2.m46794a();
        int i5 = 0;
        while (i5 < a) {
            int i6 = i3;
            int i7 = 0;
            while (i7 < b) {
                if (bVar.m46140a(i7, i5) == 1) {
                    bVar2.m46792a(i6, i4, min, min);
                }
                i7++;
                i6 += min;
            }
            i5++;
            i4 += min;
        }
        return bVar2;
    }
}
