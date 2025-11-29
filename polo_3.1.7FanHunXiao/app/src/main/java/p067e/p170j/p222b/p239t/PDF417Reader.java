package p067e.p170j.p222b.p239t;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Reader;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.DecoderResult;
import p067e.p170j.p222b.p234r.MultipleBarcodeReader;
import p067e.p170j.p222b.p239t.p240e.PDF417ScanningDecoder;
import p067e.p170j.p222b.p239t.p242f.C4683a;
import p067e.p170j.p222b.p239t.p242f.PDF417DetectorResult;

/* renamed from: e.j.b.t.b */
/* loaded from: classes.dex */
public final class PDF417Reader implements Reader, MultipleBarcodeReader {
    /* renamed from: b */
    public static int m5447b(ResultPoint kVar, ResultPoint kVar2) {
        if (kVar == null || kVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(kVar.m5908a() - kVar2.m5908a());
    }

    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        Result[] a = m5450a(bVar, map, false);
        if (a != null && a.length != 0 && a[0] != null) {
            return a[0];
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }

    /* renamed from: b */
    public static int m5446b(ResultPoint[] kVarArr) {
        return Math.min(Math.min(m5447b(kVarArr[0], kVarArr[4]), (m5447b(kVarArr[6], kVarArr[2]) * 17) / 18), Math.min(m5447b(kVarArr[1], kVarArr[5]), (m5447b(kVarArr[7], kVarArr[3]) * 17) / 18));
    }

    /* renamed from: a */
    public static Result[] m5450a(BinaryBitmap bVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, FormatException, ChecksumException {
        ArrayList arrayList = new ArrayList();
        PDF417DetectorResult a = C4683a.m5321a(bVar, map, z);
        for (ResultPoint[] kVarArr : a.m5313b()) {
            DecoderResult a2 = PDF417ScanningDecoder.m5363a(a.m5314a(), kVarArr[4], kVarArr[5], kVarArr[6], kVarArr[7], m5446b(kVarArr), m5448a(kVarArr));
            Result jVar = new Result(a2.m5793h(), a2.m5796e(), kVarArr, BarcodeFormat.PDF_417);
            jVar.m5915a(ResultMetadataType.ERROR_CORRECTION_LEVEL, a2.m5800b());
            PDF417ResultMetadata cVar = (PDF417ResultMetadata) a2.m5797d();
            if (cVar != null) {
                jVar.m5915a(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(jVar);
        }
        return (Result[]) arrayList.toArray(new Result[arrayList.size()]);
    }

    /* renamed from: a */
    public static int m5449a(ResultPoint kVar, ResultPoint kVar2) {
        if (kVar == null || kVar2 == null) {
            return 0;
        }
        return (int) Math.abs(kVar.m5908a() - kVar2.m5908a());
    }

    /* renamed from: a */
    public static int m5448a(ResultPoint[] kVarArr) {
        return Math.max(Math.max(m5449a(kVarArr[0], kVarArr[4]), (m5449a(kVarArr[6], kVarArr[2]) * 17) / 18), Math.max(m5449a(kVarArr[1], kVarArr[5]), (m5449a(kVarArr[7], kVarArr[3]) * 17) / 18));
    }
}
