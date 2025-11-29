package com.google.zxing.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.c;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.datamatrix.encoder.e;
import com.google.zxing.datamatrix.encoder.i;
import com.google.zxing.datamatrix.encoder.j;
import com.google.zxing.datamatrix.encoder.k;
import com.google.zxing.n;
import java.util.Map;

/* compiled from: DataMatrixWriter.java */
/* loaded from: classes2.dex */
public final class b implements n {
    @Override // com.google.zxing.n
    public com.google.zxing.common.b a(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.n
    public com.google.zxing.common.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        c cVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        } else {
            SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
            c cVar2 = null;
            if (map != null) {
                SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                if (symbolShapeHint2 != null) {
                    symbolShapeHint = symbolShapeHint2;
                }
                cVar = (c) map.get(EncodeHintType.MIN_SIZE);
                if (cVar == null) {
                    cVar = null;
                }
                c cVar3 = (c) map.get(EncodeHintType.MAX_SIZE);
                if (cVar3 != null) {
                    cVar2 = cVar3;
                }
            } else {
                cVar = null;
            }
            String a2 = j.a(str, symbolShapeHint, cVar, cVar2);
            k a3 = k.a(a2.length(), symbolShapeHint, cVar, cVar2, true);
            e eVar = new e(i.a(a2, a3), a3.f(), a3.e());
            eVar.d();
            return a(eVar, a3, i, i2);
        }
    }

    private static com.google.zxing.common.b a(e eVar, k kVar, int i, int i2) {
        int f = kVar.f();
        int e = kVar.e();
        com.google.zxing.u.d.b bVar = new com.google.zxing.u.d.b(kVar.h(), kVar.g());
        int i3 = 0;
        for (int i4 = 0; i4 < e; i4++) {
            if (i4 % kVar.e == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.h(); i6++) {
                    bVar.a(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < f; i8++) {
                if (i8 % kVar.f7406d == 0) {
                    bVar.a(i7, i3, true);
                    i7++;
                }
                bVar.a(i7, i3, eVar.a(i8, i4));
                i7++;
                int i9 = kVar.f7406d;
                if (i8 % i9 == i9 - 1) {
                    bVar.a(i7, i3, i4 % 2 == 0);
                    i7++;
                }
            }
            i3++;
            int i10 = kVar.e;
            if (i4 % i10 == i10 - 1) {
                int i11 = 0;
                for (int i12 = 0; i12 < kVar.h(); i12++) {
                    bVar.a(i11, i3, true);
                    i11++;
                }
                i3++;
            }
        }
        return a(bVar, i, i2);
    }

    private static com.google.zxing.common.b a(com.google.zxing.u.d.b bVar, int i, int i2) {
        com.google.zxing.common.b bVar2;
        int c2 = bVar.c();
        int b2 = bVar.b();
        int max = Math.max(i, c2);
        int max2 = Math.max(i2, b2);
        int min = Math.min(max / c2, max2 / b2);
        int i3 = (max - (c2 * min)) / 2;
        int i4 = (max2 - (b2 * min)) / 2;
        if (i2 < b2 || i < c2) {
            bVar2 = new com.google.zxing.common.b(c2, b2);
            i3 = 0;
            i4 = 0;
        } else {
            bVar2 = new com.google.zxing.common.b(i, i2);
        }
        bVar2.c();
        int i5 = 0;
        while (i5 < b2) {
            int i6 = 0;
            while (i6 < c2) {
                if (bVar.a(i6, i5) == 1) {
                    bVar2.a(i3, i4, min, min);
                }
                i6++;
                i3 += min;
            }
            i5++;
            i4 += min;
        }
        return bVar2;
    }
}
