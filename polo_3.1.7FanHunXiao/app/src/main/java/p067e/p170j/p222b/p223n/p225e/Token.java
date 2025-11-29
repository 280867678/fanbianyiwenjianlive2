package p067e.p170j.p222b.p223n.p225e;

import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.n.e.g */
/* loaded from: classes.dex */
public abstract class Token {

    /* renamed from: b */
    public static final Token f16669b = new SimpleToken(null, 0, 0);

    /* renamed from: a */
    public final Token f16670a;

    public Token(Token gVar) {
        this.f16670a = gVar;
    }

    /* renamed from: a */
    public final Token m5845a() {
        return this.f16670a;
    }

    /* renamed from: a */
    public abstract void mo5843a(BitArray aVar, byte[] bArr);

    /* renamed from: b */
    public final Token m5842b(int i, int i2) {
        return new BinaryShiftToken(this, i, i2);
    }

    /* renamed from: a */
    public final Token m5844a(int i, int i2) {
        return new SimpleToken(this, i, i2);
    }
}
