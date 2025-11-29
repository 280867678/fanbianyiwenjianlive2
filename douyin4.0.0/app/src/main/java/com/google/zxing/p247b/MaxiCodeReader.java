package com.google.zxing.p247b;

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
import com.google.zxing.p247b.p248a.C4624c;
import java.util.Map;

/* renamed from: com.google.zxing.b.a */
/* loaded from: classes2.dex */
public final class MaxiCodeReader implements Reader {

    /* renamed from: a */
    private static final ResultPoint[] f25724a = new ResultPoint[0];

    /* renamed from: b */
    private static final int f25725b = 30;

    /* renamed from: c */
    private static final int f25726c = 33;

    /* renamed from: d */
    private final C4624c f25727d = new C4624c();

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15042a(BinaryBitmap bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo15041a(bVar, null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15041a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        DecoderResult a = this.f25727d.m15902a(m15914a(bVar.m15919c()), map);
        Result kVar = new Result(a.m15658c(), a.m15664a(), f25724a, BarcodeFormat.MAXICODE);
        String e = a.m15656e();
        if (e != null) {
            kVar.m15262a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        return kVar;
    }

    /* renamed from: a */
    private static BitMatrix m15914a(BitMatrix bVar) throws NotFoundException {
        int[] c = bVar.m15678c();
        if (c != null) {
            int i = c[0];
            int i2 = c[1];
            int i3 = c[2];
            int i4 = c[3];
            BitMatrix bVar2 = new BitMatrix(30, 33);
            for (int i5 = 0; i5 < 33; i5++) {
                int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
                for (int i7 = 0; i7 < 30; i7++) {
                    if (bVar.m15689a(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                        bVar2.m15681b(i7, i5);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
