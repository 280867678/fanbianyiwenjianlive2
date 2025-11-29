package com.google.zxing.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.b;
import com.google.zxing.common.f;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.p.c.d;
import java.util.List;
import java.util.Map;

/* compiled from: DataMatrixReader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final l[] f7457b = new l[0];

    /* renamed from: a  reason: collision with root package name */
    private final d f7458a = new d();

    @Override // com.google.zxing.j
    public k a(b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.j
    public void a() {
    }

    @Override // com.google.zxing.j
    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        l[] lVarArr;
        com.google.zxing.common.d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f a2 = new com.google.zxing.p.d.a(bVar.a()).a();
            dVar = this.f7458a.a(a2.a());
            lVarArr = a2.b();
        } else {
            dVar = this.f7458a.a(a(bVar.a()));
            lVarArr = f7457b;
        }
        k kVar = new k(dVar.j(), dVar.g(), lVarArr, BarcodeFormat.DATA_MATRIX);
        List<byte[]> a3 = dVar.a();
        if (a3 != null) {
            kVar.a(ResultMetadataType.BYTE_SEGMENTS, a3);
        }
        String b2 = dVar.b();
        if (b2 != null) {
            kVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b2);
        }
        return kVar;
    }

    private static com.google.zxing.common.b a(com.google.zxing.common.b bVar) throws NotFoundException {
        int[] h = bVar.h();
        int[] d2 = bVar.d();
        if (h == null || d2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int a2 = a(h, bVar);
        int i = h[1];
        int i2 = d2[1];
        int i3 = h[0];
        int i4 = ((d2[0] - i3) + 1) / a2;
        int i5 = ((i2 - i) + 1) / a2;
        if (i4 <= 0 || i5 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = a2 / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        com.google.zxing.common.b bVar2 = new com.google.zxing.common.b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * a2) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.b((i11 * a2) + i8, i10)) {
                    bVar2.c(i11, i9);
                }
            }
        }
        return bVar2;
    }

    private static int a(int[] iArr, com.google.zxing.common.b bVar) throws NotFoundException {
        int i = bVar.i();
        int i2 = iArr[0];
        int i3 = iArr[1];
        while (i2 < i && bVar.b(i2, i3)) {
            i2++;
        }
        if (i2 != i) {
            int i4 = i2 - iArr[0];
            if (i4 != 0) {
                return i4;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
