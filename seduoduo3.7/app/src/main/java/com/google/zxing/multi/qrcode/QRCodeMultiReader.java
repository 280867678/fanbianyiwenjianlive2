package com.google.zxing.multi.qrcode;

import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.multi.MultipleBarcodeReader;
import com.google.zxing.qrcode.QRCodeReader;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class QRCodeMultiReader extends QRCodeReader implements MultipleBarcodeReader {

    /* renamed from: c */
    public static final Result[] f28291c = new Result[0];

    /* renamed from: d */
    public static final ResultPoint[] f28292d = new ResultPoint[0];

    /* loaded from: classes2.dex */
    private static final class SAComparator implements Comparator<Result>, Serializable {
        /* renamed from: a */
        public int compare(Result result, Result result2) {
            int intValue = ((Integer) result.m15146a().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue();
            int intValue2 = ((Integer) result2.m15146a().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue();
            if (intValue < intValue2) {
                return -1;
            }
            return intValue > intValue2 ? 1 : 0;
        }
    }
}
