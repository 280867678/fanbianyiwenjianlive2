package com.google.zxing.aztec.encoder;

/* loaded from: classes2.dex */
public final class SimpleToken extends Token {

    /* renamed from: c */
    public final short f28056c;

    /* renamed from: d */
    public final short f28057d;

    public SimpleToken(Token token, int i, int i2) {
        super(token);
        this.f28056c = (short) i;
        this.f28057d = (short) i2;
    }

    public String toString() {
        short s = this.f28056c;
        short s2 = this.f28057d;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return '<' + Integer.toBinaryString(i | (1 << this.f28057d)).substring(1) + '>';
    }
}
