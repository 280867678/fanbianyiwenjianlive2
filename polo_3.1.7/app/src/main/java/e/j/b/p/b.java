package e.j.b.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import e.j.b.c;
import e.j.b.m;
import e.j.b.p.d.e;
import e.j.b.p.d.i;
import e.j.b.p.d.j;
import e.j.b.p.d.k;
import java.util.Map;

/* compiled from: DataMatrixWriter.java */
/* loaded from: classes.dex */
public final class b implements m {
    @Override // e.j.b.m
    public e.j.b.o.b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) {
        c cVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        } else if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i2 + 'x' + i3);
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
            eVar.a();
            return a(eVar, a3, i2, i3);
        }
    }

    public static e.j.b.o.b a(e eVar, k kVar, int i2, int i3) {
        int f2 = kVar.f();
        int e2 = kVar.e();
        e.j.b.u.e.b bVar = new e.j.b.u.e.b(kVar.h(), kVar.g());
        int i4 = 0;
        for (int i5 = 0; i5 < e2; i5++) {
            if (i5 % kVar.f11147e == 0) {
                int i6 = 0;
                for (int i7 = 0; i7 < kVar.h(); i7++) {
                    bVar.a(i6, i4, i7 % 2 == 0);
                    i6++;
                }
                i4++;
            }
            int i8 = 0;
            for (int i9 = 0; i9 < f2; i9++) {
                if (i9 % kVar.f11146d == 0) {
                    bVar.a(i8, i4, true);
                    i8++;
                }
                bVar.a(i8, i4, eVar.a(i9, i5));
                i8++;
                int i10 = kVar.f11146d;
                if (i9 % i10 == i10 - 1) {
                    bVar.a(i8, i4, i5 % 2 == 0);
                    i8++;
                }
            }
            i4++;
            int i11 = kVar.f11147e;
            if (i5 % i11 == i11 - 1) {
                int i12 = 0;
                for (int i13 = 0; i13 < kVar.h(); i13++) {
                    bVar.a(i12, i4, true);
                    i12++;
                }
                i4++;
            }
        }
        return a(bVar, i2, i3);
    }

    public static e.j.b.o.b a(e.j.b.u.e.b bVar, int i2, int i3) {
        e.j.b.o.b bVar2;
        int c2 = bVar.c();
        int b2 = bVar.b();
        int max = Math.max(i2, c2);
        int max2 = Math.max(i3, b2);
        int min = Math.min(max / c2, max2 / b2);
        int i4 = (max - (c2 * min)) / 2;
        int i5 = (max2 - (b2 * min)) / 2;
        if (i3 < b2 || i2 < c2) {
            bVar2 = new e.j.b.o.b(c2, b2);
            i4 = 0;
            i5 = 0;
        } else {
            bVar2 = new e.j.b.o.b(i2, i3);
        }
        bVar2.a();
        int i6 = 0;
        while (i6 < b2) {
            int i7 = 0;
            while (i7 < c2) {
                if (bVar.a(i7, i6) == 1) {
                    bVar2.a(i4, i5, min, min);
                }
                i7++;
                i4 += min;
            }
            i6++;
            i5 += min;
        }
        return bVar2;
    }
}
