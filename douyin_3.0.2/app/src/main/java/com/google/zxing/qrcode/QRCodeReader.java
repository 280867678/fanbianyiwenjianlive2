package com.google.zxing.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.qrcode.decoder.C4311e;
import com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData;
import com.google.zxing.qrcode.p242a.C4292c;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.a */
/* loaded from: classes.dex */
public class QRCodeReader implements Reader {

    /* renamed from: a */
    private static final ResultPoint[] f24418a = new ResultPoint[0];

    /* renamed from: b */
    private final C4311e f24419b = new C4311e();

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final C4311e m12453b() {
        return this.f24419b;
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12457a(BinaryBitmap bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo12456a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public final Result mo12456a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPoint[] lVarArr;
        DecoderResult dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            DetectorResult b = new C4292c(bVar.m13334c()).m12434b(map);
            dVar = this.f24419b.m12310a(b.m13064d(), map);
            lVarArr = b.m13063e();
        } else {
            dVar = this.f24419b.m12310a(m12455a(bVar.m13334c()), map);
            lVarArr = f24418a;
        }
        if (dVar.m13068h() instanceof QRCodeDecoderMetaData) {
            ((QRCodeDecoderMetaData) dVar.m13068h()).m12299a(lVarArr);
        }
        Result kVar = new Result(dVar.m13073c(), dVar.m13079a(), lVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> d = dVar.m13072d();
        if (d != null) {
            kVar.m12677a(ResultMetadataType.BYTE_SEGMENTS, d);
        }
        String e = dVar.m13071e();
        if (e != null) {
            kVar.m12677a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        if (dVar.m13067i()) {
            kVar.m12677a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.m13065k()));
            kVar.m12677a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.m13066j()));
        }
        return kVar;
    }

    /* renamed from: a */
    private static BitMatrix m12455a(BitMatrix bVar) throws NotFoundException {
        int[] d = bVar.m13090d();
        int[] e = bVar.m13088e();
        if (d == null || e == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float a = m12454a(d, bVar);
        int i = d[1];
        int i2 = e[1];
        int i3 = d[0];
        int i4 = e[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 == i4 - i3 || (i4 = i3 + i5) < bVar.m13087f()) {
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
                BitMatrix bVar2 = new BitMatrix(round, round2);
                for (int i11 = 0; i11 < round2; i11++) {
                    int i12 = ((int) (i11 * a)) + i7;
                    for (int i13 = 0; i13 < round; i13++) {
                        if (bVar.m13104a(((int) (i13 * a)) + i8, i12)) {
                            bVar2.m13096b(i13, i11);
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
    private static float m12454a(int[] iArr, BitMatrix bVar) throws NotFoundException {
        int g = bVar.m13086g();
        int f = bVar.m13087f();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < f && i2 < g) {
            if (z != bVar.m13104a(i, i2)) {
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
