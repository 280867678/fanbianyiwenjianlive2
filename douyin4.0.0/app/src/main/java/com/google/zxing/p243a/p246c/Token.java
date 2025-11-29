package com.google.zxing.p243a.p246c;

import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.a.c.g */
/* loaded from: classes2.dex */
public abstract class Token {

    /* renamed from: a */
    static final Token f25720a = new SimpleToken(null, 0, 0);

    /* renamed from: b */
    private final Token f25721b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo15925a(BitArray aVar, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public Token(Token gVar) {
        this.f25721b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Token m15927a() {
        return this.f25721b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Token m15926a(int i, int i2) {
        return new SimpleToken(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Token m15924b(int i, int i2) {
        return new BinaryShiftToken(this, i, i2);
    }
}
