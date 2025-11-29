package com.google.zxing;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.a */
/* loaded from: classes2.dex */
public abstract class Binarizer {

    /* renamed from: a */
    private final LuminanceSource f25663a;

    /* renamed from: a */
    public abstract Binarizer mo15638a(LuminanceSource eVar);

    /* renamed from: a */
    public abstract BitArray mo15646a(int i, BitArray aVar) throws NotFoundException;

    /* renamed from: b */
    public abstract BitMatrix mo15634b() throws NotFoundException;

    /* JADX INFO: Access modifiers changed from: protected */
    public Binarizer(LuminanceSource eVar) {
        this.f25663a = eVar;
    }

    /* renamed from: a */
    public final LuminanceSource m16005a() {
        return this.f25663a;
    }

    /* renamed from: c */
    public final int m16004c() {
        return this.f25663a.m15276g();
    }

    /* renamed from: d */
    public final int m16003d() {
        return this.f25663a.m15275h();
    }
}
