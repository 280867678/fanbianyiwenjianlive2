package com.google.zxing.p253d;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.x */
/* loaded from: classes2.dex */
public final class UPCEANExtensionSupport {

    /* renamed from: a */
    private static final int[] f26153a = {1, 1, 2};

    /* renamed from: b */
    private final UPCEANExtension2Support f26154b = new UPCEANExtension2Support();

    /* renamed from: c */
    private final UPCEANExtension5Support f26155c = new UPCEANExtension5Support();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Result m15430a(int i, BitArray aVar, int i2) throws NotFoundException {
        int[] a = UPCEANReader.m15425a(aVar, i2, false, f26153a);
        try {
            return this.f26155c.m15435a(i, aVar, a);
        } catch (ReaderException unused) {
            return this.f26154b.m15439a(i, aVar, a);
        }
    }
}
