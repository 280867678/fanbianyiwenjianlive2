package p067e.p170j.p222b.p223n.p225e;

import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.n.e.e */
/* loaded from: classes.dex */
public final class SimpleToken extends Token {

    /* renamed from: c */
    public final short f16662c;

    /* renamed from: d */
    public final short f16663d;

    public SimpleToken(Token gVar, int i, int i2) {
        super(gVar);
        this.f16662c = (short) i;
        this.f16663d = (short) i2;
    }

    @Override // p067e.p170j.p222b.p223n.p225e.Token
    /* renamed from: a */
    public void mo5843a(BitArray aVar, byte[] bArr) {
        aVar.m5839a(this.f16662c, this.f16663d);
    }

    public String toString() {
        short s = this.f16662c;
        short s2 = this.f16663d;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(i | (1 << this.f16663d)).substring(1) + '>';
    }
}
