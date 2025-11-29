package com.google.zxing.p223a.p226c;

import com.google.zxing.common.BitArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.a.c.g */
/* loaded from: classes.dex */
public abstract class Token {

    /* renamed from: a */
    static final Token f23694a = new SimpleToken(null, 0, 0);

    /* renamed from: b */
    private final Token f23695b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo13340a(BitArray aVar, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public Token(Token gVar) {
        this.f23695b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Token m13342a() {
        return this.f23695b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Token m13341a(int i, int i2) {
        return new SimpleToken(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Token m13339b(int i, int i2) {
        return new BinaryShiftToken(this, i, i2);
    }
}
