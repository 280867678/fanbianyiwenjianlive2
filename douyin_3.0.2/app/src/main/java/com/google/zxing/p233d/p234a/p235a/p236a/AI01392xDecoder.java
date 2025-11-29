package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.c */
/* loaded from: classes.dex */
public final class AI01392xDecoder extends AI01decoder {

    /* renamed from: b */
    private static final int f23956b = 8;

    /* renamed from: c */
    private static final int f23957c = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01392xDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo12986a() throws NotFoundException, FormatException {
        if (m12988b().m13137a() >= 48) {
            StringBuilder sb = new StringBuilder();
            m12993b(sb, 8);
            int a = m12987c().m12957a(48, 2);
            sb.append("(392");
            sb.append(a);
            sb.append(')');
            sb.append(m12987c().m12956a(50, (String) null).m12972a());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
