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
import com.google.zxing.p229c.MultipleBarcodeReader;
import com.google.zxing.pdf417.p239a.PDF417ScanningDecoder;
import com.google.zxing.pdf417.p241b.C4290a;
import com.google.zxing.pdf417.p241b.PDF417DetectorResult;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.b */
/* loaded from: classes.dex */
public final class PDF417Reader implements MultipleBarcodeReader, Reader {
    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12457a(BinaryBitmap bVar) throws NotFoundException, FormatException, ChecksumException {
        return mo12456a(bVar, (Map<DecodeHintType, ?>) null);
    }

    @Override // com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12456a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        Result[] a = m12540a(bVar, map, false);
        if (a != null && a.length != 0 && a[0] != null) {
            return a[0];
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.p229c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo12537a_(BinaryBitmap bVar) throws NotFoundException {
        return mo12536a_(bVar, null);
    }

    @Override // com.google.zxing.p229c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo12536a_(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        try {
            return m12540a(bVar, map, true);
        } catch (ChecksumException | FormatException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    private static Result[] m12540a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, FormatException, ChecksumException {
        ArrayList arrayList = new ArrayList();
        PDF417DetectorResult a = C4290a.m12533a(bVar, map, z);
        for (ResultPoint[] lVarArr : a.m12525b()) {
            DecoderResult a2 = PDF417ScanningDecoder.m12559a(a.m12526a(), lVarArr[4], lVarArr[5], lVarArr[6], lVarArr[7], m12534b(lVarArr), m12538a(lVarArr));
            Result kVar = new Result(a2.m13073c(), a2.m13079a(), lVarArr, BarcodeFormat.PDF_417);
            kVar.m12677a(ResultMetadataType.ERROR_CORRECTION_LEVEL, a2.m13071e());
            PDF417ResultMetadata cVar = (PDF417ResultMetadata) a2.m13068h();
            if (cVar != null) {
                kVar.m12677a(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(kVar);
        }
        return (Result[]) arrayList.toArray(new Result[arrayList.size()]);
    }

    /* renamed from: a */
    private static int m12539a(ResultPoint lVar, ResultPoint lVar2) {
        if (lVar == null || lVar2 == null) {
            return 0;
        }
        return (int) Math.abs(lVar.m12668a() - lVar2.m12668a());
    }

    /* renamed from: b */
    private static int m12535b(ResultPoint lVar, ResultPoint lVar2) {
        if (lVar == null || lVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(lVar.m12668a() - lVar2.m12668a());
    }

    /* renamed from: a */
    private static int m12538a(ResultPoint[] lVarArr) {
        return Math.max(Math.max(m12539a(lVarArr[0], lVarArr[4]), (m12539a(lVarArr[6], lVarArr[2]) * 17) / 18), Math.max(m12539a(lVarArr[1], lVarArr[5]), (m12539a(lVarArr[7], lVarArr[3]) * 17) / 18));
    }

    /* renamed from: b */
    private static int m12534b(ResultPoint[] lVarArr) {
        return Math.min(Math.min(m12535b(lVarArr[0], lVarArr[4]), (m12535b(lVarArr[6], lVarArr[2]) * 17) / 18), Math.min(m12535b(lVarArr[1], lVarArr[5]), (m12535b(lVarArr[7], lVarArr[3]) * 17) / 18));
    }
}
