package com.google.zxing.p229c.p230a.p231a;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.qrcode.p242a.C4292c;
import com.google.zxing.qrcode.p242a.FinderPatternInfo;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.c.a.a.a */
/* loaded from: classes.dex */
public final class MultiDetector extends C4292c {

    /* renamed from: a */
    private static final DetectorResult[] f23730a = new DetectorResult[0];

    public MultiDetector(BitMatrix bVar) {
        super(bVar);
    }

    /* renamed from: a */
    public DetectorResult[] m13310a(Map<DecodeHintType, ?> map) throws NotFoundException {
        FinderPatternInfo[] a = new MultiFinderPatternFinder(m12445a(), map == null ? null : (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)).m13309a(map);
        if (a.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (FinderPatternInfo fVar : a) {
                try {
                    arrayList.add(m12437a(fVar));
                } catch (ReaderException unused) {
                }
            }
            if (arrayList.isEmpty()) {
                return f23730a;
            }
            return (DetectorResult[]) arrayList.toArray(new DetectorResult[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
