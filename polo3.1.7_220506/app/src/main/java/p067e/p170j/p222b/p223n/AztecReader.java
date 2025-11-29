package p067e.p170j.p222b.p223n;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.aztec.decoder.Decoder;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Reader;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.ResultPointCallback;
import p067e.p170j.p222b.p223n.p224d.Detector;
import p067e.p170j.p222b.p226o.DecoderResult;

/* renamed from: e.j.b.n.b */
/* loaded from: classes.dex */
public final class AztecReader implements Reader {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[LOOP:0: B:28:0x005c->B:29:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        ResultPoint[] kVarArr;
        FormatException e;
        NotFoundException e2;
        List<byte[]> a;
        String b;
        ResultPointCallback lVar;
        Detector aVar = new Detector(bVar.m5934a());
        DecoderResult dVar = null;
        try {
            AztecDetectorResult a2 = aVar.m5886a(false);
            kVarArr = a2.m5790b();
            try {
                dVar = new Decoder().m18852a(a2);
                kVarArr = kVarArr;
                e = null;
                e2 = null;
            } catch (FormatException e3) {
                e = e3;
                e2 = null;
                if (dVar == null) {
                }
                if (map == null) {
                    while (r13 < r0) {
                    }
                }
                Result jVar = new Result(dVar.m5793h(), dVar.m5796e(), dVar.m5798c(), kVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
                a = dVar.m5804a();
                if (a != null) {
                }
                b = dVar.m5800b();
                if (b != null) {
                }
                return jVar;
            } catch (NotFoundException e4) {
                e2 = e4;
                e = null;
                if (dVar == null) {
                }
                if (map == null) {
                }
                Result jVar2 = new Result(dVar.m5793h(), dVar.m5796e(), dVar.m5798c(), kVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
                a = dVar.m5804a();
                if (a != null) {
                }
                b = dVar.m5800b();
                if (b != null) {
                }
                return jVar2;
            }
        } catch (FormatException e5) {
            e = e5;
            kVarArr = null;
        } catch (NotFoundException e6) {
            e2 = e6;
            kVarArr = null;
        }
        if (dVar == null) {
            try {
                AztecDetectorResult a3 = aVar.m5886a(true);
                kVarArr = a3.m5790b();
                dVar = new Decoder().m18852a(a3);
            } catch (FormatException | NotFoundException e7) {
                if (e2 != null) {
                    throw e2;
                } else if (e != null) {
                    throw e;
                } else {
                    throw e7;
                }
            }
        }
        if (!(map == null || (lVar = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) == null)) {
            for (ResultPoint kVar : kVarArr) {
                lVar.m5903a(kVar);
            }
        }
        Result jVar22 = new Result(dVar.m5793h(), dVar.m5796e(), dVar.m5798c(), kVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
        a = dVar.m5804a();
        if (a != null) {
            jVar22.m5915a(ResultMetadataType.BYTE_SEGMENTS, a);
        }
        b = dVar.m5800b();
        if (b != null) {
            jVar22.m5915a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b);
        }
        return jVar22;
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }
}
