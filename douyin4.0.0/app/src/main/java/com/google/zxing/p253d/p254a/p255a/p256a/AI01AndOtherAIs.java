package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.g */
/* loaded from: classes2.dex */
public final class AI01AndOtherAIs extends AI01decoder {

    /* renamed from: b */
    private static final int f25994b = 4;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AI01AndOtherAIs(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo15571a() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(m15572c().m15542a(4, 4));
        m15579a(sb, 8, length);
        return m15572c().m15539a(sb, 48);
    }
}
