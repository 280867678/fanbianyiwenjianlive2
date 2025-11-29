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
import com.google.zxing.qrcode.decoder.C4674e;
import com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData;
import com.google.zxing.qrcode.p262a.C4655c;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.a */
/* loaded from: classes2.dex */
public class QRCodeReader implements Reader {

    /* renamed from: a */
    private static final ResultPoint[] f26444a = new ResultPoint[0];

    /* renamed from: b */
    private final C4674e f26445b = new C4674e();

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final C4674e m15038b() {
        return this.f26445b;
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15042a(BinaryBitmap bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo15041a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public final Result mo15041a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPoint[] lVarArr;
        DecoderResult dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            DetectorResult b = new C4655c(bVar.m15919c()).m15019b(map);
            dVar = this.f26445b.m14895a(b.m15649d(), map);
            lVarArr = b.m15648e();
        } else {
            dVar = this.f26445b.m14895a(m15040a(bVar.m15919c()), map);
            lVarArr = f26444a;
        }
        if (dVar.m15653h() instanceof QRCodeDecoderMetaData) {
            ((QRCodeDecoderMetaData) dVar.m15653h()).m14884a(lVarArr);
        }
        Result kVar = new Result(dVar.m15658c(), dVar.m15664a(), lVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> d = dVar.m15657d();
        if (d != null) {
            kVar.m15262a(ResultMetadataType.BYTE_SEGMENTS, d);
        }
        String e = dVar.m15656e();
        if (e != null) {
            kVar.m15262a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        if (dVar.m15652i()) {
            kVar.m15262a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.m15650k()));
            kVar.m15262a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.m15651j()));
        }
        return kVar;
    }

    /* renamed from: a */
    private static BitMatrix m15040a(BitMatrix bVar) throws NotFoundException {
        int[] d = bVar.m15675d();
        int[] e = bVar.m15673e();
        if (d == null || e == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float a = m15039a(d, bVar);
        int i = d[1];
        int i2 = e[1];
        int i3 = d[0];
        int i4 = e[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 == i4 - i3 || (i4 = i3 + i5) < bVar.m15672f()) {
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
                        if (bVar.m15689a(((int) (i13 * a)) + i8, i12)) {
                            bVar2.m15681b(i13, i11);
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
    private static float m15039a(int[] iArr, BitMatrix bVar) throws NotFoundException {
        int g = bVar.m15671g();
        int f = bVar.m15672f();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < f && i2 < g) {
            if (z != bVar.m15689a(i, i2)) {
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
