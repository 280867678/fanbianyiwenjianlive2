package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.a.a.a.f */
/* loaded from: classes2.dex */
abstract class AI013x0xDecoder extends AI01weightDecoder {

    /* renamed from: b */
    private static final int f25992b = 5;

    /* renamed from: c */
    private static final int f25993c = 15;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI013x0xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo15571a() throws NotFoundException {
        if (m15573b().m15722a() == 60) {
            StringBuilder sb = new StringBuilder();
            m15578b(sb, 5);
            m15575b(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
