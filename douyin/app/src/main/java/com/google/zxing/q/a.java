package com.google.zxing.q;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.b;
import com.google.zxing.common.d;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.q.b.c;
import java.util.Map;

/* compiled from: MaxiCodeReader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final l[] f7503b = new l[0];

    /* renamed from: c  reason: collision with root package name */
    private static final int f7504c = 30;

    /* renamed from: d  reason: collision with root package name */
    private static final int f7505d = 33;

    /* renamed from: a  reason: collision with root package name */
    private final c f7506a = new c();

    @Override // com.google.zxing.j
    public k a(b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, null);
    }

    @Override // com.google.zxing.j
    public void a() {
    }

    @Override // com.google.zxing.j
    public k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        d a2 = this.f7506a.a(a(bVar.a()), map);
        k kVar = new k(a2.j(), a2.g(), f7503b, BarcodeFormat.MAXICODE);
        String b2 = a2.b();
        if (b2 != null) {
            kVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b2);
        }
        return kVar;
    }

    private static com.google.zxing.common.b a(com.google.zxing.common.b bVar) throws NotFoundException {
        int[] e = bVar.e();
        if (e != null) {
            int i = e[0];
            int i2 = e[1];
            int i3 = e[2];
            int i4 = e[3];
            com.google.zxing.common.b bVar2 = new com.google.zxing.common.b(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (bVar.b(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        bVar2.c(i7, i5);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
