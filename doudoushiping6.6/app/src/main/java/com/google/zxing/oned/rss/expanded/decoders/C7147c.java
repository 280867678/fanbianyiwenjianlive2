package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.c */
/* loaded from: classes4.dex */
public final class C7147c extends AbstractC7152h {

    /* renamed from: b */
    private static final int f23549b = 8;

    /* renamed from: c */
    private static final int f23550c = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7147c(C7057a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7154j
    /* renamed from: a */
    public String mo46416a() throws NotFoundException, FormatException {
        if (m46418b().m46826a() >= 48) {
            StringBuilder sb = new StringBuilder();
            m46423b(sb, 8);
            int a = m46417c().m46397a(48, 2);
            sb.append("(392");
            sb.append(a);
            sb.append(')');
            sb.append(m46417c().m46396a(50, (String) null).m46411a());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
