package e.j.b.n.e;

import e.j.b.o.a;

/* compiled from: SimpleToken.java */
/* loaded from: classes.dex */
public final class e extends g {

    /* renamed from: c  reason: collision with root package name */
    public final short f11040c;

    /* renamed from: d  reason: collision with root package name */
    public final short f11041d;

    public e(g gVar, int i2, int i3) {
        super(gVar);
        this.f11040c = (short) i2;
        this.f11041d = (short) i3;
    }

    @Override // e.j.b.n.e.g
    public void a(a aVar, byte[] bArr) {
        aVar.a(this.f11040c, this.f11041d);
    }

    public String toString() {
        short s = this.f11040c;
        short s2 = this.f11041d;
        int i2 = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(i2 | (1 << this.f11041d)).substring(1) + '>';
    }
}
