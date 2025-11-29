package b.b.a.c.b;

import b.b.a.F;

/* loaded from: classes2.dex */
public class d implements F.b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f91a;

    public d(e eVar) {
        this.f91a = eVar;
    }

    public void a(byte[] bArr) {
        h hVar = this.f91a.f92a;
        if (hVar.f96b) {
            hVar.e.l.update(bArr, 0, bArr.length);
        }
        h.a(this.f91a.f92a);
    }
}
