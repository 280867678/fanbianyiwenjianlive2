package com.google.zxing.qrcode;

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
import com.google.zxing.qrcode.decoder.C7219d;
import com.google.zxing.qrcode.decoder.C7221f;
import com.google.zxing.qrcode.detector.C7228c;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.a */
/* loaded from: classes4.dex */
public class C7198a implements AbstractC7106j {

    /* renamed from: a */
    private static final C7108l[] f23768a = new C7108l[0];

    /* renamed from: b */
    private final C7219d f23769b = new C7219d();

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final C7219d m46145b() {
        return this.f23769b;
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public C7107k mo46149a(C7019b bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo46148a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public final C7107k mo46148a(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        C7108l[] lVarArr;
        C7063d dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            C7065f b = new C7228c(bVar.m46999c()).m45986b(map);
            dVar = this.f23769b.m46050a(b.m46753d(), map);
            lVarArr = b.m46752e();
        } else {
            dVar = this.f23769b.m46050a(m46147a(bVar.m46999c()), map);
            lVarArr = f23768a;
        }
        if (dVar.m46757h() instanceof C7221f) {
            ((C7221f) dVar.m46757h()).m46039a(lVarArr);
        }
        C7107k kVar = new C7107k(dVar.m46762c(), dVar.m46768a(), lVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> d = dVar.m46761d();
        if (d != null) {
            kVar.m46554a(ResultMetadataType.BYTE_SEGMENTS, d);
        }
        String e = dVar.m46760e();
        if (e != null) {
            kVar.m46554a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        if (dVar.m46756i()) {
            kVar.m46554a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.m46754k()));
            kVar.m46554a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.m46755j()));
        }
        return kVar;
    }

    /* renamed from: a */
    private static C7061b m46147a(C7061b bVar) throws NotFoundException {
        int[] d = bVar.m46779d();
        int[] e = bVar.m46777e();
        if (d == null || e == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float a = m46146a(d, bVar);
        int i = d[1];
        int i2 = e[1];
        int i3 = d[0];
        int i4 = e[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 == i4 - i3 || (i4 = i3 + i5) < bVar.m46776f()) {
            int round = Math.round(((i4 - i3) + 1) / a);
            int round2 = Math.round((i5 + 1) / a);
            if (round <= 0 || round2 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            } else if (round2 == round) {
                int i6 = (int) (a / 2.0f);
                int i7 = i + i6;
                int i8 = i3 + i6;
                int i9 = (((int) ((round - 1) * a)) + i8) - i4;
                if (i9 > 0) {
                    if (i9 <= i6) {
                        i8 -= i9;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                int i10 = (((int) ((round2 - 1) * a)) + i7) - i2;
                if (i10 > 0) {
                    if (i10 <= i6) {
                        i7 -= i10;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                C7061b bVar2 = new C7061b(round, round2);
                for (int i11 = 0; i11 < round2; i11++) {
                    int i12 = ((int) (i11 * a)) + i7;
                    for (int i13 = 0; i13 < round; i13++) {
                        if (bVar.m46793a(((int) (i13 * a)) + i8, i12)) {
                            bVar2.m46785b(i13, i11);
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

    /* renamed from: a */
    private static float m46146a(int[] iArr, C7061b bVar) throws NotFoundException {
        int g = bVar.m46775g();
        int f = bVar.m46776f();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < f && i2 < g) {
            if (z != bVar.m46793a(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i != f && i2 != g) {
            return (i - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
