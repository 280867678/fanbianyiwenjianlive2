package p067e.p170j.p222b.p229p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.util.Map;
import p067e.p170j.p222b.Dimension;
import p067e.p170j.p222b.Writer;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p229p.p231d.C4679j;
import p067e.p170j.p222b.p229p.p231d.DefaultPlacement;
import p067e.p170j.p222b.p229p.p231d.ErrorCorrection;
import p067e.p170j.p222b.p229p.p231d.SymbolInfo;
import p067e.p170j.p222b.p244u.p247e.ByteMatrix;

/* renamed from: e.j.b.p.b */
/* loaded from: classes.dex */
public final class DataMatrixWriter implements Writer {
    @Override // p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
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
            String a = C4679j.m5657a(str, symbolShapeHint, cVar, cVar2);
            SymbolInfo a2 = SymbolInfo.m5644a(a.length(), symbolShapeHint, cVar, cVar2, true);
            DefaultPlacement eVar = new DefaultPlacement(ErrorCorrection.m5662a(a, a2), a2.m5638f(), a2.m5639e());
            eVar.m5697a();
            return m5734a(eVar, a2, i, i2);
        }
    }

    /* renamed from: a */
    public static BitMatrix m5734a(DefaultPlacement eVar, SymbolInfo kVar, int i, int i2) {
        int f = kVar.m5638f();
        int e = kVar.m5639e();
        ByteMatrix bVar = new ByteMatrix(kVar.m5636h(), kVar.m5637g());
        int i3 = 0;
        for (int i4 = 0; i4 < e; i4++) {
            if (i4 % kVar.f16775e == 0) {
                int i5 = 0;
                for (int i6 = 0; i6 < kVar.m5636h(); i6++) {
                    bVar.m5197a(i5, i3, i6 % 2 == 0);
                    i5++;
                }
                i3++;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < f; i8++) {
                if (i8 % kVar.f16774d == 0) {
                    bVar.m5197a(i7, i3, true);
                    i7++;
                }
                bVar.m5197a(i7, i3, eVar.m5695a(i8, i4));
                i7++;
                int i9 = kVar.f16774d;
                if (i8 % i9 == i9 - 1) {
                    bVar.m5197a(i7, i3, i4 % 2 == 0);
                    i7++;
                }
            }
            i3++;
            int i10 = kVar.f16775e;
            if (i4 % i10 == i10 - 1) {
                int i11 = 0;
                for (int i12 = 0; i12 < kVar.m5636h(); i12++) {
                    bVar.m5197a(i11, i3, true);
                    i11++;
                }
                i3++;
            }
        }
        return m5733a(bVar, i, i2);
    }

    /* renamed from: a */
    public static BitMatrix m5733a(ByteMatrix bVar, int i, int i2) {
        BitMatrix bVar2;
        int c = bVar.m5195c();
        int b = bVar.m5196b();
        int max = Math.max(i, c);
        int max2 = Math.max(i2, b);
        int min = Math.min(max / c, max2 / b);
        int i3 = (max - (c * min)) / 2;
        int i4 = (max2 - (b * min)) / 2;
        if (i2 < b || i < c) {
            bVar2 = new BitMatrix(c, b);
            i3 = 0;
            i4 = 0;
        } else {
            bVar2 = new BitMatrix(i, i2);
        }
        bVar2.m5823a();
        int i5 = 0;
        while (i5 < b) {
            int i6 = 0;
            while (i6 < c) {
                if (bVar.m5199a(i6, i5) == 1) {
                    bVar2.m5821a(i3, i4, min, min);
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
