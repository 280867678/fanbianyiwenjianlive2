package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.k */
/* loaded from: classes2.dex */
public final class AnyAIDecoder extends AbstractExpandedDecoder {

    /* renamed from: a */
    private static final int f25998a = 5;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnyAIDecoder(BitArray aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.p253d.p254a.p255a.p256a.AbstractExpandedDecoder
    /* renamed from: a */
    public String mo15571a() throws NotFoundException, FormatException {
        return m15572c().m15539a(new StringBuilder(), 5);
    }
}
