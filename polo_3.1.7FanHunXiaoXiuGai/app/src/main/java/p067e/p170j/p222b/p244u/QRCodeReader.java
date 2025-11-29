package p067e.p170j.p222b.p244u;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Reader;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.DetectorResult;
import p067e.p170j.p222b.p244u.p245c.C4689d;
import p067e.p170j.p222b.p244u.p245c.QRCodeDecoderMetaData;
import p067e.p170j.p222b.p244u.p246d.C4693c;

/* renamed from: e.j.b.u.a */
/* loaded from: classes.dex */
public class QRCodeReader implements Reader {

    /* renamed from: b */
    public static final ResultPoint[] f16975b = new ResultPoint[0];

    /* renamed from: a */
    public final C4689d f16976a = new C4689d();

    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    public final Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPoint[] kVarArr;
        DecoderResult dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            DetectorResult a = new C4693c(bVar.m5934a()).m5212a(map);
            dVar = this.f16976a.m5252a(a.m5791a(), map);
            kVarArr = a.m5790b();
        } else {
            dVar = this.f16976a.m5252a(m5274a(bVar.m5934a()), map);
            kVarArr = f16975b;
        }
        if (dVar.m5797d() instanceof QRCodeDecoderMetaData) {
            ((QRCodeDecoderMetaData) dVar.m5797d()).m5244a(kVarArr);
        }
        Result jVar = new Result(dVar.m5793h(), dVar.m5796e(), kVarArr, BarcodeFormat.QR_CODE);
        List<byte[]> a2 = dVar.m5804a();
        if (a2 != null) {
            jVar.m5915a(ResultMetadataType.BYTE_SEGMENTS, a2);
        }
        String b = dVar.m5800b();
        if (b != null) {
            jVar.m5915a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b);
        }
        if (dVar.m5792i()) {
            jVar.m5915a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.m5794g()));
            jVar.m5915a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.m5795f()));
        }
        return jVar;
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }

    /* renamed from: a */
    public static BitMatrix m5274a(BitMatrix bVar) throws NotFoundException {
        int[] e = bVar.m5811e();
        int[] b = bVar.m5817b();
        if (e == null || b == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float a = m5273a(e, bVar);
        int i = e[1];
        int i2 = b[1];
        int i3 = e[0];
        int i4 = b[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 == i4 - i3 || (i4 = i3 + i5) < bVar.m5810f()) {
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
                        if (bVar.m5816b(((int) (i13 * a)) + i8, i12)) {
                            bVar2.m5813c(i13, i11);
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
    public static float m5273a(int[] iArr, BitMatrix bVar) throws NotFoundException {
        int d = bVar.m5812d();
        int f = bVar.m5810f();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < f && i2 < d) {
            if (z != bVar.m5816b(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i != f && i2 != d) {
            return (i - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
