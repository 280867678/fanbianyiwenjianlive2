package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.a.a.a.f */
/* loaded from: classes.dex */
abstract class AI013x0xDecoder extends AI01weightDecoder {

    /* renamed from: b */
    private static final int f23966b = 5;

    /* renamed from: c */
    private static final int f23967c = 15;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI013x0xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo12986a() throws NotFoundException {
        if (m12988b().m13137a() == 60) {
            StringBuilder sb = new StringBuilder();
            m12993b(sb, 5);
            m12990b(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
