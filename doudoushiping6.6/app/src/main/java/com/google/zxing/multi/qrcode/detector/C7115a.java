package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7065f;
import com.google.zxing.qrcode.detector.C7228c;
import com.google.zxing.qrcode.detector.C7230e;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.zxing.multi.qrcode.detector.a */
/* loaded from: classes4.dex */
public final class C7115a extends C7228c {

    /* renamed from: a */
    private static final C7065f[] f23408a = new C7065f[0];

    public C7115a(C7061b bVar) {
        super(bVar);
    }

    /* renamed from: a */
    public C7065f[] m46534a(Map<DecodeHintType, ?> map) throws NotFoundException {
        C7230e[] a = new MultiFinderPatternFinder(m45997a(), map == null ? null : (AbstractC7109m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)).m46536a(map);
        if (a.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (C7230e eVar : a) {
                try {
                    arrayList.add(m45989a(eVar));
                } catch (ReaderException unused) {
                }
            }
            if (arrayList.isEmpty()) {
                return f23408a;
            }
            return (C7065f[]) arrayList.toArray(f23408a);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
