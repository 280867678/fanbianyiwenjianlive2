package com.google.zxing.p223a.p226c;

import com.google.zxing.common.BitArray;
import kotlin.text.Typography;

/* renamed from: com.google.zxing.a.c.e */
/* loaded from: classes.dex */
final class SimpleToken extends Token {

    /* renamed from: b */
    private final short f23687b;

    /* renamed from: c */
    private final short f23688c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SimpleToken(Token gVar, int i, int i2) {
        super(gVar);
        this.f23687b = (short) i;
        this.f23688c = (short) i2;
    }

    @Override // com.google.zxing.p223a.p226c.Token
    /* renamed from: a */
    void mo13340a(BitArray aVar, byte[] bArr) {
        aVar.m13124c(this.f23687b, this.f23688c);
    }

    public String toString() {
        short s = this.f23687b;
        short s2 = this.f23688c;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(i | (1 << this.f23688c)).substring(1) + Typography.greater;
    }
}
