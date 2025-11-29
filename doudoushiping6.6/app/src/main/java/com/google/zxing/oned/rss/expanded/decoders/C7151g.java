package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.g */
/* loaded from: classes4.dex */
public final class C7151g extends AbstractC7152h {

    /* renamed from: b */
    private static final int f23561b = 4;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7151g(C7057a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC7154j
    /* renamed from: a */
    public String mo46416a() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(m46417c().m46397a(4, 4));
        m46424a(sb, 8, length);
        return m46417c().m46394a(sb, 48);
    }
}
