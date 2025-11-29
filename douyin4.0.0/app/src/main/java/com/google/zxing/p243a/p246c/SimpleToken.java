package com.google.zxing.p243a.p246c;

import com.google.zxing.common.BitArray;
import kotlin.text.Typography;

/* renamed from: com.google.zxing.a.c.e */
/* loaded from: classes2.dex */
final class SimpleToken extends Token {

    /* renamed from: b */
    private final short f25713b;

    /* renamed from: c */
    private final short f25714c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SimpleToken(Token gVar, int i, int i2) {
        super(gVar);
        this.f25713b = (short) i;
        this.f25714c = (short) i2;
    }

    @Override // com.google.zxing.p243a.p246c.Token
    /* renamed from: a */
    void mo15925a(BitArray aVar, byte[] bArr) {
        aVar.m15709c(this.f25713b, this.f25714c);
    }

    public String toString() {
        short s = this.f25713b;
        short s2 = this.f25714c;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(i | (1 << this.f25714c)).substring(1) + Typography.greater;
    }
}
