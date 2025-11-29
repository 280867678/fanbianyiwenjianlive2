package p007b.p012b.p013a.p016c.p018b;

import java.nio.ByteBuffer;
import p007b.p012b.p013a.AbstractC0712r;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0717v;

/* renamed from: b.b.a.c.b.b */
public class C0644b extends C0717v {
    public C0644b(AbstractC0712r rVar) {
        super(rVar);
    }

    @Override // p007b.p012b.p013a.C0717v
    /* renamed from: c */
    public C0707n mo11339c(C0707n nVar) {
        nVar.mo11451b(ByteBuffer.wrap((Integer.toString(nVar.mo11463m(), 16) + "\r\n").getBytes()));
        nVar.mo11441a(ByteBuffer.wrap("\r\n".getBytes()));
        return nVar;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r, p007b.p012b.p013a.C0706m
    public void end() {
        mo11436b(Integer.MAX_VALUE);
        mo11388a(new C0707n());
        mo11436b(0);
    }
}
