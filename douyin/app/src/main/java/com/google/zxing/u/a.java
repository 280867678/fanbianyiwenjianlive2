package com.google.zxing.u;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.b;
import com.google.zxing.common.d;
import com.google.zxing.common.f;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.qrcode.decoder.e;
import com.google.zxing.qrcode.decoder.g;
import com.google.zxing.u.c.c;
import java.util.List;
import java.util.Map;

/* compiled from: QRCodeReader.java */
/* loaded from: classes2.dex */
public class a implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final l[] f7700b = new l[0];

    /* renamed from: a  reason: collision with root package name */
    private final e f7701a = new e();

    @Override // com.google.zxing.j
    public k a(b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.j
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final e b() {
        return this.f7701a;
    }

    @Override // com.google.zxing.j
    public final k a(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        l[] lVarArr;
        d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f a2 = new c(bVar.a()).a(map);
            dVar = this.f7701a.a(a2.a(), map);
            lVarArr = a2.b();
        } else {
            dVar = this.f7701a.a(a(bVar.a()), map);
            lVarArr = f7700b;
        }
        if (dVar.f() instanceof g) {
            ((g) dVar.f()).a(lVarArr);
        }
        k kVar = new k(dVar.j(), dVar.g(), lVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> a3 = dVar.a();
        if (a3 != null) {
            kVar.a(ResultMetadataType.BYTE_SEGMENTS, a3);
        }
        String b2 = dVar.b();
        if (b2 != null) {
            kVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b2);
        }
        if (dVar.k()) {
            kVar.a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.i()));
            kVar.a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.h()));
        }
        return kVar;
    }

    private static com.google.zxing.common.b a(com.google.zxing.common.b bVar) throws NotFoundException {
        int[] h = bVar.h();
        int[] d2 = bVar.d();
        if (h == null || d2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float a2 = a(h, bVar);
        int i = h[1];
        int i2 = d2[1];
        int i3 = h[0];
        int i4 = d2[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 == i4 - i3 || (i4 = i3 + i5) < bVar.i()) {
            int round = Math.round(((i4 - i3) + 1) / a2);
            int round2 = Math.round((i5 + 1) / a2);
            if (round <= 0 || round2 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            } else if (round2 == round) {
                int i6 = (int) (a2 / 2.0f);
                int i7 = i + i6;
                int i8 = i3 + i6;
                int i9 = (((int) ((round - 1) * a2)) + i8) - i4;
                if (i9 > 0) {
                    if (i9 <= i6) {
                        i8 -= i9;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                int i10 = (((int) ((round2 - 1) * a2)) + i7) - i2;
                if (i10 > 0) {
                    if (i10 <= i6) {
                        i7 -= i10;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                com.google.zxing.common.b bVar2 = new com.google.zxing.common.b(round, round2);
                for (int i11 = 0; i11 < round2; i11++) {
                    int i12 = ((int) (i11 * a2)) + i7;
                    for (int i13 = 0; i13 < round; i13++) {
                        if (bVar.b(((int) (i13 * a2)) + i8, i12)) {
                            bVar2.c(i13, i11);
                        }
                    }
                }
                return bVar2;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private static float a(int[] iArr, com.google.zxing.common.b bVar) throws NotFoundException {
        int f = bVar.f();
        int i = bVar.i();
        int i2 = iArr[0];
        boolean z = true;
        int i3 = iArr[1];
        int i4 = 0;
        while (i2 < i && i3 < f) {
            if (z != bVar.b(i2, i3)) {
                i4++;
                if (i4 == 5) {
                    break;
                }
                z = !z;
            }
            i2++;
            i3++;
        }
        if (i2 != i && i3 != f) {
            return (i2 - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
