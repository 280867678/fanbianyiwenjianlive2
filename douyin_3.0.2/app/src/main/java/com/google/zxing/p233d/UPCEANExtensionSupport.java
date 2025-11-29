package com.google.zxing.p233d;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.x */
/* loaded from: classes.dex */
public final class UPCEANExtensionSupport {

    /* renamed from: a */
    private static final int[] f24127a = {1, 1, 2};

    /* renamed from: b */
    private final UPCEANExtension2Support f24128b = new UPCEANExtension2Support();

    /* renamed from: c */
    private final UPCEANExtension5Support f24129c = new UPCEANExtension5Support();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Result m12845a(int i, BitArray aVar, int i2) throws NotFoundException {
        int[] a = UPCEANReader.m12840a(aVar, i2, false, f24127a);
        try {
            return this.f24129c.m12850a(i, aVar, a);
        } catch (ReaderException unused) {
            return this.f24128b.m12854a(i, aVar, a);
        }
    }
}
