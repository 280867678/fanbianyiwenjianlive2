package com.google.zxing.datamatrix;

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
import com.google.zxing.datamatrix.p257a.C4638d;
import com.google.zxing.datamatrix.p258b.C4642a;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.datamatrix.a */
/* loaded from: classes2.dex */
public final class DataMatrixReader implements Reader {

    /* renamed from: a */
    private static final ResultPoint[] f26166a = new ResultPoint[0];

    /* renamed from: b */
    private final C4638d f26167b = new C4638d();

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15042a(BinaryBitmap bVar) throws NotFoundException, ChecksumException, FormatException {
        return mo15041a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15041a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        ResultPoint[] lVarArr;
        DecoderResult dVar;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            DetectorResult a = new C4642a(bVar.m15919c()).m15374a();
            dVar = this.f26167b.m15392a(a.m15649d());
            lVarArr = a.m15648e();
        } else {
            dVar = this.f26167b.m15392a(m15416a(bVar.m15919c()));
            lVarArr = f26166a;
        }
        Result kVar = new Result(dVar.m15658c(), dVar.m15664a(), lVarArr, BarcodeFormat.DATA_MATRIX);
        List<byte[]> d = dVar.m15657d();
        if (d != null) {
            kVar.m15262a(ResultMetadataType.BYTE_SEGMENTS, d);
        }
        String e = dVar.m15656e();
        if (e != null) {
            kVar.m15262a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e);
        }
        return kVar;
    }

    /* renamed from: a */
    private static BitMatrix m15416a(BitMatrix bVar) throws NotFoundException {
        int[] d = bVar.m15675d();
        int[] e = bVar.m15673e();
        if (d == null || e == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int a = m15415a(d, bVar);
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
        BitMatrix bVar2 = new BitMatrix(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * a) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.m15689a((i11 * a) + i8, i10)) {
                    bVar2.m15681b(i11, i9);
                }
            }
        }
        return bVar2;
    }

    /* renamed from: a */
    private static int m15415a(int[] iArr, BitMatrix bVar) throws NotFoundException {
        int f = bVar.m15672f();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < f && bVar.m15689a(i, i2)) {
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
