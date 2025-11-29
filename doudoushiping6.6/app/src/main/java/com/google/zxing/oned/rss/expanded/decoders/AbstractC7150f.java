package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* renamed from: com.google.zxing.oned.rss.expanded.decoders.f */
/* loaded from: classes4.dex */
abstract class AbstractC7150f extends AbstractC7153i {

    /* renamed from: b */
    private static final int f23559b = 5;

    /* renamed from: c */
    private static final int f23560c = 15;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC7150f(C7057a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7154j
    /* renamed from: a */
    public String mo46416a() throws NotFoundException {
        if (m46418b().m46826a() == 60) {
            StringBuilder sb = new StringBuilder();
            m46423b(sb, 5);
            m46420b(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
