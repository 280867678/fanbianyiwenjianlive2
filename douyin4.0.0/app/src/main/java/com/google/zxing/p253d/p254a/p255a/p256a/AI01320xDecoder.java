package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.zxing.common.BitArray;

/* renamed from: com.google.zxing.d.a.a.a.b */
/* loaded from: classes2.dex */
final class AI01320xDecoder extends AI013x0xDecoder {
    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AI01weightDecoder
    /* renamed from: a */
    protected int mo15577a(int i) {
        return i < 10000 ? i : i - 10000;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01320xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AI01weightDecoder
    /* renamed from: a */
    protected void mo15576a(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }
}
