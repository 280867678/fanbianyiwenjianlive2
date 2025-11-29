package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.g */
/* loaded from: classes.dex */
public final class AI01AndOtherAIs extends AI01decoder {

    /* renamed from: b */
    private static final int f23968b = 4;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01AndOtherAIs(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo12986a() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(m12987c().m12957a(4, 4));
        m12994a(sb, 8, length);
        return m12987c().m12954a(sb, 48);
    }
}
