package com.google.zxing.pdf417;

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
import com.google.zxing.common.DecoderResult;
import com.google.zxing.p249c.MultipleBarcodeReader;
import com.google.zxing.pdf417.p259a.PDF417ScanningDecoder;
import com.google.zxing.pdf417.p261b.C4653a;
import com.google.zxing.pdf417.p261b.PDF417DetectorResult;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.b */
/* loaded from: classes2.dex */
public final class PDF417Reader implements MultipleBarcodeReader, Reader {
    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15042a(BinaryBitmap bVar) throws NotFoundException, FormatException, ChecksumException {
        return mo15041a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15041a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        Result[] a = m15125a(bVar, map, false);
        if (a != null && a.length != 0 && a[0] != null) {
            return a[0];
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.p249c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo15122a_(BinaryBitmap bVar) throws NotFoundException {
        return mo15121a_(bVar, null);
    }

    @Override // com.google.zxing.p249c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo15121a_(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        try {
            return m15125a(bVar, map, true);
        } catch (ChecksumException | FormatException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    private static Result[] m15125a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, FormatException, ChecksumException {
        ArrayList arrayList = new ArrayList();
        PDF417DetectorResult a = C4653a.m15118a(bVar, map, z);
        for (ResultPoint[] lVarArr : a.m15110b()) {
            DecoderResult a2 = PDF417ScanningDecoder.m15144a(a.m15111a(), lVarArr[4], lVarArr[5], lVarArr[6], lVarArr[7], m15119b(lVarArr), m15123a(lVarArr));
            Result kVar = new Result(a2.m15658c(), a2.m15664a(), lVarArr, BarcodeFormat.PDF_417);
            kVar.m15262a(ResultMetadataType.ERROR_CORRECTION_LEVEL, a2.m15656e());
            PDF417ResultMetadata cVar = (PDF417ResultMetadata) a2.m15653h();
            if (cVar != null) {
                kVar.m15262a(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(kVar);
        }
        return (Result[]) arrayList.toArray(new Result[arrayList.size()]);
    }

    /* renamed from: a */
    private static int m15124a(ResultPoint lVar, ResultPoint lVar2) {
        if (lVar == null || lVar2 == null) {
            return 0;
        }
        return (int) Math.abs(lVar.m15253a() - lVar2.m15253a());
    }

    /* renamed from: b */
    private static int m15120b(ResultPoint lVar, ResultPoint lVar2) {
        if (lVar == null || lVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(lVar.m15253a() - lVar2.m15253a());
    }

    /* renamed from: a */
    private static int m15123a(ResultPoint[] lVarArr) {
        return Math.max(Math.max(m15124a(lVarArr[0], lVarArr[4]), (m15124a(lVarArr[6], lVarArr[2]) * 17) / 18), Math.max(m15124a(lVarArr[1], lVarArr[5]), (m15124a(lVarArr[7], lVarArr[3]) * 17) / 18));
    }

    /* renamed from: b */
    private static int m15119b(ResultPoint[] lVarArr) {
        return Math.min(Math.min(m15120b(lVarArr[0], lVarArr[4]), (m15120b(lVarArr[6], lVarArr[2]) * 17) / 18), Math.min(m15120b(lVarArr[1], lVarArr[5]), (m15120b(lVarArr[7], lVarArr[3]) * 17) / 18));
    }
}
