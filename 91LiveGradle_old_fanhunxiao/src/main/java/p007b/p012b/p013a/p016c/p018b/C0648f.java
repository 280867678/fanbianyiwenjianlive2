package p007b.p012b.p013a.p016c.p018b;

import java.nio.ByteBuffer;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.b.f */
public class C0648f implements AbstractC0606c {

    /* renamed from: a */
    public final /* synthetic */ C0650h f221a;

    public C0648f(C0650h hVar) {
        this.f221a = hVar;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        if (this.f221a.f224b) {
            while (nVar.mo11465o() > 0) {
                ByteBuffer n = nVar.mo11464n();
                this.f221a.f227e.f229l.update(n.array(), n.arrayOffset() + n.position(), n.remaining());
                C0707n.m344c(n);
            }
        }
        nVar.mo11462l();
        this.f221a.mo11345a();
    }
}
