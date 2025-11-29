package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.d */
/* loaded from: classes4.dex */
public final class C7148d extends AbstractC7152h {

    /* renamed from: b */
    private static final int f23551b = 8;

    /* renamed from: c */
    private static final int f23552c = 2;

    /* renamed from: d */
    private static final int f23553d = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7148d(C7057a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7154j
    /* renamed from: a */
    public String mo46416a() throws NotFoundException, FormatException {
        if (m46418b().m46826a() >= 48) {
            StringBuilder sb = new StringBuilder();
            m46423b(sb, 8);
            int a = m46417c().m46397a(48, 2);
            sb.append("(393");
            sb.append(a);
            sb.append(')');
            int a2 = m46417c().m46397a(50, 10);
            if (a2 / 100 == 0) {
                sb.append('0');
            }
            if (a2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(a2);
            sb.append(m46417c().m46396a(60, (String) null).m46411a());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
