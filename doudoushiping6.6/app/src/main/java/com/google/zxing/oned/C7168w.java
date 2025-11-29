package com.google.zxing.oned;

import com.google.zxing.C7107k;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.C7057a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.w */
/* loaded from: classes4.dex */
public final class C7168w {

    /* renamed from: a */
    private static final int[] f23592a = {1, 1, 2};

    /* renamed from: b */
    private final C7166u f23593b = new C7166u();

    /* renamed from: c */
    private final C7167v f23594c = new C7167v();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7107k m46370a(int i, C7057a aVar, int i2) throws NotFoundException {
        int[] a = AbstractC7169x.m46366a(aVar, i2, false, f23592a);
        try {
            return this.f23594c.m46375a(i, aVar, a);
        } catch (ReaderException unused) {
            return this.f23593b.m46379a(i, aVar, a);
        }
    }
}
