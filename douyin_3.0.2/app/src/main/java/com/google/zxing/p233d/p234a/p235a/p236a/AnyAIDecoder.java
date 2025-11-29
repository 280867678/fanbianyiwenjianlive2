package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.k */
/* loaded from: classes.dex */
public final class AnyAIDecoder extends AbstractExpandedDecoder {

    /* renamed from: a */
    private static final int f23972a = 5;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnyAIDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo12986a() throws NotFoundException, FormatException {
        return m12987c().m12954a(new StringBuilder(), 5);
    }
}
