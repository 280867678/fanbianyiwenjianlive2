package com.google.zxing.datamatrix;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Dimension;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.C4647j;
import com.google.zxing.datamatrix.encoder.DefaultPlacement;
import com.google.zxing.datamatrix.encoder.ErrorCorrection;
import com.google.zxing.datamatrix.encoder.SymbolInfo;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.qrcode.p263b.ByteMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.datamatrix.b */
/* loaded from: classes2.dex */
public final class DataMatrixWriter implements Writer {
    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14990a(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return mo14989a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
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
            String a = C4647j.m15313a(str, symbolShapeHint, cVar, cVar2);
            SymbolInfo a2 = SymbolInfo.m15299a(a.length(), symbolShapeHint, cVar, cVar2, true);
            DefaultPlacement eVar = new DefaultPlacement(ErrorCorrection.m15319a(a, a2), a2.m15295b(), a2.m15293c());
            eVar.m15346d();
            return m15376a(eVar, a2, i, i2);
        }
    }

    /* renamed from: a */
    private static BitMatrix m15376a(DefaultPlacement eVar, SymbolInfo kVar, int i, int i2) {
        int b = kVar.m15295b();
        int c = kVar.m15293c();
        ByteMatrix bVar = new ByteMatrix(kVar.m15291d(), kVar.m15290e());
        int i3 = 0;
        for (int i4 = 0; i4 < c; i4++) {
            if (i4 % kVar.f26247c == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.m15291d(); i6++) {
                    bVar.m14981a(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < b; i8++) {
                if (i8 % kVar.f26246b == 0) {
                    bVar.m14981a(i7, i3, true);
                    i7++;
                }
                bVar.m14981a(i7, i3, eVar.m15355a(i8, i4));
                i7++;
                if (i8 % kVar.f26246b == kVar.f26246b - 1) {
                    bVar.m14981a(i7, i3, i4 % 2 == 0);
                    i7++;
                }
            }
            i3++;
            if (i4 % kVar.f26247c == kVar.f26247c - 1) {
                int i9 = 0;
                for (int i10 = 0; i10 < kVar.m15291d(); i10++) {
                    bVar.m14981a(i9, i3, true);
                    i9++;
                }
                i3++;
            }
        }
        return m15375a(bVar, i, i2);
    }

    /* renamed from: a */
    private static BitMatrix m15375a(ByteMatrix bVar, int i, int i2) {
        BitMatrix bVar2;
        int b = bVar.m14980b();
        int a = bVar.m14986a();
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
        bVar2.m15690a();
        int i5 = 0;
        while (i5 < a) {
            int i6 = 0;
            while (i6 < b) {
                if (bVar.m14984a(i6, i5) == 1) {
                    bVar2.m15688a(i3, i4, min, min);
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
