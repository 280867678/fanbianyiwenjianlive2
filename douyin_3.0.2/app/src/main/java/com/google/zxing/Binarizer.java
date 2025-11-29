package com.google.zxing;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;

/* renamed from: com.google.zxing.a */
/* loaded from: classes.dex */
public abstract class Binarizer {

    /* renamed from: a */
    private final LuminanceSource f23637a;

    /* renamed from: a */
    public abstract Binarizer mo13053a(LuminanceSource eVar);

    /* renamed from: a */
    public abstract BitArray mo13061a(int i, BitArray aVar) throws NotFoundException;

    /* renamed from: b */
    public abstract BitMatrix mo13049b() throws NotFoundException;

    /* JADX INFO: Access modifiers changed from: protected */
    public Binarizer(LuminanceSource eVar) {
        this.f23637a = eVar;
    }

    /* renamed from: a */
    public final LuminanceSource m13420a() {
        return this.f23637a;
    }

    /* renamed from: c */
    public final int m13419c() {
        return this.f23637a.m12691g();
    }

    /* renamed from: d */
    public final int m13418d() {
        return this.f23637a.m12690h();
    }
}
