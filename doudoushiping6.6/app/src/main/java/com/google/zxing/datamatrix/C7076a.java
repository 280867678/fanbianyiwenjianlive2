package com.google.zxing.datamatrix;

import com.google.zxing.AbstractC7106j;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.C7065f;
import com.google.zxing.datamatrix.decoder.C7082c;
import com.google.zxing.datamatrix.p224a.C7077a;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.datamatrix.a */
/* loaded from: classes4.dex */
public final class C7076a implements AbstractC7106j {

    /* renamed from: a */
    private static final C7108l[] f23290a = new C7108l[0];

    /* renamed from: b */
    private final C7082c f23291b = new C7082c();

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo46148a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C7108l[] lVarArr;
        C7063d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            C7065f a = new C7077a(bVar.m46999c()).m46701a();
            dVar = this.f23291b.m46667a(a.m46753d());
            lVarArr = a.m46752e();
        } else {
            dVar = this.f23291b.m46667a(m46703a(bVar.m46999c()));
            lVarArr = f23290a;
        }
        C7107k kVar = new C7107k(dVar.m46762c(), dVar.m46768a(), lVarArr, BarcodeFormat.DATA_MATRIX);
        List<byte[]> d = dVar.m46761d();
        if (d != null) {
            kVar.m46554a(ResultMetadataType.BYTE_SEGMENTS, d);
        }
        String e = dVar.m46760e();
        if (e != null) {
            kVar.m46554a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        return kVar;
    }

    /* renamed from: a */
    private static C7061b m46703a(C7061b bVar) throws NotFoundException {
        int[] d = bVar.m46779d();
        int[] e = bVar.m46777e();
        if (d == null || e == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int a = m46702a(d, bVar);
        int i = d[1];
        int i2 = e[1];
        int i3 = d[0];
        int i4 = ((e[0] - i3) + 1) / a;
        int i5 = ((i2 - i) + 1) / a;
        if (i4 <= 0 || i5 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = a / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        C7061b bVar2 = new C7061b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * a) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.m46793a((i11 * a) + i8, i10)) {
                    bVar2.m46785b(i11, i9);
                }
            }
        }
        return bVar2;
    }

    /* renamed from: a */
    private static int m46702a(int[] iArr, C7061b bVar) throws NotFoundException {
        int f = bVar.m46776f();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < f && bVar.m46793a(i, i2)) {
            i++;
        }
        if (i != f) {
            int i3 = i - iArr[0];
            if (i3 != 0) {
                return i3;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
