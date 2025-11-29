package com.google.zxing.r.d.b;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.b;
import com.google.zxing.common.f;
import com.google.zxing.m;
import com.google.zxing.u.c.c;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: MultiDetector.java */
/* loaded from: classes2.dex */
public final class a extends c {

    /* renamed from: c  reason: collision with root package name */
    private static final f[] f7546c = new f[0];

    public a(b bVar) {
        super(bVar);
    }

    public f[] b(Map<DecodeHintType, ?> map) throws NotFoundException {
        com.google.zxing.u.c.f[] b2 = new b(b(), map == null ? null : (m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)).b(map);
        if (b2.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (com.google.zxing.u.c.f fVar : b2) {
                try {
                    arrayList.add(a(fVar));
                } catch (ReaderException unused) {
                }
            }
            if (arrayList.isEmpty()) {
                return f7546c;
            }
            return (f[]) arrayList.toArray(new f[arrayList.size()]);
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
