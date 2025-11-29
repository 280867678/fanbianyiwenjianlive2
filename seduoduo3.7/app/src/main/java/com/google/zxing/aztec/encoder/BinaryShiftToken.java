package com.google.zxing.aztec.encoder;

/* loaded from: classes2.dex */
public final class BinaryShiftToken extends Token {

    /* renamed from: c */
    public final short f28049c;

    /* renamed from: d */
    public final short f28050d;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append((int) this.f28049c);
        sb.append("::");
        sb.append((this.f28049c + this.f28050d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
