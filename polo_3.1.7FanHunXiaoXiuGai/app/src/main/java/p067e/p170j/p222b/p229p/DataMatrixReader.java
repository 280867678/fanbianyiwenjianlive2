package p067e.p170j.p222b.p229p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.datamatrix.detector.Detector;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Reader;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p226o.DetectorResult;
import p067e.p170j.p222b.p229p.p230c.C4674c;

/* renamed from: e.j.b.p.a */
/* loaded from: classes.dex */
public final class DataMatrixReader implements Reader {

    /* renamed from: b */
    public static final ResultPoint[] f16733b = new ResultPoint[0];

    /* renamed from: a */
    public final C4674c f16734a = new C4674c();

    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPoint[] kVarArr;
        DecoderResult dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            DetectorResult a = new Detector(bVar.m5934a()).m18836a();
            dVar = this.f16734a.m5719a(a.m5791a());
            kVarArr = a.m5790b();
        } else {
            dVar = this.f16734a.m5719a(m5736a(bVar.m5934a()));
            kVarArr = f16733b;
        }
        Result jVar = new Result(dVar.m5793h(), dVar.m5796e(), kVarArr, BarcodeFormat.DATA_MATRIX);
        List<byte[]> a2 = dVar.m5804a();
        if (a2 != null) {
            jVar.m5915a(ResultMetadataType.BYTE_SEGMENTS, a2);
        }
        String b = dVar.m5800b();
        if (b != null) {
            jVar.m5915a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b);
        }
        return jVar;
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }

    /* renamed from: a */
    public static BitMatrix m5736a(BitMatrix bVar) throws NotFoundException {
        int[] e = bVar.m5811e();
        int[] b = bVar.m5817b();
        if (e == null || b == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int a = m5735a(e, bVar);
        int i = e[1];
        int i2 = b[1];
        int i3 = e[0];
        int i4 = ((b[0] - i3) + 1) / a;
        int i5 = ((i2 - i) + 1) / a;
        if (i4 <= 0 || i5 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = a / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        BitMatrix bVar2 = new BitMatrix(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * a) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.m5816b((i11 * a) + i8, i10)) {
                    bVar2.m5813c(i11, i9);
                }
            }
        }
        return bVar2;
    }

    /* renamed from: a */
    public static int m5735a(int[] iArr, BitMatrix bVar) throws NotFoundException {
        int f = bVar.m5810f();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < f && bVar.m5816b(i, i2)) {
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
