package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.common.C7057a;

/* renamed from: com.google.zxing.oned.rss.expanded.decoders.b */
/* loaded from: classes4.dex */
final class C7146b extends AbstractC7150f {
    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7153i
    /* renamed from: a */
    protected int mo46422a(int i) {
        return i < 10000 ? i : i - 10000;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7146b(C7057a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7153i
    /* renamed from: a */
    protected void mo46421a(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }
}
