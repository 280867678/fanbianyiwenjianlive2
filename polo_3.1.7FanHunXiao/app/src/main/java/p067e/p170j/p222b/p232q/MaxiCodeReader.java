package p067e.p170j.p222b.p232q;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Reader;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p232q.p233b.C4681c;

/* renamed from: e.j.b.q.a */
/* loaded from: classes.dex */
public final class MaxiCodeReader implements Reader {

    /* renamed from: b */
    public static final ResultPoint[] f16779b = new ResultPoint[0];

    /* renamed from: a */
    public final C4681c f16780a = new C4681c();

    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        DecoderResult a = this.f16780a.m5619a(m5630a(bVar.m5934a()), map);
        Result jVar = new Result(a.m5793h(), a.m5796e(), f16779b, BarcodeFormat.MAXICODE);
        String b = a.m5800b();
        if (b != null) {
            jVar.m5915a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b);
        }
        return jVar;
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }

    /* renamed from: a */
    public static BitMatrix m5630a(BitMatrix bVar) throws NotFoundException {
        int[] c = bVar.m5814c();
        if (c != null) {
            int i = c[0];
            int i2 = c[1];
            int i3 = c[2];
            int i4 = c[3];
            BitMatrix bVar2 = new BitMatrix(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (bVar.m5816b(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        bVar2.m5813c(i7, i5);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
