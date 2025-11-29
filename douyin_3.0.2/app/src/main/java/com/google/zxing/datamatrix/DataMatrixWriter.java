package com.google.zxing.datamatrix;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Dimension;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.C4284j;
import com.google.zxing.datamatrix.encoder.DefaultPlacement;
import com.google.zxing.datamatrix.encoder.ErrorCorrection;
import com.google.zxing.datamatrix.encoder.SymbolInfo;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.qrcode.p243b.ByteMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.datamatrix.b */
/* loaded from: classes.dex */
public final class DataMatrixWriter implements Writer {
    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12405a(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return mo12404a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        Dimension cVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
        } else {
            SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
            Dimension cVar2 = null;
            if (map != null) {
                SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                if (symbolShapeHint2 != null) {
                    symbolShapeHint = symbolShapeHint2;
                }
                cVar = (Dimension) map.get(EncodeHintType.MIN_SIZE);
                if (cVar == null) {
                    cVar = null;
                }
                Dimension cVar3 = (Dimension) map.get(EncodeHintType.MAX_SIZE);
                if (cVar3 != null) {
                    cVar2 = cVar3;
                }
            } else {
                cVar = null;
            }
            String a = C4284j.m12728a(str, symbolShapeHint, cVar, cVar2);
            SymbolInfo a2 = SymbolInfo.m12714a(a.length(), symbolShapeHint, cVar, cVar2, true);
            DefaultPlacement eVar = new DefaultPlacement(ErrorCorrection.m12734a(a, a2), a2.m12710b(), a2.m12708c());
            eVar.m12761d();
            return m12791a(eVar, a2, i, i2);
        }
    }

    /* renamed from: a */
    private static BitMatrix m12791a(DefaultPlacement eVar, SymbolInfo kVar, int i, int i2) {
        int b = kVar.m12710b();
        int c = kVar.m12708c();
        ByteMatrix bVar = new ByteMatrix(kVar.m12706d(), kVar.m12705e());
        int i3 = 0;
        for (int i4 = 0; i4 < c; i4++) {
            if (i4 % kVar.f24221c == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.m12706d(); i6++) {
                    bVar.m12396a(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < b; i8++) {
                if (i8 % kVar.f24220b == 0) {
                    bVar.m12396a(i7, i3, true);
                    i7++;
                }
                bVar.m12396a(i7, i3, eVar.m12770a(i8, i4));
                i7++;
                if (i8 % kVar.f24220b == kVar.f24220b - 1) {
                    bVar.m12396a(i7, i3, i4 % 2 == 0);
                    i7++;
                }
            }
            i3++;
            if (i4 % kVar.f24221c == kVar.f24221c - 1) {
                int i9 = 0;
                for (int i10 = 0; i10 < kVar.m12706d(); i10++) {
                    bVar.m12396a(i9, i3, true);
                    i9++;
                }
                i3++;
            }
        }
        return m12790a(bVar, i, i2);
    }

    /* renamed from: a */
    private static BitMatrix m12790a(ByteMatrix bVar, int i, int i2) {
        BitMatrix bVar2;
        int b = bVar.m12395b();
        int a = bVar.m12401a();
        int max = Math.max(i, b);
        int max2 = Math.max(i2, a);
        int min = Math.min(max / b, max2 / a);
        int i3 = (max - (b * min)) / 2;
        int i4 = (max2 - (a * min)) / 2;
        if (i2 < a || i < b) {
            bVar2 = new BitMatrix(b, a);
            i3 = 0;
            i4 = 0;
        } else {
            bVar2 = new BitMatrix(i, i2);
        }
        bVar2.m13105a();
        int i5 = 0;
        while (i5 < a) {
            int i6 = 0;
            while (i6 < b) {
                if (bVar.m12399a(i6, i5) == 1) {
                    bVar2.m13103a(i3, i4, min, min);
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
