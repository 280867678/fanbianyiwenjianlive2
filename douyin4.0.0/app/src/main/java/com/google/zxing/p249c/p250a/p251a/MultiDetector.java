package com.google.zxing.p249c.p250a.p251a;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.qrcode.p262a.C4655c;
import com.google.zxing.qrcode.p262a.FinderPatternInfo;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.c.a.a.a */
/* loaded from: classes2.dex */
public final class MultiDetector extends C4655c {

    /* renamed from: a */
    private static final DetectorResult[] f25756a = new DetectorResult[0];

    public MultiDetector(BitMatrix bVar) {
        super(bVar);
    }

    /* renamed from: a */
    public DetectorResult[] m15895a(Map<DecodeHintType, ?> map) throws NotFoundException {
        FinderPatternInfo[] a = new MultiFinderPatternFinder(m15030a(), map == null ? null : (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)).m15894a(map);
        if (a.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (FinderPatternInfo fVar : a) {
                try {
                    arrayList.add(m15022a(fVar));
                } catch (ReaderException unused) {
                }
            }
            if (arrayList.isEmpty()) {
                return f25756a;
            }
            return (DetectorResult[]) arrayList.toArray(new DetectorResult[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
